package com.eazybank.loans.service;

import com.eazybank.loans.dto.LoansDto;

public interface ILoansService {
    /**
     *
     * @param mobileNumber - Mobile number of the customer
     */
    void createLoan(String mobileNumber);

    /**
     * Updates loan details
     * @param loansDto - Loan details object
     * @return boolean indicating if update of the record is successful or not
     */
    boolean updateLoan(LoansDto loansDto);

    /**
     * deletes customer loan
     * @param mobileNumber
     * @return boolean indicating if delete of the record is successful or not
     */
    boolean deleteLoan(String mobileNumber);

    /**
     * Fetches loan record with mobileNumber
     * @param mobileNumber - Mobile number of the customer
     * @return LoansDto object
     */
    LoansDto fetchLoan(String mobileNumber);
}
