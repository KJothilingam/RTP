package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Proprietary (Prtry) tag within the Purpose.
 * Purpose, in a proprietary form.
 */
public class PurpPrtryTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public PurpPrtryTag() {
        super(
            "PurpPrtry",
            "Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Purp/Prtry",
            "Purpose, in a proprietary form.",
            null, // Product Usage not specified
            "<Prtry>",
            "[1..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.singletonList("Must be one of the Permitted Proprietary values listed in Appendix E."), // Rules
            Collections.singletonMap("FF02", "Rejection with Message Status Report (pacs.002) if the Purpose Code is not supported on the Permitted Codes list (reason code 'FF02' with \"Invalid Purpose Code\" in the Additional Information element)."), // Reason Codes
            Collections.emptyList(), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 35
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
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
