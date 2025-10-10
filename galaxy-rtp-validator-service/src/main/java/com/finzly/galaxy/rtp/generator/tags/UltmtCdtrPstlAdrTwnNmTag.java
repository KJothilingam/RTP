package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Town Name (TwnNm) tag within the Ultimate Creditor Postal Address.
 * Name of a built-up area, with defined boundaries, and a local government.
 */
public class UltmtCdtrPstlAdrTwnNmTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHABETIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz ";
    private static final Random random = new Random();

    public UltmtCdtrPstlAdrTwnNmTag() {
        super(
            "UltmtCdtrPstlAdrTwnNm",
            "Town Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/PstlAdr/TwnNm",
            "Name of a built-up area, with defined boundaries, and a local government.",
            null, // Product Usage not specified
            "<TwnNm>",
            "[1..1]",
            "Max 35 alphabetic characters",
            LENGTH,
            "[a-zA-Z ]{1," + LENGTH + "}", // Regex for alphabetic and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "Chicago", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphabetic string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 35
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHABETIC_CHARS.charAt(random.nextInt(ALPHABETIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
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
