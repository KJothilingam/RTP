package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Previous Instructing Agent 3 Account (PrvsInstgAgt3Acct) tag.
 * Container for the identification of the previous instructing agent's account.
 */
public class PrvsInstgAgt3AcctTag extends Tag {

    public PrvsInstgAgt3AcctTag() {
        super(
            "PrvsInstgAgt3Acct",
            "Previous Instructing Agent 3 Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt3Acct",
            "Unambiguous identification of the account of the previous instructing agent at its servicing agent in the payment chain.",
            "Identification of account of the Intermediary FI between the Debtor FI and the RTP Sending Participant. The number of the Intermediary FI (1, 2, or 3) is counted from its distance from Debtor FI.",
            "<PrvsInstgAgt3Acct>",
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
