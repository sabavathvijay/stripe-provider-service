package com.hulkhiretech.payments.service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.service.http.HttpServiceEngine;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class StripeClient {
    
    private final HttpServiceEngine httpServiceEngine;

      @Value("${stripe.api.key}")
    private   String apiKey;


    public  ResponseEntity<String> createCheckoutSession(HttpRequest httpRequest) {


        log.info("Creating checkout session in Stripe client");


        if (httpRequest.getHeaders()==null) {

            httpRequest.setHeaders(new HttpHeaders());
        }

        httpRequest.getHeaders().setBasicAuth(apiKey,"");


        ResponseEntity<String> response= httpServiceEngine.makeHttpCall(httpRequest);
        
        return response;
    }
}
