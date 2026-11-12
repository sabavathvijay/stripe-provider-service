package com.hulkhiretech.payments.service.impl;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.service.client.StripeClient;
import com.hulkhiretech.payments.service.interfaces.CheckoutSessionService;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

@Service
@Slf4j
@RequiredArgsConstructor
public class CheckoutSessionServiceImpl implements CheckoutSessionService {

    private final StripeClient stripeClient;

    @Override
    public String createCheckoutSession(CheckoutSessionRequest checkoutSessionRequest) {
        
        log.info("Creating checkout session in service layer");

        return stripeClient.createCheckoutSession(checkoutSessionRequest);
    }
}
