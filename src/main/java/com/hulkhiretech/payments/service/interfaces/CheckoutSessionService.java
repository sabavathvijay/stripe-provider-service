package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;
import com.hulkhiretech.payments.pojo.CheckoutSessionResponse;

public interface CheckoutSessionService {

      CheckoutSessionResponse createCheckoutSession(CheckoutSessionRequest checkoutSessionRequest);
}
