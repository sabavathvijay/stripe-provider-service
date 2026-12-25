package com.hulkhiretech.payments.service.interfaces;

public interface StripeWebhookService {

    String processEvent(String webhookPayload, String stripeSignatureHeader);

}
