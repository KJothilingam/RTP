package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Country Sub Division (CtrySubDvsn) tag within the Debtor Postal Address.
 * Identifies a subdivision of a country such as state, region, county.
 */
public class DbtrPstlAdrCtrySubDvsnTag extends Tag {

    private static final int LENGTH = 35; // Inferred length
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz ";
    private static final Random random = new Random();

    public DbtrPstlAdrCtrySubDvsnTag() {
        super(
            "DbtrPstlAdrCtrySubDvsn",
            "Country Sub Division",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr/PstlAdr/CtrySubDvsn",
            "Identifies a subdivision of a country such as state, region, county.",
            "Identifies the state (could include full name or two character state abbreviation).", // Inferred Product Usage
            "<CtrySubDvsn>", // Inferred XML Tag
            "[1..1]", // Inferred Occurrence (typically mandatory for structured address)
            "Max 35 alphanumeric characters", // Inferred Format
            LENGTH,
            "[a-zA-Z ]{1," + LENGTH + "}", // Inferred Regex for alphabetic and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "NY", // Inferred Example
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
