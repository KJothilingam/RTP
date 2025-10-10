package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Previous Instructing Agent 1 (PrvsInstgAgt1) tag.
 * Container for identification details of the previous instructing agent.
 */
public class PrvsInstgAgt1Tag extends Tag {

    public PrvsInstgAgt1Tag() {
        super(
            "PrvsInstgAgt1",
            "Previous Instructing Agent 1",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1",
            "Agent between the debtor's agent and the instructing agent.",
            "Intermediary FI between the Debtor FI and the RTP Sending Participant. The number of the Intermediary FI (1,2 or 3) is counted from its distance from Debtor FI.",
            "<PrvsInstgAgt1>",
            "[0..1]",
            null,
            null,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.singletonList("If more than one previous instructing agent is present, then Previous Instructing Agent1 identifies the agent between the Debtor Agent and the Previous Instructing Agent2."),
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
