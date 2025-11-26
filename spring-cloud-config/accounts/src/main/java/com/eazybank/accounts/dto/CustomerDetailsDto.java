package com.eazybank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(
        name = "CustomerDetails",
        description = "Schema to hold Customer, Accounts, Loans and Cards information"
)
@Data
public class CustomerDetailsDto {

    @Schema(description = "Name of the Customer", example = "Elon Musk")
    @NotBlank(message = "Name can not be a null or empty")
    @Size(min = 5, max = 50, message = "The length of the customer name should be between 5 and 30")
    private String name;

    @Schema(description = "Email address of the Customer", example = "elonmusk@eazybank.com")
    @NotBlank(message = "Email address can not be a null or empty")
    @Email(message = "Email address should be a valid value")
    private String email;

    @Schema(description = "Mobile Number of the Customer", example = "9349033938")
    @NotBlank(message = "MobileNumber can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(description = "Accounts information of the Customer")
    private AccountsDto accountsDto;

    @Schema(description = "Loans information of the Customer")
    private LoansDto loansDto;

    @Schema(description = "Cards information of the Customer")
    private CardsDto cardsDto;
}
