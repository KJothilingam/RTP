package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Post Code (PstCd) tag within UltmtDbtrPstlAdr.
 * Identifier consisting of a group of letters and/or numbers that is added to a postal address to assist the sorting of mail.
 * Length: 16 characters
 */
public class UltmtDbtrPstlAdrPstCdTag extends Tag {
    
    private static final int LENGTH = 16;
    private static final Random random = new Random();
    private static final String[] SAMPLE_POST_CODES = {
        "10016", "90210", "10001", "60601", "33101", "02101", "75201", "98101", "30301", "85001"
    };

    public UltmtDbtrPstlAdrPstCdTag() {
        super(
            "UltmtDbtrPstlAdrPstCd",
            "Post Code",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/PstCd",
            "Identifier consisting of a group of letters and/or numbers that is added to a postal address to assist the sorting of mail.",
            null, // Product Usage not specified in image
            "<PstCd>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            "10016",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random post code from the sample list
        return SAMPLE_POST_CODES[random.nextInt(SAMPLE_POST_CODES.length)];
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
        
        // Basic validation - post code should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
