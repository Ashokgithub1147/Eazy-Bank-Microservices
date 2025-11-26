package com.eazybank.loans.repository;

import com.eazybank.loans.entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoansRepository extends JpaRepository<Loans,Long> {

    /**
     * Return loan record if it exists otherwise return empty
     * @param mobileNumber - Mobile number of the customer
     * @return Optional Loans object
     */
    Optional<Loans> findByMobileNumber(String mobileNumber);

    /**
     * Return loan record if it exists otherwise return empty
     * @param loanNumber - Loan number of the customer
     * @return Optional Loans object
     */
    Optional<Loans> findByLoanNumber(String loanNumber);
}
