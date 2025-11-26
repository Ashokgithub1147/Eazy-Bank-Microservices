package com.eazybank.accounts.mapper;

import com.eazybank.accounts.constants.AccountType;
import com.eazybank.accounts.constants.DepositType;

import java.util.EnumSet;
import java.util.Set;

public class AccountDepositMapper {
    public static Set<DepositType> map(AccountType accountType) {
        switch (accountType) {
            case SAVINGS:
            case CURRENT:
                return EnumSet.of(DepositType.DEMAND_DEPOSIT);

            case FIXED_DEPOSIT:
                return EnumSet.of(DepositType.FIXED_DEPOSIT, DepositType.TAX_SAVER_FD_DEPOSIT);

            case RECURRING_DEPOSIT:
                return EnumSet.of(DepositType.RECURRING_DEPOSIT);

            default:
                throw new IllegalArgumentException("Unknown account type: " + accountType);
        }
    }
}
