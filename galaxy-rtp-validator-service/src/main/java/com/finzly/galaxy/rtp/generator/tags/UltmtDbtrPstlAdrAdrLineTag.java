package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Address Line (AdrLine) tag within UltmtDbtrPstlAdr.
 * Information that locates and identifies a specific address, as defined by postal services, presented in free format text.
 * Length: 70 characters
 */
public class UltmtDbtrPstlAdrAdrLineTag extends Tag {
    
    private static final int LENGTH = 70;
    private static final Random random = new Random();
    private static final String[] SAMPLE_ADDRESS_LINES = {
        "c/o The Clearing House", "Suite 100", "Apt 2B", "Floor 17", "Unit 5"
    };

    public UltmtDbtrPstlAdrAdrLineTag() {
        super(
            "UltmtDbtrPstlAdrAdrLine",
            "Address Line",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/AdrLine",
            "Information that locates and identifies a specific address, as defined by postal services, presented in free format text.",
            null, // Product Usage not specified in image
            "<AdrLine>",
            "[0..1]",
            null,
            LENGTH,
            null,
            Collections.singletonList("Only one occurrence of this field is permitted and it is to be used as an 'Address Line 2'. When displaying an address to an end user, this field should appear directly after or below Street Name and directly before or above Town Name."),
            Collections.emptyMap(),
            Collections.emptyList(),
            "c/o The Clearing House",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random address line from the sample list
        return SAMPLE_ADDRESS_LINES[random.nextInt(SAMPLE_ADDRESS_LINES.length)];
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
        
        // Basic validation - address line should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
