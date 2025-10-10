package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Building Number (BldgNb) tag within UltmtDbtrPstlAdr.
 * Number that identifies the position of a building on a street.
 * Length: 16 characters
 */
public class UltmtDbtrPstlAdrBldgNbTag extends Tag {
    
    private static final int LENGTH = 16;
    private static final Random random = new Random();

    public UltmtDbtrPstlAdrBldgNbTag() {
        super(
            "UltmtDbtrPstlAdrBldgNb",
            "Building Number",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/BldgNb",
            "Number that identifies the position of a building on a street.",
            null, // Product Usage not specified in image
            "<BldgNb>",
            "[0..1]",
            null,
            LENGTH,
            null,
            Collections.singletonList("This is an optional field, even when Postal Address is present. Building number, when it is used, should be displayed to the end user directly ahead of Street Name. This field is not to be used as a second address line."),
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
        // Generate a random building number (1-9999)
        return String.valueOf(random.nextInt(9999) + 1);
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            // This is optional, so null/empty is valid
            return ValidationResult.valid();
        }
        
        // Check length
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Basic validation - building number should be numeric and not empty
        return !value.trim().isEmpty() && value.matches("\\d+") ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }
}
