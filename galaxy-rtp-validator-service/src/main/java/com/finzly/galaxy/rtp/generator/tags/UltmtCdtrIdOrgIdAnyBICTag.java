package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Any BIC (AnyBIC) tag within the Ultimate Creditor Organisation Identification.
 * Business identification code of the organisation.
 */
public class UltmtCdtrIdOrgIdAnyBICTag extends Tag {

    private static final int LENGTH = 11;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public UltmtCdtrIdOrgIdAnyBICTag() {
        super(
            "UltmtCdtrIdOrgIdAnyBIC",
            "Any BIC",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/OrgId/AnyBIC",
            "Business identification code of the organisation.",
            null, // Product Usage not specified
            "<AnyBIC>",
            "[0..1]",
            "Max 11 alphanumeric characters",
            LENGTH,
            "[A-Z0-9]{4,4}[A-Z]{2,2}[A-Z0-9]{2,2}([A-Z0-9]{3,3}){0,1}", // Regex for BIC format
            Collections.singletonList("Only a valid Business Identifier Code is allowed. Business identifier codes for financial or non-financial institutions are registered by the ISO 9362 Registration Authority in the BIC directory, and consist of eight (8) or eleven (11) contiguous characters."), // Rules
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
        // Generate a random 11-character BIC for demonstration
        StringBuilder sb = new StringBuilder();
        // Institution code (4 alphanumeric)
        for (int i = 0; i < 4; i++) sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        // Country code (2 alphabetic)
        for (int i = 0; i < 2; i++) sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(random.nextInt(26)));
        // Location code (2 alphanumeric)
        for (int i = 0; i < 2; i++) sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        // Optional branch code (3 alphanumeric)
        if (random.nextBoolean()) { // 50% chance to include branch code
            for (int i = 0; i < 3; i++) sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        } else {
            // Pad with 'X' if 8 characters are generated and 11 is expected, or handle as 8-char BIC
            if (sb.length() == 8) {
                sb.append("XXX"); // Default to XXX for head office if no specific branch
            }
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.valid(); // Optional field
        }
        if (value.length() != 8 && value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
