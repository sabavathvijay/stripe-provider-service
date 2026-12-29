package com.hulkhiretech.payments.util;



import java.io.IOException;
import java.util.LinkedHashMap;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Component 
public class JsonUtil {

ObjectMapper objectMapper;

public JsonUtil(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
}

      public String prepareFormattedJson(String body) {
    
        try {
            LinkedHashMap<String, Object> map = objectMapper.readValue(body, LinkedHashMap.class);
            return objectMapper.writeValueAsString(map);
        } catch (IOException e) {
            
            log.error("Error while preparing formatted JSON: {}", e.getMessage());
            throw new RuntimeException("Failed to prepare formatted JSON", e);
        }
        }



        public <T> T convertJsonToObject(String json, Class<T> targetType) {
            try {
                return objectMapper.readValue(json, targetType);
            } catch (Exception e) {
                log.error("Error while converting JSON to object: {}", e.getMessage());
                throw new RuntimeException("Failed to convert JSON to object", e);
            }
        }

    }

    



