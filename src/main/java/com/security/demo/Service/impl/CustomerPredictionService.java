
package com.security.demo.Service.impl;

import com.security.demo.Dto.Request.BatchPredictionRequest;
import com.security.demo.Dto.Request.CustomerFeaturesRequest;
import com.security.demo.Dto.Response.BatchPredictionResponse;
import com.security.demo.Dto.Response.CustomerPredictionResponse;
import com.security.demo.Entity.Customer;
import com.security.demo.Repository.CustomerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerPredictionService {

    private final CustomerFeatureService featureService;
    private final FastApiPredictionService fastApiPredictionService;
    private final CustomerRepo customerRepo;

    // Save prediction result in PostgreSQL
    private void savePrediction(CustomerPredictionResponse prediction) {

        Customer customer = customerRepo.findById(
                prediction.getClient_id()
        ).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Customer not found: " + prediction.getClient_id()
        ));

        customer.setInactivityProbability(
                BigDecimal.valueOf(
                        prediction.getInactivity_probability()
                )
        );

        customer.setRiskCategory(
                prediction.getRisk_category()
        );

        customer.setPredictedInactivity(
                prediction.getPredicted_inactivity()
        );

        customer.setLastPredictionAt(LocalDateTime.now());

        customerRepo.save(customer);
    }

    // --------------------------------------------------
    // Predict one customer
    // --------------------------------------------------

    /**
     * Backward-compatible method.
     * Uses today's date.
     * <p>
     * For historical Berka data, use the method
     * that accepts snapshotDate.
     */
    @Transactional
    public CustomerPredictionResponse predictCustomer(Integer clientId) {
        return predictCustomer(clientId, LocalDate.now());
    }

    /**
     * Predict one customer using a specific snapshot date.
     */
    @Transactional
    public CustomerPredictionResponse predictCustomer(
            Integer clientId,
            LocalDate snapshotDate
    ) {

        validateSnapshotDate(snapshotDate);

        CustomerFeaturesRequest features =
                featureService.calculateFeatures(
                        clientId,
                        snapshotDate
                );

        CustomerPredictionResponse prediction =
                fastApiPredictionService.predict(features);

        savePrediction(prediction);

        return prediction;
    }

    // --------------------------------------------------
    // Predict all eligible customers
    // --------------------------------------------------

    /**
     * Backward-compatible method.
     * Uses today's date.
     * <p>
     * For historical Berka data, use the method
     * that accepts snapshotDate.
     */
    @Transactional
    public List<CustomerPredictionResponse> predictAllCustomers() {
        return predictAllCustomers(LocalDate.now());
    }

    /**
     * Predict all customers with transactions available
     * in the specified 180-day observation window.
     */
    @Transactional
    public List<CustomerPredictionResponse> predictAllCustomers(
            LocalDate snapshotDate
    ) {

        validateSnapshotDate(snapshotDate);

        List<Customer> customers = customerRepo.findAll();

        List<CustomerFeaturesRequest> featuresList =
                new ArrayList<>();

        for (Customer customer : customers) {

            try {
                CustomerFeaturesRequest features =
                        featureService.calculateFeatures(
                                customer.getClientId(),
                                snapshotDate
                        );

                featuresList.add(features);

            } catch (ResponseStatusException exception) {

                // Skip customers without transactions in
                // the selected observation window.
                if (exception.getStatusCode().value() != 400) {
                    throw exception;
                }
            }
        }

        if (featuresList.isEmpty()) {
            return List.of();
        }

        BatchPredictionRequest request =
                new BatchPredictionRequest(featuresList);

        BatchPredictionResponse response =
                fastApiPredictionService.predictBatch(request);

        List<CustomerPredictionResponse> predictions =
                response.getPredictions();

        for (CustomerPredictionResponse prediction : predictions) {
            savePrediction(prediction);
        }

        return predictions;
    }

    // --------------------------------------------------
    // Validation
    // --------------------------------------------------

    private void validateSnapshotDate(LocalDate snapshotDate) {

        if (snapshotDate == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Snapshot date is required"
            );
        }

        if (snapshotDate.isAfter(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Snapshot date cannot be in the future"
            );
        }
    }
}
