package com.hulkhiretech.payments.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.pojo.StripeSessionResponse;
import com.hulkhiretech.payments.util.JsonUtil;
import com.stripe.model.Event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor 
public class StripeWebhookProcessing {

   private final JsonUtil jsonUtil;

    @Async
    public void processEvent(Event event) {
        log.info("===> Starting Stripe webhook event processing asynchronously");
        // Event into RawJson
        String rawJson = event.getDataObjectDeserializer().getRawJson();

        log.info("===> Raw JSON for Stripe webhook event: {}", rawJson);
        // Convert RawJson into Event object
        StripeSessionResponse checkoutSession = jsonUtil.convertJsonToObject(rawJson, StripeSessionResponse.class);

        // check Payment status
        if (checkoutSession != null &&
            checkoutSession.getPaymentStatus() != null &&
            checkoutSession.getPaymentStatus().equalsIgnoreCase("paid")) {
            log.info("===> Payment status is PAID for Stripe webhook event: {}", checkoutSession.getId());
        } else {
            log.info("===> Payment status is NOT PAID for Stripe webhook event: {}", checkoutSession.getId());
        }



    


    }

}
