package com.security.demo.Repository;

import com.security.demo.Entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {

    @Query(
            value = """
                    SELECT *
                    FROM customer c
                    WHERE (
                        :search = ''
                        OR COALESCE(c.display_name, '') ILIKE CONCAT('%', :search, '%')
                        OR CAST(c.client_id AS TEXT) LIKE CONCAT('%', :search, '%')
                    )
                    ORDER BY c.client_id ASC
                    """,
            countQuery = """
                    SELECT COUNT(*)
                    FROM customer c
                    WHERE (
                        :search = ''
                        OR COALESCE(c.display_name, '') ILIKE CONCAT('%', :search, '%')
                        OR CAST(c.client_id AS TEXT) LIKE CONCAT('%', :search, '%')
                    )
                    """,
            nativeQuery = true
    )
    Page<Customer> searchCustomers(
            @Param("search") String search,
            Pageable pageable
    );
}