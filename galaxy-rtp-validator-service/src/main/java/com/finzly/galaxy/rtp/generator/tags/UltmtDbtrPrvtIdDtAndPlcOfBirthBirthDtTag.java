package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Represents the Birth Date (BirthDt) tag within UltmtDbtrPrvtIdDtAndPlcOfBirth.
 * Date on which a person is born.
 * Length: 10 characters
 */
public class UltmtDbtrPrvtIdDtAndPlcOfBirthBirthDtTag extends Tag {
    
    private static final int LENGTH = 10;
    private static final String REGEX = "\\d{4}-\\d{2}-\\d{2}";
    private static final Random random = new Random();

    public UltmtDbtrPrvtIdDtAndPlcOfBirthBirthDtTag() {
        super(
            "UltmtDbtrPrvtIdDtAndPlcOfBirthBirthDt",
            "Birth Date",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/PrvtId/DtAndPlcOfBirth/BirthDt",
            "Date on which a person is born.",
            null, // Product Usage not specified in image
            "<BirthDt>",
            "[1..1]",
            "YYYY-MM-DD",
            LENGTH,
            REGEX,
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
        // Generate a random birth date between 1950 and 2000
        int year = 1950 + random.nextInt(51); // 1950 to 2000
        int month = 1 + random.nextInt(12); // 1 to 12
        int day = 1 + random.nextInt(28); // 1 to 28 (safe for all months)
        
        return String.format("%04d-%02d-%02d", year, month, day);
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
        
        // Additional validation for date format
        try {
            String[] parts = value.split("-");
            if (parts.length != 3) {
                return ValidationResult.invalid("Validation failed");
            }
            
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);
            
            // Basic date validation
            if (year < 1900 || year > 2100) {
                return ValidationResult.invalid("Validation failed");
            }
            if (month < 1 || month > 12) {
                return ValidationResult.invalid("Validation failed");
            }
            if (day < 1 || day > 31) {
                return ValidationResult.invalid("Validation failed");
            }
            
            return ValidationResult.valid();
        } catch (NumberFormatException e) {
            return ValidationResult.invalid("Validation failed");
        }
    }
}
