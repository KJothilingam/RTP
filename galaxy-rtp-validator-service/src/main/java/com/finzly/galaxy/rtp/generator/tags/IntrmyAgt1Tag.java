package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Intermediary Agent 1 (IntrmyAgt1) tag.
 * Container for identification details of the first intermediary agent.
 */
public class IntrmyAgt1Tag extends Tag {

    public IntrmyAgt1Tag() {
        super(
            "IntrmyAgt1",
            "Intermediary Agent 1",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrmyAgt1",
            "Agent between the debtor's agent and the creditor's agent.",
            "Intermediary FI between the Creditor FI and the RTP Receiving Participant. If there is more than one Intermediary Agent, Intermediary Agent 1 is the closest FI to the Instructed Agent (the RTP Receiving Participant.).",
            "<IntrmyAgt1>",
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
