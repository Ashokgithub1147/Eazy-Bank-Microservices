package com.eazybank.accounts.service;

import com.eazybank.accounts.dto.CustomerDetailsDto;

public interface ICustomerService {

    /**
     * Return customer details including accounts, loans, cards based on mobile number
     * @param mobileNumber
     * @return CustomerDetails based on mobile number
     */
    CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId);

    /**
     * Delete customer based on mobile number
     * @param mobileNumber
     * @return String message indicating the result of the deletion of customer
     */
    String deleteCustomer(String mobileNumber);
}
