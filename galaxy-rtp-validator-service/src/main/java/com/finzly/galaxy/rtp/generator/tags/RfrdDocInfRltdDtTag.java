package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Related Date (RltdDt) tag within the Referred Document Information.
 * Date associated with the referred document.
 */
public class RfrdDocInfRltdDtTag extends Tag {

    private static final int LENGTH = 10; // YYYY-MM-DD
    private static final Random random = new Random();

    public RfrdDocInfRltdDtTag() {
        super(
            "RfrdDocInfRltdDt",
            "Related Date",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf/RltdDt",
            "Date associated with the referred document.",
            "Interbank Settlement Date of the original Credit Transfer (pacs.008) for which this transaction is returning the funds.", // Product Usage
            "<RltdDt>",
            "[0..1]",
            "YYYY-MM-DD format",
            LENGTH,
            "^[0-9]{4}-[0-9]{2}-[0-9]{2}$", // Regex for YYYY-MM-DD
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("This field is required only when Referred Document Information type is a Return (RTRN)."), // Notes
            "2017-11-12", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random date within the last 5 years for demonstration
        int year = LocalDate.now().getYear() - random.nextInt(5);
        int month = random.nextInt(12) + 1;
        int day = random.nextInt(28) + 1; // Simplify for valid day in any month
        return LocalDate.of(year, month, day).format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.valid(); // Optional field
        }
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        // Additional date validity check could be added here
        return ValidationResult.valid();
    }
}
