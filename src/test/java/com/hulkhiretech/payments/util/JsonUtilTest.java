package com.hulkhiretech.payments.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payments.pojo.CheckoutSessionRequest;

class JsonUtilTest {

    private final JsonUtil jsonUtil = new JsonUtil(new ObjectMapper());

    @Test
    void convertJsonToObjectMapsJsonToTargetType() {
        String json = """
                {
                  "cancelUrl": "https://example.com/cancel",
                  "successUrl": "https://example.com/success",
                  "lineItems": [
                    {
                      "quantity": 2,
                      "currency": "usd",
                      "productName": "Test product",
                      "unitAmount": 1500
                    }
                  ]
                }
                """;

        CheckoutSessionRequest result =
                jsonUtil.convertJsonToObject(json, CheckoutSessionRequest.class);

        assertEquals("https://example.com/cancel", result.getCancelUrl());
        assertEquals("https://example.com/success", result.getSuccessUrl());
        assertEquals(2, result.getLineItems().get(0).getQuantity());
        assertEquals("usd", result.getLineItems().get(0).getCurrency());
        assertEquals("Test product", result.getLineItems().get(0).getProductName());
        assertEquals(1500, result.getLineItems().get(0).getUnitAmount());
    }
}
