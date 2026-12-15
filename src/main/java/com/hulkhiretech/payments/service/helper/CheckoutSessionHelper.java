package com.hulkhiretech.payments.service.helper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.hulkhiretech.payments.constant.DynamicValidErrorConstant;
import com.hulkhiretech.payments.constant.StripeRequestConstant;
import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.exception.ErrorResponseEnum;
import com.hulkhiretech.payments.exception.StripeProviderException;
import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.pojo.StripeSessionResponse;
import com.hulkhiretech.payments.pojo.ValidErrorResponse;
import com.hulkhiretech.payments.util.JsonUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service

@RequiredArgsConstructor
public class CheckoutSessionHelper {

    private final JsonUtil jsonUtil;

    @Value("${stripe.checkout.url}")
    private String url;

    public HttpRequest prepareHttpRequest(CheckoutSessionRequest checkoutSessionRequest) {

        HttpHeaders functionalHeaders = new HttpHeaders();

        functionalHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();

        requestBody.add(StripeRequestConstant.SUCCESS_URL, checkoutSessionRequest.getSuccessUrl());
        requestBody.add(StripeRequestConstant.CANCEL_URL, checkoutSessionRequest.getCancelUrl());
        requestBody.add(StripeRequestConstant.MODE, StripeRequestConstant.PAYMENT_MODE);

        for (int i = 0; i < checkoutSessionRequest.getLineItems().size(); i++) {

            String prefix = "line_items[" + i + "]";

            requestBody.add(
                    prefix + StripeRequestConstant.CURRENCY,
                    checkoutSessionRequest.getLineItems().get(i).getCurrency());
            requestBody.add(
                    prefix + StripeRequestConstant.PRODUCT_NAME,
                    checkoutSessionRequest.getLineItems().get(i).getProductName());
            requestBody.add(
                    prefix + StripeRequestConstant.UNIT_AMOUNT,
                    String.valueOf(checkoutSessionRequest.getLineItems().get(i).getUnitAmount()));
            requestBody.add(
                    prefix + StripeRequestConstant.QUANTITY,
                    String.valueOf(checkoutSessionRequest.getLineItems().get(i).getQuantity()));
        }

        HttpRequest httpRequest = new HttpRequest();

        httpRequest.setMethod(HttpMethod.POST);
        httpRequest.setUrl(url);
        httpRequest.setHeaders(functionalHeaders);
        httpRequest.setBody(requestBody);

        return httpRequest;
    }

    public StripeSessionResponse processResponse(ResponseEntity<String> httpResponse) {

        if (httpResponse.getStatusCode().is2xxSuccessful()) {

            StripeSessionResponse checkoutSessionResponse = jsonUtil.convertJsonToObject(httpResponse.getBody(),
                    StripeSessionResponse.class);

            if (checkoutSessionResponse.getId() != null && !checkoutSessionResponse.getId().isEmpty()
                    && checkoutSessionResponse.getUrl() != null && !checkoutSessionResponse.getUrl().isEmpty()) {

                return checkoutSessionResponse;

            }else{
                log.error("Invalid response from Stripe API: {}", httpResponse.getBody());
                throw new StripeProviderException(ErrorResponseEnum.GENERIC_ERROR.getErrorCode(),
                        ErrorResponseEnum.GENERIC_ERROR.getErrorMessage(),
                        HttpStatus.valueOf(httpResponse.getStatusCode().value()));
            }

        }

        if (httpResponse.getStatusCode().is4xxClientError() || httpResponse.getStatusCode().is5xxServerError()) {
            log.error("Error response from Stripe API: {}", httpResponse.getBody());


              ValidErrorResponse  validErrorResponse= jsonUtil.convertJsonToObject(httpResponse.getBody(), ValidErrorResponse.class);

                        
              log.info("==>>  Converted error response: {}", validErrorResponse.toString());



            throw new StripeProviderException(ErrorResponseEnum.GENERIC_ERROR.getErrorCode(),
                    DynamicValidErrorConstant.CODE + validErrorResponse.getCode() + DynamicValidErrorConstant.PARAM
                            + validErrorResponse.getParam() + DynamicValidErrorConstant.MESSAGE
                            + validErrorResponse.getMessage() + DynamicValidErrorConstant.TYPE
                            + validErrorResponse.getType(), 
                            
                    HttpStatus.valueOf(httpResponse.getStatusCode().value()));
        }

        log.error("==>>  Unexpected response from Stripe API: {}", httpResponse.getBody());
        throw new StripeProviderException(ErrorResponseEnum.GATWAY_TIMEOUT.getErrorCode(),
                ErrorResponseEnum.GATWAY_TIMEOUT.getErrorMessage(),
                HttpStatus.valueOf(httpResponse.getStatusCode().value()));
    }

}
