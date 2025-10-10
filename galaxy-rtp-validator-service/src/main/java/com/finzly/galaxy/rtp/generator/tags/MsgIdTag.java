package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Represents the Message Identification (MsgId) tag.
 * Format: MYYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn
 * - M: Fixed prefix
 * - YYYYMMDD: File creation date
 * - bbbbbbbbbbb: Participant ID (11 characters)
 * - B: Message generation source
 * - AAA: Discretionary bank field (3 characters)
 * - nnnnnnnnnnn: Message serial number (up to 11 numeric characters)
 */
public class MsgIdTag extends Tag {
    
    private static final String FORMAT_PATTERN = "MYYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn";
    private static final String REGEX = "M[0-9]{4}(((01|03|05|07|08|10|12)((0[1-9])|([1-2][0-9])|(3[0-1]))) | ((04|06|09|11)((0[1-9])|([1-2][0-9])|30)) | ((02)((0[1-9])|([1-2][0-9]))))[A-Z0-9]{11}.*";
    private static final int LENGTH = 35;
    private static final String PREFIX = "M";
    private static final String GENERATION_SOURCE = "B";
    
    private static final Random random = new Random();

    public MsgIdTag() {
        super(
            "MsgId",
            "Message Identification",
            "FITOFICstmrCdtTrf/GrpHdr/MsgId",
            "Point to point reference, as assigned by the instructing party, and sent to the next party in the chain to unambiguously identify the message.",
            "The instructing party has to make sure that MessageIdentification is unique per instructed party for a pre-agreed period.",
            "<MsgId>",
            "[1..1]",
            FORMAT_PATTERN,
            LENGTH,
            REGEX,
            Arrays.asList(
                "The first 20 characters of Message Identification are validated for structural alignment in accordance with the format specification."
            ),
            Collections.singletonMap("650", "If structural validation fails, the RTP Network will reject with code '650' in Administration Advice message (admi.002)."),
            Arrays.asList("The Message Identifier in the message received by RTP passes untouched by RTP to the Instructed Agent (Creditor FI)."),
            generateExampleValue(),
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate current date in YYYYMMDD format
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        
        // Generate 11-character participant ID (alphanumeric)
        String participantId = generateRandomAlphaNumeric(11);
        
        // Generate 3-character discretionary bank field
        String discretionaryField = generateRandomAlphaNumeric(3);
        
        // Generate message serial number (up to 11 numeric characters)
        String serialNumber = generateSerialNumber();
        
        return PREFIX + date + participantId + GENERATION_SOURCE + discretionaryField + serialNumber;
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
        
        // Check prefix
        if (!value.startsWith(PREFIX)) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Validate using regex
        Pattern pattern = Pattern.compile(REGEX);
        Matcher matcher = pattern.matcher(value);
        if (!matcher.matches()) {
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
        // M + YYYYMMDD + bbbbbbbbbbb (11 chars)
        if (first20.length() != 20) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check M prefix
        if (first20.charAt(0) != 'M') {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check date part (positions 1-8)
        String datePart = first20.substring(1, 9);
        try {
            LocalDate.parse(datePart, DateTimeFormatter.ofPattern("yyyyMMdd"));
        } catch (Exception e) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check participant ID (positions 9-19) - should be alphanumeric
        String participantId = first20.substring(9, 20);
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
        // Generate a serial number with up to 11 digits
        int serialLength = 1 + random.nextInt(11); // 1 to 11 digits
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < serialLength; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    private static String generateExampleValue() {
        return "M2024120112345678901BXYZ123456789";
    }
}
