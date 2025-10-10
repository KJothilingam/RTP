package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Intermediary Agent 3 Account (IntrmyAgt3Acct) tag.
 * Container for the identification of the intermediary agent's account.
 */
public class IntrmyAgt3AcctTag extends Tag {

    public IntrmyAgt3AcctTag() {
        super(
            "IntrmyAgt3Acct",
            "Intermediary Agent 3 Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrmyAgt3Acct",
            "Unambiguous identification of the account of the intermediary agent 3 at its servicing agent in the payment chain.",
            "Identification of the account of Intermediary FI between the Creditor FI and the RTP Receiving Participant. Intermediary Agent 2 and 3 (if present) are between Intermediary 1 and the Creditor Agent.",
            "<IntrmyAgt3Acct>",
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
