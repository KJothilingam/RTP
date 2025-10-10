package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Country Of Birth (CtryOfBirth) tag within the Ultimate Creditor Private Identification Date And Place Of Birth.
 * Country where a person was born.
 */
public class UltmtCdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag extends Tag {

    private static final int LENGTH = 2;
    private static final String COUNTRY_CODES = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random random = new Random();

    public UltmtCdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag() {
        super(
            "UltmtCdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirth",
            "Country Of Birth",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/PrvtId/DtAndPlcOfBirth/CtryOfBirth",
            "Country where a person was born.",
            null, // Product Usage not specified
            "<CtryOfBirth>",
            "[1..1]",
            "Max 2 alphabetic characters",
            LENGTH,
            "[A-Z]{2,2}", // Regex for exactly 2 uppercase letters
            Collections.singletonList("The code is checked against the list of country names obtained from the United Nations (ISO 3166, Alpha-2 code)."), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "BE", // Example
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
