package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Proprietary (Prtry) tag within the Discount Applied Amount Type.
 * Specifies the amount type, in a free-text form.
 */
public class DscntApldAmtTpPrtryTag extends Tag {

    private static final int LENGTH = 4;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random random = new Random();

    public DscntApldAmtTpPrtryTag() {
        super(
            "DscntApldAmtTpPrtry",
            "Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocAmt/DscntApldAmt/Tp/Prtry",
            "Specifies the amount type, in a free-text form.",
            null, // Product Usage not specified
            "<Prtry>",
            "[1..1]",
            "Max 4 alphanumeric characters",
            LENGTH,
            "^[a-zA-Z0-9]{1," + LENGTH + "}$", // Regex for alphanumeric
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "ABCD", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 4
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
