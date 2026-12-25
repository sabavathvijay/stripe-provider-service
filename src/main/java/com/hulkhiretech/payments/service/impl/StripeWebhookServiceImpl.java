package com.hulkhiretech.payments.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.exception.ErrorResponseEnum;
import com.hulkhiretech.payments.exception.StripeProviderException;
import com.hulkhiretech.payments.service.StripeWebhookProcessing;
import com.hulkhiretech.payments.service.interfaces.StripeWebhookService;
import com.stripe.StripeClient;
import com.stripe.model.Event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class StripeWebhookServiceImpl implements StripeWebhookService {

    @Value("${stripe.webhook.secret}")
    private String webhookSecret;
    @Value("${stripe.api.key}")
    private String apiKey;

    List<String> SUCCEEDED_EVENTS_LIST = List.of(
            "checkout.session.completed",
            "checkout.session.async_payment_succeeded");
    StripeProviderException stripeProviderException;

    public final StripeWebhookProcessing stripeWebhookProcessing;

    public String processEvent(String webhookPayload, String stripeSignatureHeader) {

        log.info("===> From Service : Processing Stripe webhook event: {}", webhookPayload);
        StripeClient stripeClient = new StripeClient(apiKey);

        log.info("===> From Service : Stripe client created with API key: {}", webhookPayload.length());
        log.info("===> From Service : Stripe client created with API key: {}", stripeSignatureHeader);

        Event event = null;
        try {
            event = stripeClient.constructEvent(webhookPayload, stripeSignatureHeader, webhookSecret);
        } catch (Exception e) {

            log.error("Error processing Stripe webhook event: {}", e.getMessage());
            throw new StripeProviderException(ErrorResponseEnum.WEBHOOK_PROCESSING_ERROR.getErrorCode(),
                    ErrorResponseEnum.WEBHOOK_PROCESSING_ERROR.getErrorMessage(),
                    HttpStatus.BAD_REQUEST);
        }
        log.info("===> On Success From Service : Stripe webhook event processed successfully: {}", event.getId());

        log.info("===> On Success From Service : Stripe webhook event type: {}", event.getType());

        if (!SUCCEEDED_EVENTS_LIST.contains(event.getType())) {
            log.info("===> Ignoring Stripe webhook event Types: {}", event.getType());
            return "";
        }
        log.info("===> On Success From Service : Stripe webhook event type is in the succeeded events list: {}",
                event.getType());
        // Next steps: Implement your business logic
        stripeWebhookProcessing.processEvent(event);

        return "Webhook processed successfully";
    }

}
