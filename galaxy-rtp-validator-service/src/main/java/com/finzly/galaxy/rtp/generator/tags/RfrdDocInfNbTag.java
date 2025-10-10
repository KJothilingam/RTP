package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Number (Nb) tag within the Referred Document Information.
 * Unique and unambiguous identification of the referred document.
 */
public class RfrdDocInfNbTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random random = new Random();

    public RfrdDocInfNbTag() {
        super(
            "RfrdDocInfNb",
            "Number",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf/Nb",
            "Unique and unambiguous identification of the referred document.",
            "If 'Proprietary' is RTRN, 'Number' is the Instruction Identification of the original Credit Transfer (pacs.008) for which funds are being returned. If 'Proprietary' is CSCM, 'Number' is a biller account number. If 'Code' is CINV, 'Number' is an invoice number. If responding to a pain.013 with an invoice number, the same invoice number should be used in pacs.008. If neither 'Code' nor 'Proprietary' is provided, 'Number' is assumed to be populated with Instruction ID.", // Product Usage
            "<Nb>",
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
