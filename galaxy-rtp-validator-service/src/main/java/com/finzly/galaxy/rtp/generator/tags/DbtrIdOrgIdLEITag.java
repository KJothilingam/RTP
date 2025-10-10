package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the LEI (Legal Entity Identifier) tag within the Debtor Organisation Identification.
 * Legal Entity Identifier (LEI) is an identifier for legal entities participating in financial transactions.
 */
public class DbtrIdOrgIdLEITag extends Tag {

    private static final int LENGTH = 20;
    private static final String LEI_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public DbtrIdOrgIdLEITag() {
        super(
            "DbtrIdOrgIdLEI",
            "LEI",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr/Id/OrgId/LEI",
            "Legal Entity Identifier (LEI) is an identifier for legal entities participating in financial transactions.",
            null, // Product Usage not specified in image
            "<LEI>",
            "[1..1]",
            "Max 20 alphanumeric characters",
            LENGTH,
            "[A-Z0-9]{18,18}[0-9]{2,2}", // Regex for LEI format: 18 alphanumeric + 2 digits
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "12345678901234567890", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random LEI-like string for demonstration
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(LEI_CHARS.charAt(random.nextInt(LEI_CHARS.length())));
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
