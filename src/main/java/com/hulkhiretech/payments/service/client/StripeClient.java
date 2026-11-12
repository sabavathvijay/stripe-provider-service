package com.hulkhiretech.payments.service.client;

import org.springframework.stereotype.Component;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.service.http.HttpServiceEngine;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class StripeClient {

    private final HttpServiceEngine httpServiceEngine;

    public String createCheckoutSession(CheckoutSessionRequest checkoutSessionRequest) {
        log.info("Creating checkout session in Stripe client");
        
        return httpServiceEngine.makeHttpCall(checkoutSessionRequest);
    }
}
