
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


    @Transactional
    public CustomerPredictionResponse predictCustomer(Integer clientId) {
        return predictCustomer(clientId, LocalDate.now());
    }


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
        System.out.println("===== CUSTOMER FEATURES =====");
        System.out.println("Client ID: " + features.getClient_id());
        System.out.println("Days since last transaction: " + features.getDays_since_last_transaction());
        System.out.println("Transactions 30d: " + features.getTransactions_30d());
        System.out.println("Transactions 90d: " + features.getTransactions_90d());
        System.out.println("Transactions 180d: " + features.getTransactions_180d());
        System.out.println("Active months: " + features.getActive_months_180d());
        System.out.println("Average amount: " + features.getAverage_amount());
        System.out.println("Total amount: " + features.getTotal_amount());
        System.out.println("Amount std: " + features.getAmount_std());
        System.out.println("Average balance: " + features.getAverage_balance());
        System.out.println("Latest balance: " + features.getLatest_balance());
        System.out.println("Recent activity change: " + features.getRecent_activity_change());
        System.out.println("=============================");
        CustomerPredictionResponse prediction =
                fastApiPredictionService.predict(features);
        System.out.println("===== MODEL PREDICTION =====");
        System.out.println("Probability: " + prediction.getInactivity_probability());
        System.out.println("Risk category: " + prediction.getRisk_category());
        System.out.println("Predicted inactivity: " + prediction.getPredicted_inactivity());
        System.out.println("============================");

        savePrediction(prediction);

        return prediction;
    }

    @Transactional
    public List<CustomerPredictionResponse> predictAllCustomers() {
        return predictAllCustomers(LocalDate.now());
    }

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
