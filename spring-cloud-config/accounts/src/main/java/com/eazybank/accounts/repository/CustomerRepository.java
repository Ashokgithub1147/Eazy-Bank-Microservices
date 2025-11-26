package com.eazybank.accounts.repository;

import com.eazybank.accounts.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
    /**
     * Finds and returns optional customer object
     * @param mobileNumber
     */
    Optional<Customer> findByMobileNumber(String mobileNumber);

    @Modifying
    @Transactional
    void deleteByMobileNumber(String mobileNumber);
}
