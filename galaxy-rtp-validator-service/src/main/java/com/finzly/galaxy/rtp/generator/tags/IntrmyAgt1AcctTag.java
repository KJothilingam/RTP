package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Intermediary Agent 1 Account (IntrmyAgt1Acct) tag.
 * Container for the identification of the intermediary agent's account.
 */
public class IntrmyAgt1AcctTag extends Tag {

    public IntrmyAgt1AcctTag() {
        super(
            "IntrmyAgt1Acct",
            "Intermediary Agent 1 Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrmyAgt1Acct",
            "Unambiguous identification of the account of the intermediary agent 1 at its servicing agent in the payment chain.",
            "Identification of the Intermediary FI Account between the Creditor FI and the RTP Receiving Participant. If there is more than one Intermediary Agent, Intermediary Agent 1 is the closest FI to the Instructed Agent (the RTP Receiving Participant.).",
            "<IntrmyAgt1Acct>",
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
