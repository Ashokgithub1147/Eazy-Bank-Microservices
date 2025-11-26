package com.eazybank.accounts.service.impl;

import com.eazybank.accounts.dto.*;
import com.eazybank.accounts.entity.Accounts;
import com.eazybank.accounts.entity.Customer;
import com.eazybank.accounts.exception.ResourceNotFoundException;
import com.eazybank.accounts.mapper.AccountsMapper;
import com.eazybank.accounts.mapper.CustomerMapper;
import com.eazybank.accounts.repository.AccountsRepository;
import com.eazybank.accounts.repository.CustomerRepository;
import com.eazybank.accounts.service.ICustomerService;
import com.eazybank.accounts.service.client.CardsFeignClient;
import com.eazybank.accounts.service.client.LoansFeignClient;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements ICustomerService {

    private static final Logger logger = org.apache.logging.log4j.LogManager.getLogger(CustomerServiceImpl.class);

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    private CardsFeignClient cardsFeignClient;
    private LoansFeignClient loansFeignClient;

    CustomerServiceImpl(AccountsRepository accountsRepository,
                    CustomerRepository customerRepository,
                    CardsFeignClient cardsFeignClient,
                    LoansFeignClient loansFeignClient) {
        this.accountsRepository = accountsRepository;
        this.customerRepository = customerRepository;
        this.cardsFeignClient = cardsFeignClient;
        this.loansFeignClient = loansFeignClient;
    }

    /**
     * @param mobileNumber
     * @return CustomerDetails based on mobile number
     */
    @Override
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId) {
        //fetch customer object
        Customer customer = this.customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()->new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));
        //fetch account object
        Accounts account = this.accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(()->new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString()));

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer, new CustomerDetailsDto());
        customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountsDto(account, new AccountsDto()));

        ResponseEntity<LoansDto> loansDtoResponseEntity = loansFeignClient.fetchLoanDetails(correlationId,mobileNumber);
        if(loansDtoResponseEntity!=null && loansDtoResponseEntity.getStatusCode().is2xxSuccessful()){
            customerDetailsDto.setLoansDto(loansDtoResponseEntity.getBody());
        }
        ResponseEntity<CardsDto> cardsDtoResponseEntity = cardsFeignClient.fetchCardDetails(correlationId,mobileNumber);
        if(cardsDtoResponseEntity!=null && cardsDtoResponseEntity.getStatusCode().is2xxSuccessful()){
            customerDetailsDto.setCardsDto(cardsDtoResponseEntity.getBody());
        }

        return customerDetailsDto;
    }

    /**
     * Delete customer based on mobile number
     *
     * @param mobileNumber
     * @return String message indicating the result of the deletion of customer
     */
    @Override
    public String deleteCustomer(String mobileNumber) {
        logger.info("Delete customer method started, mobile number:{}", mobileNumber);
        customerRepository.deleteByMobileNumber(mobileNumber);
        boolean customerDeleted = customerRepository.findByMobileNumber(mobileNumber).isEmpty();
        return customerDeleted?"Customer delete successfully for mobile number: "+mobileNumber:"Failed to delete customer for mobile number: "+mobileNumber;
    }
}
