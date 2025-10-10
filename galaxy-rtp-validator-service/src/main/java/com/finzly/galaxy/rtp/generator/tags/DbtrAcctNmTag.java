package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Name (Nm) tag within the Debtor Account.
 * Name of the account, as assigned by the account servicing institution, in agreement with the account owner, to provide an additional means of identification of the account.
 */
public class DbtrAcctNmTag extends Tag {

    private static final int LENGTH = 70;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public DbtrAcctNmTag() {
        super(
            "DbtrAcctNm",
            "Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAcct/Nm",
            "Name of the account, as assigned by the account servicing institution, in agreement with the account owner, to provide an additional means of identification of the account.",
            "The account name is distinct from the account owner name. It is used in certain user communities to identify the account, in addition to the account owner's identity and the account.", // Product Usage
            "<Nm>",
            "[0..1]",
            "Max 70 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "Debtor Account Name", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 70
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
