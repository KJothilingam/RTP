package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Country (Ctry) tag within the Ultimate Creditor Postal Address.
 * Nation with its own government.
 */
public class UltmtCdtrPstlAdrCtryTag extends Tag {

    private static final int LENGTH = 2;
    private static final String COUNTRY_CODES = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random random = new Random();

    public UltmtCdtrPstlAdrCtryTag() {
        super(
            "UltmtCdtrPstlAdrCtry",
            "Country",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/PstlAdr/Ctry",
            "Nation with its own government.",
            null, // Product Usage not specified
            "<Ctry>",
            "[1..1]",
            "Max 2 alphabetic characters",
            LENGTH,
            "[A-Z]{2,2}", // Regex for exactly 2 uppercase letters
            Collections.singletonList("The code is checked against the list of country names obtained from the United Nations (ISO 3166, Alpha-2 code)."), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random 2-letter country code for demonstration
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(COUNTRY_CODES.charAt(random.nextInt(COUNTRY_CODES.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
