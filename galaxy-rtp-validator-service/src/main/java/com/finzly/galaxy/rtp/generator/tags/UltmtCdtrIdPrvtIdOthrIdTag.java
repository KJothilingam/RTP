package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within the Ultimate Creditor Private Identification Other.
 * Unique and unambiguous identification of a person.
 */
public class UltmtCdtrIdPrvtIdOthrIdTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public UltmtCdtrIdPrvtIdOthrIdTag() {
        super(
            "UltmtCdtrIdPrvtIdOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/PrvtId/Othr/Id",
            "Unique and unambiguous identification of a person.",
            "Specific Identifier for the Ultimate Creditor within the Creditor's system of record (e.g. username, account name/ID, email address, etc.).", // Product Usage
            "<Id>",
            "[1..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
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
