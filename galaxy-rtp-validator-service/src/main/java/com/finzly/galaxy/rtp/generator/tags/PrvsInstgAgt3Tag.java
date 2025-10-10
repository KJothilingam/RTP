package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Previous Instructing Agent 3 (PrvsInstgAgt3) tag.
 * Container for identification details of the third previous instructing agent.
 */
public class PrvsInstgAgt3Tag extends Tag {

    public PrvsInstgAgt3Tag() {
        super(
            "PrvsInstgAgt3",
            "Previous Instructing Agent 3",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt3",
            "Agent immediately prior to the instructing agent.",
            "Intermediary FI between the Debtor FI and the RTP Sending Participant. The number of the Intermediary FI (1, 2, or 3) is counted from its distance from Debtor FI. If Previous Instructing Agent3 is present, then Previous Instructing Agent3 identifies the agent between the Previous Instructing Agent2 and the Instructing Agent.",
            "<PrvsInstgAgt3>",
            "[0..1]",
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
