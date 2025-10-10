package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Electronic Address (ElctrncAdr) tag within the Related Remittance Information Remittance Location Details.
 * Electronic address to which an agent is to send the remittance information.
 */
public class RltdRmtInfRmtLctnDtlsElctrncAdrTag extends Tag {

    private static final int LENGTH = 2048;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@.-_";
    private static final Random random = new Random();

    public RltdRmtInfRmtLctnDtlsElctrncAdrTag() {
        super(
            "RltdRmtInfRmtLctnDtlsElctrncAdr",
            "Electronic Address",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RltdRmtInf/RmtLctnDtls/ElctrncAdr",
            "Electronic address to which an agent is to send the remittance information.",
            "For TCH Document Exchange usage, the code 'DX' will be used, followed by parameters for processing. The associated Remittance Method should specify 'URID'. The formatting of 'DX' parameters will be defined in the TCH Document Exchange Technical Specifications.", // Product Usage
            "<ElctrncAdr>",
            "[0..1]",
            "Max 2048 characters",
            LENGTH,
            "[a-zA-Z0-9@.-_]{1," + LENGTH + "}", // Regex for alphanumeric and common email/URI characters
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "first.name@address.com", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random electronic address for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 2048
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
