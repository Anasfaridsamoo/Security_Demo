
package com.security.demo.Controller;

import com.security.demo.Dto.Request.CustomerRequest;
import com.security.demo.Dto.Request.PredictionDateRequest;
import com.security.demo.Dto.Response.CustomerPredictionResponse;
import com.security.demo.Dto.Response.CustomerResponse;
import com.security.demo.Dto.Response.CustomerTransactionResponse;
import com.security.demo.Service.impl.CustomerPredictionService;
import com.security.demo.Service.impl.CustomerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerServiceImpl service;
    private final CustomerPredictionService predictionService;

    @GetMapping
    public Page<CustomerResponse> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "25") int size,
            @RequestParam(defaultValue = "") String search) {

        return service.getAllCustomers(page, size, search);
    }

    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(
            @PathVariable Integer id) {

        return service.getCustomerById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse createCustomer(
            @Valid @RequestBody CustomerRequest req) {

        return service.createCustomer(req);
    }

    @PutMapping("/{id}")
    public CustomerResponse updateCustomer(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerRequest req) {

        return service.updateCustomer(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable Integer id) {

        service.deleteCustomer(id);
    }

    @GetMapping("/{id}/transactions")
    public List<CustomerTransactionResponse> getCustomerTransactions(
            @PathVariable Integer id) {

        return service.getCustomerTransactions(id);
    }

    // Predict one customer

    // Predict one customer using a snapshot date
    @PostMapping("/{id}/predict")
    public CustomerPredictionResponse predictCustomer(
            @PathVariable Integer id,
            @RequestBody PredictionDateRequest request
    ) {
        return predictionService.predictCustomer(
                id,
                request.snapshotDate()
        );
    }

    // Predict all eligible customers using a snapshot date
    @PostMapping("/predict/all")
    public List<CustomerPredictionResponse> predictAllCustomers(
            @RequestBody PredictionDateRequest request
    ) {
        return predictionService.predictAllCustomers(
                request.snapshotDate()
        );
    }

}
