package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Birth Date (BirthDt) tag within the Ultimate Creditor Private Identification Date And Place Of Birth.
 * Date on which a person is born.
 */
public class UltmtCdtrIdPrvtIdDtAndPlcOfBirthBirthDtTag extends Tag {

    private static final int LENGTH = 10;
    private static final Random random = new Random();
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public UltmtCdtrIdPrvtIdDtAndPlcOfBirthBirthDtTag() {
        super(
            "UltmtCdtrIdPrvtIdDtAndPlcOfBirthBirthDt",
            "Birth Date",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/PrvtId/DtAndPlcOfBirth/BirthDt",
            "Date on which a person is born.",
            null, // Product Usage not specified
            "<BirthDt>",
            "[1..1]",
            "YYYY-MM-DD",
            LENGTH,
            "^\\d{4}-\\d{2}-\\d{2}$", // Regex for YYYY-MM-DD format
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "1980-01-15", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random birth date (e.g., between 1950 and 2000)
        int year = 1950 + random.nextInt(51); // 1950-2000
        int month = 1 + random.nextInt(12);
        int day = 1 + random.nextInt(28); // Simplify to avoid month-day complexities
        return LocalDate.of(year, month, day).format(DATE_FORMATTER);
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
        try {
            LocalDate.parse(value, DATE_FORMATTER);
        } catch (java.time.format.DateTimeParseException e) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
