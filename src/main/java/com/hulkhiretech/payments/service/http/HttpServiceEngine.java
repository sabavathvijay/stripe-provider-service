package com.hulkhiretech.payments.service.http;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.exception.ErrorResponseEnum;
import com.hulkhiretech.payments.exception.StripeProviderException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class HttpServiceEngine {

        private final RestClient restClient;

        public ResponseEntity<String> makeHttpCall(HttpRequest httpRequest) {

                try {

                        log.info("Executing checkout session request in HTTP service engine");

                        ResponseEntity<String> checkOutResponse = restClient.method(httpRequest.getMethod())
                                        .uri(httpRequest.getUrl())
                                        .headers(restClientHeaders -> restClientHeaders
                                                        .addAll(httpRequest.getHeaders()))
                                        .body(httpRequest.getBody())
                                        .retrieve()
                                        .toEntity(String.class);

                        log.info("Response from Stripe API: {}", checkOutResponse.getBody());

                        return checkOutResponse;

                } catch (HttpClientErrorException | HttpServerErrorException ex) {

                        if (ex.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR
                                        || ex.getStatusCode() == HttpStatus.GATEWAY_TIMEOUT) {

                                throw new StripeProviderException(ErrorResponseEnum.GATWAY_TIMEOUT.getErrorCode(),
                                                ErrorResponseEnum.GATWAY_TIMEOUT.getErrorMessage(),
                                                HttpStatus.INTERNAL_SERVER_ERROR);

                        }

                        return new ResponseEntity<>(ex.getResponseBodyAsString(), ex.getResponseHeaders(),
                                        ex.getStatusCode());

                } catch (Exception ex) {
                        log.error("Error occurred while making HTTP call: {}", ex.getMessage());
                        throw new StripeProviderException(ErrorResponseEnum.NO_RESPONSE.getErrorCode(),
                                        ErrorResponseEnum.NO_RESPONSE.getErrorMessage(),
                                        HttpStatus.BAD_GATEWAY);
                }
        }
}
