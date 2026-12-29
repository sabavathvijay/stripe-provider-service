package com.hulkhiretech.payments.pojo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
public class CheckoutSessionResponse {
    String providerRef;
    String hostedPageUrl;


}
