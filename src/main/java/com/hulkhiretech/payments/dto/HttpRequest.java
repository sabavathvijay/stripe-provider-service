package com.hulkhiretech.payments.dto;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;

import lombok.Data;
import lombok.NoArgsConstructor;


@Data 
@NoArgsConstructor 
public class HttpRequest {

  private HttpMethod method;
  private String url;
  private Object body;
  private HttpHeaders headers;


}
