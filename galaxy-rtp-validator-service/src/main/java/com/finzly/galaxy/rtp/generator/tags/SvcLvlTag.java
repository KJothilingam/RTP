package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Service Level (SvcLvl) tag.
 * Container for service level code information.
 */
public class SvcLvlTag extends Tag {

    public SvcLvlTag() {
        super(
            "SvcLvl",
            "Service Level",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf/SvcLvl",
            "Agreement under which or rules under which the transaction should be processed.",
            "The Service level of the transaction. 'SDVA' means Credit Transfer must be executed with same day value to the creditor (for RTP this will be done in seconds).",
            "<SvcLvl>",
            "[1..1]",
            null,
            null,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // This is a container tag, so it doesn't have a direct value
        return null;
    }

    @Override
    public ValidationResult validate(String value) {
        // Container tags are validated by their structure and child elements
        return ValidationResult.valid();
    }
}
