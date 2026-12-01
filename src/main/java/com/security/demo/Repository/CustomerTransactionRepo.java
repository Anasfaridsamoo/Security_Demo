
package com.security.demo.Repository;

import com.security.demo.Entity.CustomerTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CustomerTransactionRepo
        extends JpaRepository<CustomerTransaction, Long> {

    List<CustomerTransaction> findByClientId(Integer clientId);

    List<CustomerTransaction> findByClientIdOrderByTransactionDateDesc(
            Integer clientId
    );

    List<CustomerTransaction>
    findByClientIdAndTransactionDateBetweenOrderByTransactionDateAsc(
            Integer clientId,
            LocalDate startDate,
            LocalDate endDate
    );
}
