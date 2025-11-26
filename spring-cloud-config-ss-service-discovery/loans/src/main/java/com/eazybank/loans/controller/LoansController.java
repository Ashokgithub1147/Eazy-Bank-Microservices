package com.eazybank.loans.controller;

import com.eazybank.loans.constants.LoansConstants;
import com.eazybank.loans.dto.ErrorResponseDto;
import com.eazybank.loans.dto.LoansContactInfoDto;
import com.eazybank.loans.dto.LoansDto;
import com.eazybank.loans.dto.ResponseDto;
import com.eazybank.loans.service.ILoansService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "CRUD REST APIs for Loans in EazyBank",
        description = "CRUD REST APIs in EazyBank to CREATE,UPDATE,FETCH and DELETE loan details"
)
@RestController
@RequestMapping("/api")
@Validated
public class LoansController {

    private static final Logger logger = org.apache.logging.log4j.LogManager.getLogger(LoansController.class);

    private ILoansService iLoansService;

    @Value("${build.version}")
    private String buildVersion;

    private Environment environment;

    private LoansContactInfoDto loansContactInfo;

    public LoansController(ILoansService iLoansService, Environment environment, LoansContactInfoDto loansContactInfo) {
        this.loansContactInfo = loansContactInfo;
        this.iLoansService = iLoansService;
        this.environment = environment;
    }
    @GetMapping("/test")
    public String testLoansService(){
        return "Loans Service running!!";
    }
    @Operation(
            summary = "Create Loan REST API",
            description = "REST API to create new loan inside EazyBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP status CREATED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP status INTERNAL SERVER ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createLoan(
            @RequestParam
                @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
                String mobileNumber){

        iLoansService.createLoan(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(LoansConstants.STATUS_201,LoansConstants.MESSAGE_201));
    }

    @Operation(
            summary = "Update Loan REST API",
            description = "Rest API to update loan details based on mobile number in EazyBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "HTTP Status EXPECTATION_FAILED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status INTERNAL_SERVER_ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateLoan(@Valid @RequestBody LoansDto loansDto){
        boolean isUpdated = iLoansService.updateLoan(loansDto);
        if(isUpdated){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(LoansConstants.STATUS_200,LoansConstants.MESSAGE_200));
        }else{
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(LoansConstants.MESSAGE_417_UPDATE,LoansConstants.MESSAGE_417_UPDATE));
        }
    }

    @Operation(
            summary = "Fetch loan details REST API",
            description = "REST API to fetch loan details with mobile number of the customer"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP status INTERNAL_SERVER_ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("/fetch")
    public ResponseEntity<LoansDto> fetchLoanDetails(
            @RequestHeader(name="eazybank-correlation-id", required=false)
                String correlationId,
            @RequestParam
                @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                String mobileNumber){
        logger.debug("fetch LoanDetails method start");
        LoansDto loansDto = iLoansService.fetchLoan(mobileNumber);
        logger.debug("fetch LoanDetails method end");
        return ResponseEntity.status(HttpStatus.OK).body(loansDto);
    }

    @Operation(
            summary = "Delete loan record REST API",
            description = "REST API to delete loan record with mobile number in EazyBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "HTTP status EXPECTATION_FAILED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP status INTERNAL_SERVER_ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
        }
    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteLoan(
            @RequestParam
                @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                String mobileNumber){
        boolean isLoanDeleted = iLoansService.deleteLoan(mobileNumber);
        if(isLoanDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(LoansConstants.STATUS_200,LoansConstants.MESSAGE_200));
        }else{
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(LoansConstants.STATUS_417,LoansConstants.MESSAGE_417_DELETE));
        }
    }

    @Operation(
            summary = "Loans Service Build Version REST API",
            description = "REST API to fetch the build version of Loans Microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP status INTERNAL_SERVER_ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("/build-info")
    public ResponseEntity<String> buildVersion(){
        return ResponseEntity.status(HttpStatus.OK).body("Loans Service - Version: " + buildVersion);
    }

    @Operation(
            summary = "Java Version REST API",
            description = "REST API to fetch the Java version used by Loans Microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP status INTERNAL_SERVER_ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("/java-version")
    public ResponseEntity<String> javaVersion(){
        String javaVersion = environment.getProperty("JAVA_HOME");
        return ResponseEntity.status(HttpStatus.OK).body("Java Version - " + javaVersion);
    }

    @Operation(
            summary = "Loans Contact Info REST API",
            description = "REST API to fetch the contact information for Loans Microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP status INTERNAL_SERVER_ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("/contact-info")
    public ResponseEntity<LoansContactInfoDto> contactInfo(){
        logger.debug("Invoked Loans contact-info API");
//        throw new RuntimeException();
        return ResponseEntity.status(HttpStatus.OK).body(loansContactInfo);
    }
}
