package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Previous Instructing Agent 2 (PrvsInstgAgt2) tag.
 * Container for identification details of the second previous instructing agent.
 */
public class PrvsInstgAgt2Tag extends Tag {

    public PrvsInstgAgt2Tag() {
        super(
            "PrvsInstgAgt2",
            "Previous Instructing Agent 2",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt2",
            "Agent immediately prior to the instructing agent.",
            "Intermediary FI between the Debtor FI and the RTP Sending Participant. The number of the Intermediary FI (1, 2, or 3) is counted from its distance from Debtor FI. If more than one previous instructing agent is present, then Previous Instructing Agent1 identifies the agent between the Debtor Agent and the Previous Instructing Agent2.",
            "<PrvsInstgAgt2>",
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
