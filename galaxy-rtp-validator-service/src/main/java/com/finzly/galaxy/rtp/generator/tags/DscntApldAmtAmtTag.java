package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Amount (Amt) tag within the Discount Applied Amount.
 * Amount of money, which has been typed.
 */
public class DscntApldAmtAmtTag extends Tag {

    private static final int MAX_DIGITS = 18;
    private static final int FRAC_DIGITS = 2;
    private static final Random random = new Random();

    public DscntApldAmtAmtTag() {
        super(
            "DscntApldAmtAmt",
            "Amount",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocAmt/DscntApldAmt/Amt",
            "Amount of money, which has been typed.",
            null, // Product Usage not specified
            "<Amt>",
            "[1..1]",
            "Numeric with up to 2 fractional digits",
            MAX_DIGITS,
            "^[0-9]+(\\.[0-9]{1,2})?$", // Regex for numeric with optional decimal
            Collections.singletonList("The number of fractional digits (or minor unit of currency) must comply with ISO 4217."), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("The decimal separator is a dot."), // Notes
            "6284534", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random amount with up to 2 decimal places
        BigDecimal amount = new BigDecimal(random.nextDouble() * 1000000)
                .setScale(FRAC_DIGITS, RoundingMode.HALF_UP);
        return amount.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        try {
            BigDecimal amount = new BigDecimal(value);
            // Check if the amount has more than 2 decimal places
            if (amount.scale() > FRAC_DIGITS) {
                return ValidationResult.invalid("Validation failed");
            }
            // Check if the total number of digits (including decimal places) exceeds MAX_DIGITS
            String[] parts = value.split("\\.");
            int integerDigits = parts[0].length();
            int decimalDigits = parts.length > 1 ? parts[1].length() : 0;
            if (integerDigits + decimalDigits > MAX_DIGITS) {
                return ValidationResult.invalid("Validation failed");
            }
            return ValidationResult.valid();
        } catch (NumberFormatException e) {
            return ValidationResult.invalid("Validation failed");
        }
    }
}
