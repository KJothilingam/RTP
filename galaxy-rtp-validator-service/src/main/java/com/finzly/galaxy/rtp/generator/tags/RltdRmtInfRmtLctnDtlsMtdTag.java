package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Method (Mtd) tag within the Related Remittance Information Remittance Location Details.
 * Method used to deliver the remittance advice information.
 */
public class RltdRmtInfRmtLctnDtlsMtdTag extends Tag {

    private static final int LENGTH = 4;
    private static final String[] PERMITTED_CODES = {
        "EMAL", "URID"
    };
    private static final Random random = new Random();

    public RltdRmtInfRmtLctnDtlsMtdTag() {
        super(
            "RltdRmtInfRmtLctnDtlsMtd",
            "Method",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RltdRmtInf/RmtLctnDtls/Mtd",
            "Method used to deliver the remittance advice information.",
            null, // Product Usage not specified
            "<Mtd>",
            "[1..1]",
            "4 character code",
            LENGTH,
            "[A-Z]{4,4}", // Regex for exactly 4 uppercase letters
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "URID", // Example
            Collections.singletonMap("EMAL", "Remittance advice information must be sent through e-mail."), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random permitted code for demonstration
        return PERMITTED_CODES[random.nextInt(PERMITTED_CODES.length)];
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
