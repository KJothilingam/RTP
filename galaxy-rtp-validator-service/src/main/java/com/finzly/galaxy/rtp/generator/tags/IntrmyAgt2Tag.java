package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Intermediary Agent 2 (IntrmyAgt2) tag.
 * Container for identification details of the second intermediary agent.
 */
public class IntrmyAgt2Tag extends Tag {

    public IntrmyAgt2Tag() {
        super(
            "IntrmyAgt2",
            "Intermediary Agent 2",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrmyAgt2",
            "Agent between the debtor's agent and the creditor's agent.",
            "Intermediary FI between the Creditor FI and the RTP Receiving Participant. Intermediary Agent 2 and 3 (if present) are between Intermediary 1 and the Creditor Agent.",
            "<IntrmyAgt2>",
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
