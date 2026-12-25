package com.hulkhiretech.payments.exception;

public enum ErrorResponseEnum {

    GENERIC_ERROR("30005", "Stripe Response error, please try again later"),
    
    NO_RESPONSE("30001", "No response received from the provider"),

    GATWAY_TIMEOUT("30004", "Gateway timeout, please try again later"),

    SERVICE_UNAVAILABLE("30003", "Service is currently unavailable, please try   later") ,  
  
    WEBHOOK_PROCESSING_ERROR("30006", "Error processing Stripe webhook event");
    


    private final String errorCode;
    private final String errorMessage;

    ErrorResponseEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

}
