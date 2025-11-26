package com.eazybank.accounts.repository;

import com.eazybank.accounts.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts,Long> {
    /**
     * This method takes customerId as input and returns account object based on customerId matches in accounts table
     * @param customerId
     * @return optional accounts object
     */
    Optional<Accounts> findByCustomerId(Long customerId);

    /**
     * delete customer record
     * @param customerId
     */
    @Modifying
    @Transactional
    void deleteByCustomerId(Long customerId);
}
