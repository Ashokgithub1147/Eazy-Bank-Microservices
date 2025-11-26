package com.eazybank.accounts.service.impl;

import com.eazybank.accounts.constants.AccountType;
import com.eazybank.accounts.constants.AccountsConstants;
import com.eazybank.accounts.dto.AccountsDto;
import com.eazybank.accounts.dto.AccountsMsgDto;
import com.eazybank.accounts.dto.CustomerDto;
import com.eazybank.accounts.entity.Accounts;
import com.eazybank.accounts.entity.Customer;
import com.eazybank.accounts.exception.CustomerAlreadyExistsException;
import com.eazybank.accounts.exception.ResourceNotFoundException;
import com.eazybank.accounts.mapper.AccountsMapper;
import com.eazybank.accounts.mapper.CustomerMapper;
import com.eazybank.accounts.repository.AccountsRepository;
import com.eazybank.accounts.repository.CustomerRepository;
import com.eazybank.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private static final Logger logger = LoggerFactory.getLogger(AccountsServiceImpl.class);
    private CustomerRepository customerRepository;
    private AccountsRepository accountsRepository;
    private StreamBridge streamBridge;
    /**
     * Creates customer account
     * @param customerDto
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        //map data to customer object
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
        //check customer exists or not
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customer.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw  new CustomerAlreadyExistsException("Customer already registered with given mobileNumber "
                    +customerDto.getMobileNumber());
        }
        //save customer
        Customer savedCustomer = customerRepository.save(customer);
        //save account
        Accounts savedAccount = accountsRepository.save(createNewAccount(savedCustomer,customerDto.getAccountsDto().getAccountType()));

        sendCommunication(savedAccount,savedCustomer);
    }

    private void sendCommunication(Accounts account, Customer customer){
        var accountsMsgDto = new AccountsMsgDto(account.getAccountNumber(), customer.getName(),customer.getEmail(),customer.getMobileNumber());
        logger.info("Sending communication request for the details {}",accountsMsgDto);
        var result = streamBridge.send("sendCommunication-out-0",accountsMsgDto);
        logger.info("Is the communication request successfully triggered?  {}",result);
    }
    /**
     * @param customer object
     * @return new account details
     */
    private Accounts createNewAccount(Customer customer, String accountType){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(accountType);
        newAccount.setBalance(0.0);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        logger.info("Account details: {}", newAccount);
        return newAccount;
    }

    /**
     * return customer info and customer account details
     * @param mobileNumber - input
     */
    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        //fetch customer object
        Customer customer = this.customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()->new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));
        //fetch account object
        Accounts account = this.accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(()->new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString()));
        //copy data to customerDto
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer,new CustomerDto());
        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(account,new AccountsDto()));
        //return data
        return customerDto;
    }

    /**
     * updates customer info and account details other than account number
     * @param customerDto
     * @return either true/false based on update operation success/failure
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();

        if (accountsDto != null) {
            //check for account existence
            Accounts account = this.accountsRepository.findById(accountsDto.getAccountNumber())
                    .orElseThrow(()->new ResourceNotFoundException("Account","accountId",accountsDto.getAccountNumber().toString()));
            //map accountsDto to account
            AccountsMapper.mapToAccounts(accountsDto, account);
            //save account record
            accountsRepository.save(account);

            //check for customer existence
            Customer customer = customerRepository.findById(account.getCustomerId())
                    .orElseThrow(()->new ResourceNotFoundException("Customer","customerId",account.getCustomerId().toString()));
            //map customerDto to customer
            CustomerMapper.mapToCustomer(customerDto, customer);

            //save customer record
            customerRepository.save(customer);
            isUpdated = true;
        }
        return isUpdated;
    }

    /**
     * deletes user account
     *
     * @param mobileNumber
     * @return either true/false based on delete operation success/failure
     */
    @Override
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()->new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));
        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }

    /**
     * update communication status of account creation
     *
     * @param accountNumber
     * @return boolean whether communication was sent successfully or not
     */
    @Override
    public boolean updateCommunicationStatus(Long accountNumber) {
        boolean isUpdated = false;
        if(accountNumber!=null){
            Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(
                    ()->new ResourceNotFoundException("Account","AccountNumber",accountNumber.toString()));
            accounts.setCommunicationSw(true);
            accountsRepository.save(accounts);
            isUpdated = true;
        }
        return isUpdated;
    }

}
