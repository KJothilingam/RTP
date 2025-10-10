package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Address Line (AdrLine) tag within the Ultimate Creditor Postal Address.
 * Information that locates and identifies a specific address, as defined by postal services, presented in free format text.
 */
public class UltmtCdtrPstlAdrAdrLineTag extends Tag {

    private static final int LENGTH = 70;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public UltmtCdtrPstlAdrAdrLineTag() {
        super(
            "UltmtCdtrPstlAdrAdrLine",
            "Address Line",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/PstlAdr/AdrLine",
            "Information that locates and identifies a specific address, as defined by postal services, presented in free format text.",
            null, // Product Usage not specified
            "<AdrLine>",
            "[0..1]",
            "Max 70 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("This field is permitted only once and is to be used as an 'Address Line 2'. When displayed to an end user, it should appear directly after or below 'Street Name' and directly before or above 'Town Name'."), // Notes
            "c/o The Clearing House", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 70
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.valid(); // Optional field
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
