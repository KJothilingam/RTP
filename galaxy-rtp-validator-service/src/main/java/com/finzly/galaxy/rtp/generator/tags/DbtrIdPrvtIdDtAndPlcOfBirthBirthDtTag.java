package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Birth Date (BirthDt) tag within the Debtor Private Identification Date And Place Of Birth.
 * Date on which a person is born.
 */
public class DbtrIdPrvtIdDtAndPlcOfBirthBirthDtTag extends Tag {

    private static final int LENGTH = 10;
    private static final Random random = new Random();

    public DbtrIdPrvtIdDtAndPlcOfBirthBirthDtTag() {
        super(
            "DbtrIdPrvtIdDtAndPlcOfBirthBirthDt",
            "Birth Date",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr/Id/PrvtId/DtAndPlcOfBirth/BirthDt",
            "Date on which a person is born.",
            null, // Product Usage not specified in image
            "<BirthDt>",
            "[1..1]",
            "YYYY-MM-DD format",
            LENGTH,
            "\\d{4}-\\d{2}-\\d{2}", // Regex for YYYY-MM-DD format
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "1990-01-01", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random birth date for demonstration
        int year = 1950 + random.nextInt(50); // Years between 1950 and 1999
        int month = 1 + random.nextInt(12); // Months 1-12
        int day = 1 + random.nextInt(28); // Days 1-28 (to avoid month-end issues)
        
        return String.format("%04d-%02d-%02d", year, month, day);
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
