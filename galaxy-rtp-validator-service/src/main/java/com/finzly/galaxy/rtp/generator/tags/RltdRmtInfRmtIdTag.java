package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Remittance Identification (RmtId) tag within the Related Remittance Information.
 * Unique identification, as assigned by the initiating party, to unambiguously identify the remittance information sent separately from the payment instruction, such as a remittance advice.
 */
public class RltdRmtInfRmtIdTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random random = new Random();

    public RltdRmtInfRmtIdTag() {
        super(
            "RltdRmtInfRmtId",
            "Remittance Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RltdRmtInf/RmtId",
            "Unique identification, as assigned by the initiating party, to unambiguously identify the remittance information sent separately from the payment instruction, such as a remittance advice.",
            "Remittance Identification from remt.001 to identify the separate remittance advice sent by the Creditor that is associated with the Credit Transfer (pacs.008).", // Product Usage
            "<RmtId>",
            "[0..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9]{1," + LENGTH + "}", // Regex for alphanumeric
            Collections.singletonList("This element must be used if a separate Remittance Advice is sent via a remt.001 message, and its value must be identical to the reference in the remt.001 message. RTP will pass this data without validation."), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("The reference ensures reconciliation between remt.001 and pacs.008 messages, and participants should use the reference in remt.001 to associate it with pacs.008."), // Notes
            "20171112INFOABCD", // Example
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
