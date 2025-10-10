package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Previous Instructing Agent 1 Account (PrvsInstgAgt1Acct) tag.
 * Container for the identification of the previous instructing agent's account.
 */
public class PrvsInstgAgt1AcctTag extends Tag {

    public PrvsInstgAgt1AcctTag() {
        super(
            "PrvsInstgAgt1Acct",
            "Previous Instructing Agent 1 Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1Acct",
            "Unambiguous identification of the account of the previous instructing agent at its servicing agent in the payment chain.",
            "Identification of the account of Intermediary FI between the Debtor FI and the RTP Sending Participant. The number of the Intermediary FI (1, 2, or 3) is counted from its distance from Debtor FI.",
            "<PrvsInstgAgt1Acct>",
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
