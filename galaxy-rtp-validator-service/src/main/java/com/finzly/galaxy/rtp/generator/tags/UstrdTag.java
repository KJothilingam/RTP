package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Unstructured (Ustrd) tag within Remittance Information.
 * Information supplied to enable the matching/reconciliation of an entry with the items that the payment is intended to settle, such as commercial invoices in an accounts' receivable system, in an unstructured form.
 */
public class UstrdTag extends Tag {

    private static final int LENGTH = 140;
    private static final String ALPHANUMERIC_WITH_PIPE_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 |";
    private static final Random random = new Random();

    public UstrdTag() {
        super(
            "Ustrd",
            "Unstructured",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Ustrd",
            "Information supplied to enable the matching/reconciliation of an entry with the items that the payment is intended to settle, such as commercial invoices in an accounts' receivable system, in an unstructured form.",
            "Used to provide additional remittance related information. When the payment is used for instant bank account validation use case, a unique code may be included in this field as part of the validation process. The code must be populated first in the field and be separated from the other data with \"|\". Temporary use of Debtor name field: Through June 30, 2026, the unique code can may instead be included in the Debtor Name field. However, beginning July 1, 2026, Sending Participants may no longer include a unique code in the Debtor name field and must instead include it in this field. See Debtor Name (Index: 2.855) for details.", // Product Usage
            "<Ustrd>",
            "[0..1]",
            "Max 140 characters (alphanumeric with spaces and pipe)", // Inferred format
            LENGTH,
            "^[a-zA-Z0-9\\s|]{1," + LENGTH + "}$", // Regex for alphanumeric, spaces, and pipe
            Arrays.asList(
                "For instant bank account validation, a unique code may be included, populated first and separated by '|'."
            ), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "Unstructured Information", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string with optional pipe for demonstration
        StringBuilder sb = new StringBuilder();
        if (random.nextBoolean()) { // 50% chance to include a code for validation use case
            sb.append("CODE").append(" | ");
        }
        int remainingLength = LENGTH - sb.length();
        for (int i = 0; i < remainingLength; i++) {
            sb.append(ALPHANUMERIC_WITH_PIPE_CHARS.charAt(random.nextInt(ALPHANUMERIC_WITH_PIPE_CHARS.length())));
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
