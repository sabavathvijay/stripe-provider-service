package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.service.interfaces.CheckoutSessionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/checkout/sessions")
@Slf4j
@RequiredArgsConstructor 

public class CheckoutSessionController {

    private final CheckoutSessionService checkoutSessionService;

    @PostMapping()
    public String createCheckoutSession(
@RequestBody CheckoutSessionRequest checkoutSessionRequest
    ) {
        log.info("Creating checkout session");


      String response = checkoutSessionService.createCheckoutSession(checkoutSessionRequest);


       
        return response;
    }
}
