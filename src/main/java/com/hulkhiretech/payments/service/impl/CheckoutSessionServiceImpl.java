package com.hulkhiretech.payments.service.impl;

import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.dto.HttpRequest;
import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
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
    public  String  createCheckoutSession(CheckoutSessionRequest checkoutSessionRequest) {

        log.info("Creating checkout session in service layer");

       
        HttpRequest httpRequest = checkoutSessionHelper.prepareHttpRequest(checkoutSessionRequest);
        
        String response=stripeClient.createCheckoutSession(httpRequest);
        
        return response;
    }




    

}
