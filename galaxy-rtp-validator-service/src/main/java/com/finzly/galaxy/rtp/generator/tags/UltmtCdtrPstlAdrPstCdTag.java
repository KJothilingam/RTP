package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Post Code (PstCd) tag within the Ultimate Creditor Postal Address.
 * Identifier consisting of a group of letters and/or numbers that is added to a postal address to assist the sorting of mail.
 */
public class UltmtCdtrPstlAdrPstCdTag extends Tag {

    private static final int LENGTH = 16;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public UltmtCdtrPstlAdrPstCdTag() {
        super(
            "UltmtCdtrPstlAdrPstCd",
            "Post Code",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/PstlAdr/PstCd",
            "Identifier consisting of a group of letters and/or numbers that is added to a postal address to assist the sorting of mail.",
            null, // Product Usage not specified
            "<PstCd>",
            "[1..1]",
            "Max 16 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9]{1," + LENGTH + "}", // Regex for alphanumeric
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "10016", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 16
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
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
