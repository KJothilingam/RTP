package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within the Debtor Account Other identification.
 * Identification assigned by an institution.
 */
public class DbtrAcctIdOthrIdTag extends Tag {

    private static final int LENGTH = 34;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 -";
    private static final Random random = new Random();

    public DbtrAcctIdOthrIdTag() {
        super(
            "DbtrAcctIdOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAcct/Id/Othr/Id",
            "Identification assigned by an institution.",
            "This field can contain a tokenised account number or an account number in the clear. The identification is limited to 34 characters, which can be alphanumeric (A-Z, a-z, 0-9), and may include spaces and hyphens/minuses (-).", // Product Usage
            "<Id>",
            "[1..1]",
            "Max 34 alphanumeric characters with spaces and hyphens",
            LENGTH,
            "[a-zA-Z0-9 -]{1," + LENGTH + "}", // Regex for alphanumeric, spaces, and hyphens
            Arrays.asList(
                "Identification cannot start or end with a space or minus.",
                "Consecutive spaces or minuses are not allowed."
            ), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "11000179512199000", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 34
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Identification cannot be empty.", "RTP-001");
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Identification length exceeds " + LENGTH + " characters.", "RTP-002");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Identification contains invalid characters.", "RTP-003");
        }
        if (value.startsWith(" ") || value.startsWith("-") || value.endsWith(" ") || value.endsWith("-")) {
            return ValidationResult.invalid("Identification cannot start or end with a space or minus.", "RTP-004");
        }
        if (value.contains("  ") || value.contains("--")) {
            return ValidationResult.invalid("Consecutive spaces or minuses are not allowed.", "RTP-005");
        }
        return ValidationResult.valid();
    }
}
