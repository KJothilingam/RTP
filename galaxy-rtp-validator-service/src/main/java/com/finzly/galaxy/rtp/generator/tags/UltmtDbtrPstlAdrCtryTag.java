package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Represents the Country (Ctry) tag within UltmtDbtrPstlAdr.
 * Nation with its own government.
 * Length: 2 characters
 */
public class UltmtDbtrPstlAdrCtryTag extends Tag {
    
    private static final int LENGTH = 2;
    private static final String REGEX = "[A-Z]{2,2}";
    private static final Random random = new Random();
    private static final String[] SAMPLE_COUNTRIES = {
        "US", "CA", "GB", "DE", "FR", "IT", "ES", "NL", "BE", "CH"
    };

    public UltmtDbtrPstlAdrCtryTag() {
        super(
            "UltmtDbtrPstlAdrCtry",
            "Country",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr/Ctry",
            "Nation with its own government.",
            null, // Product Usage not specified in image
            "<Ctry>",
            "[1..1]",
            null,
            LENGTH,
            REGEX,
            Collections.singletonList("The code is checked against the list of country names obtained from the United Nations (ISO 3166, Alpha-2 code)."),
            Collections.emptyMap(),
            Collections.emptyList(),
            "US",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random country code from the sample list
        return SAMPLE_COUNTRIES[random.nextInt(SAMPLE_COUNTRIES.length)];
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check regex pattern
        Pattern pattern = Pattern.compile(REGEX);
        if (!pattern.matcher(value).matches()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Basic validation - country code should be 2 uppercase letters
        return value.matches(REGEX) ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }
}
