package com.eazybank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Schema(
        name = "Cards",
        description = "Schema to hold card details"
)
@Data
public class CardsDto {

    @Schema(description = "Mobile number of Customer", example = "9839348983")
    @NotBlank(message = "Mobile number can not be null or empty")
    @Pattern(regexp = "^$|[0-9]{10}",message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(description = "Card number of the customer", example = "122334343434")
    @NotBlank(message = "Card number can not be null or empty")
    @Pattern(regexp = "^$|[0-9]{12}",message = "Card number must be 12 digits")
    private String cardNumber;

    @Schema(description = "Type of the card", example = "Credit Card")
    @NotBlank(message = "Card Type can not be null or empty")
    private String cardType;

    @Schema(description = "Total amount limit available against a card", example = "100000")
    @Positive(message = "Total card limit should be greater than zero")
    private Integer totalLimit;

    @Schema(description = "Total amount used by the customer", example = "1000")
    @PositiveOrZero(message = "Total amount used should be equal or greater than zero")
    private Integer amountUsed;

    @Schema(description = "Total available amount against a card", example = "90000")
    @PositiveOrZero(message = "Total available amount should be equal or greater than zero")
    private Integer availableAmount;
}
