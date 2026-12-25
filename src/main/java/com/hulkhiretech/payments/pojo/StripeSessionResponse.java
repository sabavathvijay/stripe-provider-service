package com.hulkhiretech.payments.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data 
public class StripeSessionResponse {

    private String id;
    private String url;
    
    @JsonProperty("payment_status")
    private String paymentStatus;

}
