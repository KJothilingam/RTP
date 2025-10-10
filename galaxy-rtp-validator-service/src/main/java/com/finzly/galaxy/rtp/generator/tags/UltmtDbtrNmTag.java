package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Name (Nm) tag within UltmtDbtr.
 * Name by which a party is known and which is usually used to identify that party.
 * Length: 140 characters
 */
public class UltmtDbtrNmTag extends Tag {
    
    private static final int LENGTH = 140;
    private static final Random random = new Random();
    private static final String[] SAMPLE_NAMES = {
        "John Smith", "Jane Doe", "Robert Johnson", "Maria Garcia", "David Brown",
        "Sarah Wilson", "Michael Davis", "Lisa Anderson", "James Taylor", "Jennifer Martinez"
    };

    public UltmtDbtrNmTag() {
        super(
            "UltmtDbtrNm",
            "Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Nm",
            "Name by which a party is known and which is usually used to identify that party.",
            null, // Product Usage not specified in image
            "<Nm>",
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
        // Generate a random name from the sample list
        return SAMPLE_NAMES[random.nextInt(SAMPLE_NAMES.length)];
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Name cannot be empty");
        }
        
        // Check length
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Name length exceeds " + LENGTH + " characters");
        }
        
        // Basic validation - name should not be empty and within length limit
        return ValidationResult.valid();
    }
}
