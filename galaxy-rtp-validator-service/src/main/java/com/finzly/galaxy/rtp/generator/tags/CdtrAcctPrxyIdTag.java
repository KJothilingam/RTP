package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within the Creditor Account Proxy.
 * Identification used to indicate the account identification under another specified name.
 */
public class CdtrAcctPrxyIdTag extends Tag {

    private static final int LENGTH = 256;
    private static final String ALPHANUMERIC_SPECIAL_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._@";
    private static final Random random = new Random();

    public CdtrAcctPrxyIdTag() {
        super(
            "CdtrAcctPrxyId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAcct/Prxy/Id",
            "Identification used to indicate the account identification under another specified name.",
            "Information about the alias which might be a mobile number, an email address etc.", // Product Usage
            "<Id>",
            "[1..1]",
            "Alphanumeric with special characters",
            LENGTH,
            ".{1," + LENGTH + "}", // Regex to allow any character up to the specified length
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("When an alias is used to retrieve the creditor's account credentials prior to sending an RTP Credit Transfer, the alias used to look up the account credentials must be included in this field."), // Notes
            "2125551212 or jane.doe@domain.ext", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alias for demonstration, mimicking the example
        StringBuilder sb = new StringBuilder();
        if (random.nextBoolean()) {
            // Generate a numeric alias
            for (int i = 0; i < 10; i++) { // Example length for numeric alias
                sb.append(random.nextInt(10));
            }
        } else {
            // Generate an email-like alias
            int nameLength = random.nextInt(10) + 5; // 5-14 characters for name
            for (int i = 0; i < nameLength; i++) {
                sb.append(ALPHANUMERIC_SPECIAL_CHARS.charAt(random.nextInt(26))); // Only letters for name part
            }
            sb.append("@example.com");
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
