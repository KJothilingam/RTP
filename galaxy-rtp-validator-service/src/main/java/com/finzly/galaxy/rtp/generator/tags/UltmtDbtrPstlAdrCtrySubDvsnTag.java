package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Country Sub Division (CtrySubDvsn) tag within UltmtDbtrPstlAdr.
 * Identifies a subdivision of a country such as state, region, county.
 * Length: 35 characters
 */
public class UltmtDbtrPstlAdrCtrySubDvsnTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final Random random = new Random();
    private static final String[] SAMPLE_STATES = {
        "NY", "CA", "TX", "FL", "IL", "PA", "OH", "GA", "NC", "MI"
    };

    public UltmtDbtrPstlAdrCtrySubDvsnTag() {
        super(
            "UltmtDbtrPstlAdrCtrySubDvsn",
            "Country Sub Division",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/CtrySubDvsn",
            "Identifies a subdivision of a country such as state, region, county.",
            "Identifies the state (could include full name or two character state abbreviation).",
            "<CtrySubDvsn>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            "NY",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random state from the sample list
        return SAMPLE_STATES[random.nextInt(SAMPLE_STATES.length)];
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
        
        // Basic validation - country sub division should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
