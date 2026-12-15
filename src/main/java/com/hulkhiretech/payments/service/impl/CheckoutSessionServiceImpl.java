package com.hulkhiretech.payments.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.exception.ErrorResponseEnum;
import com.hulkhiretech.payments.exception.StripeProviderException;
import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.pojo.CheckoutSessionResponse;
import com.hulkhiretech.payments.pojo.StripeSessionResponse;
import com.hulkhiretech.payments.service.client.StripeClient;
import com.hulkhiretech.payments.service.helper.CheckoutSessionHelper;
import com.hulkhiretech.payments.service.interfaces.CheckoutSessionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class CheckoutSessionServiceImpl implements CheckoutSessionService {

    private final StripeClient stripeClient;
    private final CheckoutSessionHelper checkoutSessionHelper;

    @Override
    public CheckoutSessionResponse createCheckoutSession(CheckoutSessionRequest checkoutSessionRequest) {

        log.info("Creating checkout session in service layer");

    
        HttpRequest httpRequest = checkoutSessionHelper.prepareHttpRequest(checkoutSessionRequest);

        ResponseEntity<String> response = stripeClient.createCheckoutSession(httpRequest);

        StripeSessionResponse stripeSessionResponse = checkoutSessionHelper.processResponse(response);
        CheckoutSessionResponse checkoutSessionResponse = new CheckoutSessionResponse();
        checkoutSessionResponse.setHostedPageUrl(stripeSessionResponse.getUrl());
        checkoutSessionResponse.setProviderRef(stripeSessionResponse.getId());

        return checkoutSessionResponse;
    }

}
