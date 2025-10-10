package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Number Of Transactions (NbOfTxs) tag.
 * Expected value is always '1' for RTP.
 * Only one Credit Transfer per pacs.008 message is permitted within RTP.
 */
public class NbOfTxsTag extends Tag {
    
    private static final String REGEX = "[1]{1,1}";
    private static final int LENGTH = 1;
    private static final String FIXED_VALUE = "1";

    public NbOfTxsTag() {
        super(
            "NbOfTxs",
            "Number Of Transactions",
            "FITOFICstmrCdtTrf/GrpHdr/NbOfTxs",
            "Number of individual transactions contained in the message.",
            "Only one Credit Transfer per pacs.008 message is permitted within RTP.",
            "<NbOfTxs>",
            "[1..1]",
            "1",
            LENGTH,
            REGEX,
            Arrays.asList(
                "Expected value is '1'."
            ),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002)."),
            Arrays.asList(
                "Only one Credit Transfer per pacs.008 message is permitted within RTP."
            ),
            FIXED_VALUE,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        return FIXED_VALUE;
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
        return FIXED_VALUE.equals(value) ? ValidationResult.valid() : ValidationResult.invalid("Validation failed");
    }
}
