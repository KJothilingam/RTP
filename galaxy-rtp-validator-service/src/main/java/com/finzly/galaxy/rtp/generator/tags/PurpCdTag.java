package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Code (Cd) tag within the Purpose.
 * Underlying reason for the payment transaction, as published in an external purpose code list.
 */
public class PurpCdTag extends Tag {

    private static final int LENGTH = 4;
    private static final String[] PERMITTED_CODES = {
        "ACCT", "CASH", "CORT", "DIVI", "GOVT", "HEDG", "INTC", "INVS", "LOAN", "PENS", "SALA", "SECU", "SSBE", "SUPP", "TAXS", "TRAD", "TREA", "VATX", "WHLD"
    };
    private static final Random random = new Random();

    public PurpCdTag() {
        super(
            "PurpCd",
            "Code",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Purp/Cd",
            "Underlying reason for the payment transaction, as published in an external purpose code list.",
            "The Debtor or Ultimate Debtor may use this purpose code to identify the type of transaction. Note: This code is *not* verified by any Financial Institutions (FIs) to match the actual purpose of the payment.", // Product Usage
            "<Cd>",
            "[1..1]",
            "4 character code",
            LENGTH,
            "[A-Z]{4,4}", // Regex for exactly 4 uppercase letters
            Collections.singletonList("Must be one of the Permitted codes listed in Appendix E."), // Rules
            Collections.singletonMap("FF02", "Rejection with Message Status Report (pacs.002) if the Purpose Code is not supported on the Permitted Codes list (reason code 'FF02' with \"Invalid Purpose Code\" in the Additional Information element)."), // Reason Codes
            Collections.emptyList(), // Notes
            "ACCT", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random permitted code for demonstration
        return PERMITTED_CODES[random.nextInt(PERMITTED_CODES.length)];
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
