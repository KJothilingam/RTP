package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Proprietary (Prtry) tag within the Referred Document Information Type.
 * Proprietary identification of the type of the remittance document.
 */
public class RfrdDocInfTpPrtryTag extends Tag {

    private static final int LENGTH = 35;
    private static final String[] PERMITTED_CODES = {"CSCM", "RTRN"};
    private static final Random random = new Random();

    public RfrdDocInfTpPrtryTag() {
        super(
            "RfrdDocInfTpPrtry",
            "Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf/Tp/Prtry",
            "Proprietary identification of the type of the remittance document.",
            "Used to carry the additional information related to the payment. If this is populated with \"CSCM\", a biller account number is intended to be included. If this is populated with \"RTRN\", it indicates a return of funds.", // Product Usage
            "<Prtry>",
            "[1..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "^[a-zA-Z0-9]{1," + LENGTH + "}$", // Regex for alphanumeric
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "CSCM", // Example
            new HashMap<String, String>() {{
                put("CSCM", "Account Number");
                put("RTRN", "Return of Funds");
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
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
