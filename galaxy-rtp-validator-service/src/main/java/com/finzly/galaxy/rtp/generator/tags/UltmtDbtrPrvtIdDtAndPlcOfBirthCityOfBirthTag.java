package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the City Of Birth (CityOfBirth) tag within UltmtDbtrPrvtIdDtAndPlcOfBirth.
 * City where a person was born.
 * Length: 35 characters
 */
public class UltmtDbtrPrvtIdDtAndPlcOfBirthCityOfBirthTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final Random random = new Random();
    private static final String[] SAMPLE_CITIES = {
        "New York", "Los Angeles", "Chicago", "Houston", "Phoenix",
        "Philadelphia", "San Antonio", "San Diego", "Dallas", "San Jose"
    };

    public UltmtDbtrPrvtIdDtAndPlcOfBirthCityOfBirthTag() {
        super(
            "UltmtDbtrPrvtIdDtAndPlcOfBirthCityOfBirth",
            "City Of Birth",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/PrvtId/DtAndPlcOfBirth/CityOfBirth",
            "City where a person was born.",
            null, // Product Usage not specified in image
            "<CityOfBirth>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.singletonList("This field is a mandatory ISO field if Date and Place of Birth is utilized, but the content of the field will not be validated by the system."),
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
        // Generate a random city from the sample list
        return SAMPLE_CITIES[random.nextInt(SAMPLE_CITIES.length)];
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
        
        // Basic validation - city name should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
