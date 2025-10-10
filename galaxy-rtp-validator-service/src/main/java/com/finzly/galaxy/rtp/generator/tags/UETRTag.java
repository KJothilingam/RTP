package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;

/**
 * Represents the Universal End-to-End Transaction Reference (UETR) tag.
 * A unique reference for a payment transaction, typically a UUID.
 * Length: 36 characters (UUID format)
 */
public class UETRTag extends Tag {
    
    private static final int LENGTH = 36;
    private static final String REGEX = "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}";

    public UETRTag() {
        super(
            "UETR",
            "Universal End-to-End Transaction Reference",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtId/UETR",
            "Universal End-to-End Transaction Reference. This is a unique reference for a payment transaction, typically a UUID.",
            "The UETR is a unique identifier that can be used to track a payment transaction across different systems and networks.",
            "<UETR>",
            "[0..1]",
            "UUID",
            LENGTH,
            REGEX,
            Collections.emptyList(),
            Collections.emptyMap(),
            Arrays.asList(
                "The UETR is optional and can be used for enhanced transaction tracking and reconciliation.",
                "It follows the standard UUID format with 36 characters including hyphens."
            ),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a standard UUID
        return UUID.randomUUID().toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            // UETR is optional, so null/empty is valid
            return ValidationResult.valid();
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check UUID format using regex
        return value.matches(REGEX) ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }
}
