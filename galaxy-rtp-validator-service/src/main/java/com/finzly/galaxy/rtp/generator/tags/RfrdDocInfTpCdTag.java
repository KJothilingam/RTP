package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Code (Cd) tag within the Referred Document Information Type.
 * Document type in a coded form.
 */
public class RfrdDocInfTpCdTag extends Tag {

    private static final int LENGTH = 4;
    private static final String[] PERMITTED_CODES = {"CINV"};
    private static final Random random = new Random();

    public RfrdDocInfTpCdTag() {
        super(
            "RfrdDocInfTpCd",
            "Code",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf/Tp/Cd",
            "Document type in a coded form.",
            "Used to carry the additional information related to the payment. If this is populated with \"CINV\", an invoice number is expected to be included.", // Product Usage
            "<Cd>",
            "[1..1]",
            "Exactly 4 uppercase letters",
            LENGTH,
            "^[A-Z]{4,4}$", // Regex for 4 uppercase letters
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "CINV", // Example
            new HashMap<String, String>() {{
                put("CINV", "CommercialInvoice");
            }}, // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        return PERMITTED_CODES[random.nextInt(PERMITTED_CODES.length)];
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!Arrays.asList(PERMITTED_CODES).contains(value)) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
