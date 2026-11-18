package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;

public interface CheckoutSessionService {

     String createCheckoutSession(CheckoutSessionRequest checkoutSessionRequest);
}
