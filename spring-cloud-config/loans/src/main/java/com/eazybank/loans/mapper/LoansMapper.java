package com.eazybank.loans.mapper;

import com.eazybank.loans.dto.LoansDto;
import com.eazybank.loans.entity.Loans;

public class LoansMapper {
    public static Loans mapToLoans(LoansDto loansDto, Loans loan){
        loan.setLoanType(loansDto.getLoanType());
        loan.setLoanNumber(loansDto.getLoanNumber());
        loan.setMobileNumber(loansDto.getMobileNumber());
        loan.setTotalLoan(loansDto.getTotalLoan());
        loan.setAmountPaid(loansDto.getAmountPaid());
        loan.setOutstandingAmount(loansDto.getOutstandingAmount());
        return loan;
    }
    public static LoansDto mapToLoansDto(Loans loan, LoansDto loansDto){
        loansDto.setLoanType(loan.getLoanType());
        loansDto.setTotalLoan(loan.getTotalLoan());
        loansDto.setAmountPaid(loan.getAmountPaid());
        loansDto.setOutstandingAmount(loan.getOutstandingAmount());
        loansDto.setMobileNumber(loan.getMobileNumber());
        loansDto.setLoanNumber(loan.getLoanNumber());
        return loansDto;
    }
}
