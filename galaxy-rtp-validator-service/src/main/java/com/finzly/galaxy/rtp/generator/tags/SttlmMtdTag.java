package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Settlement Method (SttlmMtd) tag.
 * Expected value is 'CLRG' for RTP.
 */
public class SttlmMtdTag extends Tag {
    
    private static final String REGEX = "CLRG";
    private static final int LENGTH = 4;
    private static final String EXPECTED_VALUE = "CLRG";

    public SttlmMtdTag() {
        super(
            "SttlmMtd",
            "Settlement Method",
            "FITOFICstmrCdtTrf/GrpHdr/SttlmInf/SttlmMtd",
            "Method used to settle the (batch of) payment instructions.",
            "Method used to settle the single Credit Transfer processed through RTP.",
            "<SttlmMtd>",
            "[1..1]",
            "4 characters",
            LENGTH,
            REGEX,
            Arrays.asList(
                "Expected value of 'CLRG'"
            ),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if the Settlement Method is not valid."),
            Arrays.asList(
                "Only 'CLRG' is allowed per scheme definition."
            ),
            EXPECTED_VALUE,
            Collections.singletonMap("CLRG", "ClearingSystem"),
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
