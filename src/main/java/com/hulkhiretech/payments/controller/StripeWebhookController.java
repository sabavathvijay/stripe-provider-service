package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.service.impl.StripeWebhookServiceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/stripe/webhooks")
public class StripeWebhookController {

    private final StripeWebhookServiceImpl stripeWebhookService;

    @PostMapping
    public String processEvent(@RequestBody String webhookPayload,@RequestHeader ("Stripe-Signature") String stripeSignatureHeader) {

        log.info("==> Received Stripe webhook: {}", webhookPayload);
        return stripeWebhookService.processEvent(webhookPayload, stripeSignatureHeader);
    }
}
