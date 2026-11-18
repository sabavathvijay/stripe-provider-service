package com.hulkhiretech.payments.service.http;



import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.hulkhiretech.payments.dto.HttpRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class HttpServiceEngine {

        private final RestClient restClient;

     


        public String makeHttpCall(HttpRequest httpRequest) {

                log.info("Executing checkout session request in HTTP service engine");

   

                ResponseEntity<String> checkOutResponse = restClient.method(httpRequest.getMethod())
                                .uri(httpRequest.getUrl())
                                .headers(restClientHeaders -> restClientHeaders.addAll(httpRequest.getHeaders()))
                                .body(httpRequest.getBody())
                                .retrieve()
                                .toEntity(String.class);

                log.info("Response from Stripe API: {}", checkOutResponse.getBody());

                return checkOutResponse.getBody().toString();

        }
}
