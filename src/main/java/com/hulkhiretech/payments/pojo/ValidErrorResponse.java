package com.hulkhiretech.payments.pojo;

import lombok.Data;
import lombok.Getter;

@Data
@Getter 
public class ValidErrorResponse {

    private final String code;
    private final String message;
    private final String type;
    private final String param; 
    

}
