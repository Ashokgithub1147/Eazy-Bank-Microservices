package com.eazybank.accounts.entity;

import com.eazybank.accounts.constants.AccountType;
import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class Accounts extends BaseEntity{

    @Id
    @Column(name="account_number")
    private Long accountNumber;

    @Column(name="account_type")
    private String accountType;

    @Column(name="customer_id")
    private Long customerId;

    @Column(name="branch_address")
    private  String branchAddress;

    @Column(name="communication_sw")
    private Boolean communicationSw;

    @Column(name="balance")
    private Double balance;

}
