package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within UltmtDbtrOrgIdOthr.
 * Identification assigned by an institution.
 * Length: 35 characters
 */
public class UltmtDbtrOrgIdOthrIdTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public UltmtDbtrOrgIdOthrIdTag() {
        super(
            "UltmtDbtrOrgIdOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId/Othr/Id",
            "Identification assigned by an institution.",
            null, // Product Usage not specified in image
            "<Id>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a unique alphanumeric identification
        // Format: ORG-{timestamp}-{random}
        String timestamp = String.valueOf(System.currentTimeMillis() % 1000000); // 6 digits
        String randomPart = generateRandomAlphaNumeric(8);
        String generatedId = "ORG-" + timestamp + "-" + randomPart;
        
        // Ensure it fits within 35 characters
        if (generatedId.length() > LENGTH) {
            return generatedId.substring(0, LENGTH);
        }
        
        return generatedId;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Basic alphanumeric validation
        return value.matches("[A-Za-z0-9\\-_]{1,35}") ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    private String generateRandomAlphaNumeric(int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return builder.toString();
    }
}
