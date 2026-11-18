package com.hulkhiretech.payments.service.helper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.hulkhiretech.payments.constant.StripeRequestConstant;
import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;

import lombok.extern.slf4j.Slf4j;
@Slf4j 
@Service
public class CheckoutSessionHelper {

 

    @Value("${stripe.checkout.url}")
    private  String url;

    public  HttpRequest prepareHttpRequest(CheckoutSessionRequest checkoutSessionRequest) {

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










    public ResponseEntity<String> processResponse(ResponseEntity<String> httpRes){

     

        return httpRes;
    }

}
