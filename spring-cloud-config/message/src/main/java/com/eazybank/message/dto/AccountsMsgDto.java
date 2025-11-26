package com.eazybank.message.dto;

/**
 *
 * @param accountNumber
 * @param name
 * @param mobileNumber
 */
public record AccountsMsgDto(Long accountNumber, String name, String mobileNumber) {
}
