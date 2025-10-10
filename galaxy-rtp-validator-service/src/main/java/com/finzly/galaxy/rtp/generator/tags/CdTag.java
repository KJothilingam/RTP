package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Code (Cd) tag within Clearing System Identification.
 * Only 'TCH' is allowed as clearing code.
 */
public class CdTag extends Tag {
    
    private static final String REGEX = "TCH";
    private static final int LENGTH = 3;
    private static final String EXPECTED_VALUE = "TCH";

    public CdTag() {
        super(
            "Cd",
            "Code",
            "FITOFICstmrCdtTrf/GrpHdr/SttlmInf/ClrSys/Cd",
            "Infrastructure through which the payment instruction is processed, as published in an external clearing system identification code list.",
            "The clearing channel through which the Credit Transfer instruction is processed.",
            "<Cd>",
            "[1..1]",
            "3 characters",
            LENGTH,
            REGEX,
            Arrays.asList(
                "The identifier of the Clearing House is used for Credit Transfer."
            ),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if the Clearing System Code is not valid."),
            Arrays.asList(
                "Only 'TCH' as clearing code is allowed."
            ),
            EXPECTED_VALUE,
            Collections.singletonMap("TCH", "US - The Clearing House Real Time Payment System (RTP)"),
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
