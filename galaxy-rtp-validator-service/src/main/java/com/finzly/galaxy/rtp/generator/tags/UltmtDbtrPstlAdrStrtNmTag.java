package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Street Name (StrtNm) tag within UltmtDbtrPstlAdr.
 * Name of a street or thoroughfare.
 * Length: 70 characters
 */
public class UltmtDbtrPstlAdrStrtNmTag extends Tag {
    
    private static final int LENGTH = 70;
    private static final Random random = new Random();
    private static final String[] SAMPLE_STREETS = {
        "Main Street", "Oak Avenue", "First Street", "Second Avenue", "Park Road",
        "Broadway", "Washington Street", "Lincoln Avenue", "Jefferson Road", "Madison Street"
    };

    public UltmtDbtrPstlAdrStrtNmTag() {
        super(
            "UltmtDbtrPstlAdrStrtNm",
            "Street Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/StrtNm",
            "Name of a street or thoroughfare.",
            null, // Product Usage not specified in image
            "<StrtNm>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            "Ave of the Americas, 17th floor",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random street name from the sample list
        return SAMPLE_STREETS[random.nextInt(SAMPLE_STREETS.length)];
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
        
        // Basic validation - street name should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
