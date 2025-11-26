package com.eazybank.accounts.service;

import com.eazybank.accounts.dto.CustomerDto;

public interface IAccountsService {
    /**
     * Creates customer account
     * @param customerDto
     */
    void createAccount(CustomerDto customerDto);

    /**
     * return customer info and customer account details
     * @param mobileNumber - input
     */
    CustomerDto fetchAccount(String mobileNumber);

    /**
     * updates customer info and account details other than account number
     * @param customerDto
     * @return either true/false based on update operation success/failure
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     * deletes user account
     * @param mobileNumber
     * @return either true/false based on delete operation success/failure
     */
    boolean deleteAccount(String mobileNumber);

    /**
     * update communication status of account creation
     * @param accountNumber
     * @return boolean whether communication was sent successfully or not
     */
    boolean updateCommunicationStatus(Long accountNumber);
}
