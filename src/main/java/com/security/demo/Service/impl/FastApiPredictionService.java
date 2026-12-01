
package com.security.demo.Service.impl;

import com.security.demo.Dto.Request.BatchPredictionRequest;
import com.security.demo.Dto.Request.CustomerFeaturesRequest;
import com.security.demo.Dto.Response.BatchPredictionResponse;
import com.security.demo.Dto.Response.CustomerPredictionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class FastApiPredictionService {

    private final RestTemplate restTemplate;

    @Value("${fastapi.base-url}")
    private String fastApiBaseUrl;

    // Predict one customer
    public CustomerPredictionResponse predict(
            CustomerFeaturesRequest request) {

        String url = fastApiBaseUrl + "/predict";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CustomerFeaturesRequest> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<CustomerPredictionResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        entity,
                        CustomerPredictionResponse.class
                );

        return response.getBody();
    }

    // Predict multiple customers
    public BatchPredictionResponse predictBatch(
            BatchPredictionRequest request) {

        String url = fastApiBaseUrl + "/predict/batch";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<BatchPredictionRequest> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<BatchPredictionResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        entity,
                        BatchPredictionResponse.class
                );

        return response.getBody();
    }
}
