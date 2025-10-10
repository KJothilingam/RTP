package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within the Invoicer Organisation Other.
 * Identification assigned by an institution.
 */
public class InvcrIdOrgIdOthrIdTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random random = new Random();

    public InvcrIdOrgIdOthrIdTag() {
        super(
            "InvcrIdOrgIdOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/Invcr/Id/OrgId/Othr/Id",
            "Identification assigned by an institution.",
            "This field is used to carry additional payment information such as Biller Identification/Merchant Identification in certain Bill Pay use cases.", // Product Usage
            "<Id>",
            "[1..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "^[a-zA-Z0-9]{1," + LENGTH + "}$", // Regex for alphanumeric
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
