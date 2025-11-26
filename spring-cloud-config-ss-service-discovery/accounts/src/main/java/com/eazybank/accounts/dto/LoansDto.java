package com.eazybank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(
        name = "Loans",
        description = "Schema to hold Loan information"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoansDto {

    @NotBlank(message = "Mobile number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    @Schema(description = "Mobile number of customer", example = "9348394889")
    private String mobileNumber;

    @NotBlank(message = "Loan number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "Loan number must be 12 digits")
    @Schema(description = "Loan number of customer", example = "459348394889")
    private String loanNumber;

    @NotBlank(message = "Loan type can not be null or empty")
    @Schema(description = "Type of the loan", example = "Home Loan")
    private String loanType;

    @PositiveOrZero(message = "Total loan amount should be greater than zero")
    @Schema(description = "Total loan amount", example = "100000")
    private Integer totalLoan;

    @PositiveOrZero(message = "Total loan amount paid should be equal or greater than zero")
    @Schema(description = "Total amount paid", example = "99000")
    private Integer amountPaid;

    @PositiveOrZero(message = "Total outstanding amount should be equal or greater than zero")
    @Schema(description = "Total outstanding amount against a loan", example = "99000")
    private Integer outstandingAmount;
}
