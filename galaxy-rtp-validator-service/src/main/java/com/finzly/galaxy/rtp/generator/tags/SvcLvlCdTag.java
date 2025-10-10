package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/**
 * Represents the Service Level Code (SvcLvl/Cd) tag.
 * Expected value is 'SDVA' for RTP.
 */
public class SvcLvlCdTag extends Tag {
    
    private static final String REGEX = "SDVA";
    private static final int LENGTH = 4;
    private static final String EXPECTED_VALUE = "SDVA";

    public SvcLvlCdTag() {
        super(
            "SvcLvlCd",
            "Service Level Code",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf/SvcLvl/Cd",
            "Specifies a pre-agreed service or level of service between the parties, as published in an external service level code list.",
            "The Service level of the transaction. 'SDVA' means Credit Transfer must be executed with same day value to the creditor (for RTP this will be done in seconds).",
            "<Cd>",
            "[1..1]",
            "4 characters",
            LENGTH,
            REGEX,
            Arrays.asList(
                "Expected value of 'SDVA'"
            ),
            new HashMap<String, String>() {{
                put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if Service Level Code is not valid.");
            }},
            Arrays.asList(
                "This is a mandatory ISO field required for the message type, but not used by RTP."
            ),
            EXPECTED_VALUE,
            Collections.singletonMap("SDVA", "SameDayValue - Payment must be executed with same day value to the creditor."),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        return EXPECTED_VALUE;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check value
        return EXPECTED_VALUE.equals(value) ? ValidationResult.valid() : ValidationResult.invalid("Validation failed");
    }
}
