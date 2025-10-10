package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/**
 * Represents the Charge Bearer (ChrgBr) tag.
 * Expected value is 'SLEV' for RTP.
 * Specifies which party/parties will bear the charges associated with the processing of the payment transaction.
 */
public class ChrgBrTag extends Tag {
    
    private static final String REGEX = "SLEV";
    private static final int LENGTH = 4;
    private static final String EXPECTED_VALUE = "SLEV";
    private static final Map<String, String> PERMITTED_CODES = Collections.singletonMap("SLEV", "FollowingServiceLevel");

    public ChrgBrTag() {
        super(
            "ChrgBr",
            "Charge Bearer",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/ChrgBr",
            "Specifies which party/parties will bear the charges associated with the processing of the payment transaction.",
            "There will be no charging for RTP payments. Hence, 'SLEV' will be used in this field, which indicates that a service level agreement determines how charges are to be applied. RTP Rules will serve as the agreement and will specify no charging.",
            "<ChrgBr>",
            "[1..1]",
            "4 characters",
            LENGTH,
            REGEX,
            Arrays.asList(
                "Expected value of 'SLEV'.",
                "Others codes are not supported as charges are applied external to RTP."
            ),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if the Charge Bearer Code is not valid."),
            Collections.singletonList("This is a mandatory ISO field that will be populated."),
            EXPECTED_VALUE,
            PERMITTED_CODES,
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
        if (value == null || value.trim().isEmpty()) {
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
