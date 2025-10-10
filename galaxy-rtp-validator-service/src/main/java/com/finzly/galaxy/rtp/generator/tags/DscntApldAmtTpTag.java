package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Type (Tp) tag within the Discount Applied Amount.
 * Specifies the type of the amount.
 */
public class DscntApldAmtTpTag extends Tag {

    private static final int LENGTH = 4;
    private static final String[] PERMITTED_CODES = {"DSCT", "FULL", "ORIG"};
    private static final Random random = new Random();

    public DscntApldAmtTpTag() {
        super(
            "DscntApldAmtTp",
            "Type",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocAmt/DscntApldAmt/Tp",
            "Specifies the type of the amount.",
            "The Type identifies the purpose of the additional amount.", // Product Usage
            "<Tp>",
            "[1..1]",
            "Exactly 4 uppercase letters",
            LENGTH,
            "^[A-Z]{4,4}$", // Regex for 4 uppercase letters
            Arrays.asList(
                "For DSCT: When an amount of this type is present, a second occurrence with the Type \"FULL\" must also be present.",
                "For FULL: When an amount of this type is present, a second occurrence with the Type \"DSCT\" must also be present."
            ), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "DSCT", // Example
            new HashMap<String, String>() {{
                put("DSCT", "Discounted Amount - includes the difference between the gross amount (included in the Discount Applied Amounts with proprietary code 'FULL') and the amount paid with this Credit Transfer (included in Interbank Settlement Amount). When an amount of this type is present, a second occurrence with the Type \"FULL\" must also be present.");
                put("FULL", "Full amount payable - The sum of the gross amounts of all invoices being paid with this Credit Transfer. When an amount of this type is present, a second occurrence with the Type \"DSCT\" must also be present.");
                put("ORIG", "Originally Requested Amount - when the Credit Transfer is returning funds associated with a previously completed Credit Transfer, and the amount being returned differs from the original amount of the Credit Transfer, the original amount of the returned Credit Transfer must be included here.");
            }}, // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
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
        if (!Arrays.asList(PERMITTED_CODES).contains(value)) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
