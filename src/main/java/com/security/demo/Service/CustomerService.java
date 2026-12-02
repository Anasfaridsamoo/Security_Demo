
package com.security.demo.Service;

import com.security.demo.Dto.Request.CustomerRequest;
import com.security.demo.Dto.Response.CustomerResponse;
import com.security.demo.Dto.Response.CustomerTransactionResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CustomerService {

    Page<CustomerResponse> getAllCustomers(
            int page, int size, String search
    );

    CustomerResponse getCustomerById(Integer id);

    CustomerResponse createCustomer(CustomerRequest req);

    CustomerResponse updateCustomer(Integer id, CustomerRequest req);

    void deleteCustomer(Integer id);

    List<CustomerTransactionResponse> getCustomerTransactions(
            Integer customerId
    );
}
