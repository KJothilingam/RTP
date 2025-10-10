package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Town Name (TwnNm) tag within UltmtDbtrPstlAdr.
 * Name of a built-up area, with defined boundaries, and a local government.
 * Length: 35 characters
 */
public class UltmtDbtrPstlAdrTwnNmTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final Random random = new Random();
    private static final String[] SAMPLE_TOWNS = {
        "New York City", "Los Angeles", "Chicago", "Houston", "Phoenix",
        "Philadelphia", "San Antonio", "San Diego", "Dallas", "San Jose"
    };

    public UltmtDbtrPstlAdrTwnNmTag() {
        super(
            "UltmtDbtrPstlAdrTwnNm",
            "Town Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/TwnNm",
            "Name of a built-up area, with defined boundaries, and a local government.",
            null, // Product Usage not specified in image
            "<TwnNm>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            "New York City",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random town name from the sample list
        return SAMPLE_TOWNS[random.nextInt(SAMPLE_TOWNS.length)];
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
        
        // Basic validation - town name should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
