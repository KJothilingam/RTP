package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Name (Nm) tag within the Debtor.
 * Name by which a party is known and which is usually used to identify that party.
 */
public class DbtrNmTag extends Tag {

    private static final int LENGTH = 140;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public DbtrNmTag() {
        super(
            "DbtrNm",
            "Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr/Nm",
            "Name by which a party is known and which is usually used to identify that party.",
            "The party (Sender) that instructs its Financial Institution to pay the Creditor / Receiver.",
            "<Nm>",
            "[1..1]",
            "Max 140 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Arrays.asList(
                "Official Name Debtor FI has registered for the account.",
                "Temporary use of Debtor name field: Until June 30, 2026, Sending Participants may include a unique code in the Debtor name field. The code must be populated first in the field, before the Sender's name, and separated from the name with a pipe character (|). The code can be no more than 8 characters. It should not be used if it causes the Sender's name to be shortened.",
                "Beginning July 1, 2026: Sending Participants will no longer be permitted to include a code in the Debtor name field. Instead, the code must be placed in the \"Unstructured Data field\" (Index: 2.1346)."
            ), // Notes
            "Debtor Name", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // For demonstration, generate a simple name.
        // Real implementation might consider the temporary code rule.
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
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
        // Additional validation for the temporary code rule would be complex and depend on context
        // (e.g., current date, presence of pipe, code length). This is left for a higher-level validator.
        return ValidationResult.valid();
    }
}
