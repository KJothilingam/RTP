package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Currency (Ccy) tag within the Discount Applied Amount.
 * A code allocated to a currency by a Maintenance Agency under an international identification scheme.
 */
public class DscntApldAmtCcyTag extends Tag {

    private static final int LENGTH = 3;
    private static final String[] PERMITTED_CODES = {"USD", "EUR", "GBP", "JPY", "CAD", "AUD", "CHF", "CNY"};
    private static final Random random = new Random();

    public DscntApldAmtCcyTag() {
        super(
            "DscntApldAmtCcy",
            "Currency",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocAmt/DscntApldAmt/Ccy",
            "A code allocated to a currency by a Maintenance Agency under an international identification scheme, as described in the latest edition of the international standard ISO 4217 \"Codes for the representation of currencies and funds\".",
            null, // Product Usage not specified
            "<Ccy>",
            "[required]",
            "Exactly 3 uppercase letters (ISO 4217 Alpha-3 code)",
            LENGTH,
            "^[A-Z]{3,3}$", // Regex for 3 uppercase letters
            Collections.singletonList("The Currency Code must be registered, or have already been registered. Valid active or historic currency codes are registered with the ISO 4217 Maintenance Agency, consist of three (3) contiguous letters, and may be or not be withdrawn on the day the message containing the Currency is exchanged."), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "USD", // Example
            new HashMap<String, String>() {{
                put("USD", "US Dollar");
                put("EUR", "Euro");
                put("GBP", "Pound Sterling");
                put("JPY", "Japanese Yen");
                put("CAD", "Canadian Dollar");
                put("AUD", "Australian Dollar");
                put("CHF", "Swiss Franc");
                put("CNY", "Chinese Yuan Renminbi");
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
        return ValidationResult.valid();
    }
}
