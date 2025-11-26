package com.eazybank.accounts.dto;

import com.eazybank.accounts.constants.AccountType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Schema(
        name = "Accounts",
        description = "Schema to hold the Account information"
)
@Data
public class AccountsDto {

    @Schema(description = "Account Number of the Customer", example = "101034349093")
    @NotBlank(message = "AccountNumber can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "AccountNumber must be 10 digits")
    private Long accountNumber;

    @Schema(description = "Type of Account in EazyBank", example = "Savings")
    @NotNull(message = "AccountType can not be a null or empty")
    private String accountType;

    @Schema(description = "Eazy Bank branch address", example = "123, Dalal Street, Mumbai")
    @NotBlank(message = "BranchAddress can not be a null or empty")
    private  String branchAddress;

}
