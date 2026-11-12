package com.hulkhiretech.payments.service.http;

import org.springframework.stereotype.Component;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class HttpServiceEngine {

    public String makeHttpCall(CheckoutSessionRequest checkoutSessionRequest) {

        log.info("Executing checkout session request in HTTP service engine");

        
        return checkoutSessionRequest.toString();
    }
}
