package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Instruction Identification (InstrId) tag.
 * Format: YYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn
 * - YYYYMMDD: File creation date (8 characters)
 * - bbbbbbbbbbb: Participant ID (11 characters)
 * - B: Message generation source (1 character)
 * - AAA: Discretionary bank field (4 characters)
 * - nnnnnnnnnnn: Message serial number (11 characters)
 */
public class InstrIdTag extends Tag {
    
    private static final String FORMAT_PATTERN = "YYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn";
    private static final int LENGTH = 35;
    private static final String REGEX = "[0-9]{4}(((01|03|05|07|08|10|12)((0[1-9])|([1-2][0-9])|(3[0-1])))|((04|06|09|11)((0[1-9])|([1-2][0-9])|30))|((02)((0[1-9])|([1-2][0-9]))))[A-Z0-9]{11}.*";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final Random random = new Random();

    public InstrIdTag() {
        super(
            "InstrId",
            "Instruction Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtId/InstrId",
            "Unique identification, as assigned by an instructing party for an instructed party, to unambiguously identify the instruction.",
            "The Instruction Identifier is assigned by the Debtor FI to uniquely identify a single Credit Transfer within a pacs.008 throughout its existence within RTP. The Instruction ID is the unique identifier that is persisted in the transactional database as the primary means of subsequent reference for the Credit Transfer (i.e. for reports and inquiries). The uniqueness of an instruction is determined by the Instruction Identification and is based on the format below. RTP will use the Instruction ID to perform a check for a duplicate transaction within the duplicate checking period and as a reference to the payment instruction in other non-payment messages (i.e. Payment Acknowledgment by Receiver, Request for Information, etc.).",
            "<InstrId>",
            "[1..1]",
            FORMAT_PATTERN,
            LENGTH,
            REGEX,
            Arrays.asList(
                "The first 20 characters of Instruction Identification are validated for structural alignment in accordance with the format specification."
            ),
            Collections.emptyMap(),
            Collections.emptyList(),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // YYYYMMDD (8 chars)
        String datePart = LocalDate.now().format(DATE_FORMATTER);
        
        // Participant ID (11 chars - alphanumeric)
        String participantId = generateRandomAlphaNumeric(11);
        
        // Message generation source (1 char - "B" for Participant)
        String source = "B";
        
        // Discretionary bank field (4 chars - alphanumeric)
        String bankField = generateRandomAlphaNumeric(4);
        
        // Message serial number (11 chars - numeric)
        String serialNumber = generateSerialNumber();
        
        return datePart + participantId + source + bankField + serialNumber;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Validate using regex
        if (!value.matches(REGEX)) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Additional structural validation for first 20 characters
        if (value.length() >= 20) {
            String first20 = value.substring(0, 20);
            return validateFirst20Characters(first20);
        }
        
        return ValidationResult.valid();
    }

    private ValidationResult validateFirst20Characters(String first20) {
        // YYYYMMDD (Pos 01-08)
        String datePart = first20.substring(0, 8);
        try {
            LocalDate.parse(datePart, DATE_FORMATTER);
        } catch (Exception e) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Participant ID (Pos 09-19) - 11 alphanumeric characters
        String participantId = first20.substring(8, 19);
        return participantId.matches("[A-Z0-9]{11}") ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    private String generateRandomAlphaNumeric(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    private String generateSerialNumber() {
        // Generate 11-digit serial number
        return String.format("%011d", random.nextInt(1000000000));
    }
}
