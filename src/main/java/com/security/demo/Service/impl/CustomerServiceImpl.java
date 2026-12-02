
package com.security.demo.Service.impl;

import com.security.demo.Dto.Request.CustomerRequest;
import com.security.demo.Dto.Request.CustomerTransactionRequest;
import com.security.demo.Dto.Response.CustomerResponse;
import com.security.demo.Dto.Response.CustomerTransactionResponse;
import com.security.demo.Entity.Customer;
import com.security.demo.Entity.CustomerTransaction;
import com.security.demo.Repository.CustomerRepo;
import com.security.demo.Repository.CustomerTransactionRepo;
import com.security.demo.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo repo;
    private final CustomerTransactionRepo transactionRepo;
    private final ModelMapper modelMapper;

    private CustomerResponse mapToResponse(Customer customer) {
        return modelMapper.map(customer, CustomerResponse.class);
    }

    @Override
    public Page<CustomerResponse> getAllCustomers(
            int page, int size, String search) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination parameters"
            );
        }

        String searchValue = search == null ? "" : search.trim();

        return repo.searchCustomers(
                searchValue,
                PageRequest.of(page, size)
        ).map(this::mapToResponse);
    }

    @Override
    public CustomerResponse getCustomerById(Integer id) {

        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found"
                ));

        return mapToResponse(customer);
    }

    @Override
    @Transactional
    public CustomerResponse createCustomer(CustomerRequest req) {

        // 1. Create customer
        Customer customer = new Customer();

        customer.setDisplayName(req.displayName());
        customer.setGender(req.gender());
        customer.setBirthDate(req.birthDate());
        customer.setDistrictId(req.districtId());
        customer.setAccountId(req.accountId());
        customer.setAccountCreated(req.accountCreated());
        customer.setStatementFreq(req.statementFreq());

        // 2. Save customer and generate clientId
        Customer savedCustomer = repo.save(customer);

        // 3. Get submitted transactions
        List<CustomerTransactionRequest> transactions =
                req.transactions();

        // 4. Save transactions if provided
        if (transactions != null && !transactions.isEmpty()) {

            List<CustomerTransaction> transactionEntities =
                    transactions.stream()
                            .map(transaction -> mapToTransaction(
                                    transaction,
                                    savedCustomer.getClientId()
                            ))
                            .toList();

            transactionRepo.saveAll(transactionEntities);
        }

        // 5. Return customer response
        return mapToResponse(savedCustomer);
    }

    private CustomerTransaction mapToTransaction(
            CustomerTransactionRequest req,
            Integer clientId) {

        CustomerTransaction transaction = new CustomerTransaction();

        transaction.setClientId(clientId);
        transaction.setTransactionDate(req.transactionDate());
        transaction.setTransactionType(req.transactionType());
        transaction.setOperation(req.operation());
        transaction.setAmount(req.amount());
        transaction.setBalance(req.balance());
        transaction.setKSymbol(req.kSymbol());
        transaction.setBank(req.bank());
        transaction.setCounterpartyAccount(req.counterpartyAccount());

        return transaction;
    }

    @Override
    public CustomerResponse updateCustomer(
            Integer id, CustomerRequest req) {

        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found"
                ));

        modelMapper.map(req, customer);

        return mapToResponse(repo.save(customer));
    }

    @Override
    public void deleteCustomer(Integer id) {

        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found"
                ));

        repo.delete(customer);
    }


    @Override
    public List<CustomerTransactionResponse> getCustomerTransactions(
            Integer customerId) {

        // Check whether customer exists
        if (!repo.existsById(customerId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found"
            );
        }

        // Retrieve transactions, newest first
        List<CustomerTransaction> transactions =
                transactionRepo.findByClientIdOrderByTransactionDateDesc(
                        customerId
                );

        // Convert entities into response DTOs
        return transactions.stream()
                .map(transaction -> new CustomerTransactionResponse(
                        transaction.getTransactionId(),
                        transaction.getClientId(),
                        transaction.getTransactionDate(),
                        transaction.getTransactionType(),
                        transaction.getOperation(),
                        transaction.getAmount(),
                        transaction.getBalance(),
                        transaction.getKSymbol(),
                        transaction.getBank(),
                        transaction.getCounterpartyAccount()
                ))
                .toList();
    }

}
