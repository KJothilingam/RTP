package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Building Number (BldgNb) tag within the Ultimate Creditor Postal Address.
 * Number that identifies the position of a building on a street.
 */
public class UltmtCdtrPstlAdrBldgNbTag extends Tag {

    private static final int LENGTH = 16;
    private static final String ALPHANUMERIC_CHARS = "0123456789"; // Assuming numeric for building number, but ISO allows alphanumeric
    private static final Random random = new Random();

    public UltmtCdtrPstlAdrBldgNbTag() {
        super(
            "UltmtCdtrPstlAdrBldgNb",
            "Building Number",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/PstlAdr/BldgNb",
            "Number that identifies the position of a building on a street.",
            null, // Product Usage not specified
            "<BldgNb>",
            "[0..1]",
            "Max 16 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9]{1," + LENGTH + "}", // Regex for alphanumeric
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("This is an optional field, even when Postal Address is present. Building number, when it is used, should be displayed to the end user directly ahead of Street Name. This field is not to be used as a second address line."), // Notes
            "45", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random numeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 16
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.valid(); // Optional field
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
