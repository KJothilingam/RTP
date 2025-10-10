package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Instructing Agent (InstgAgt) tag.
 * Container for identification details of the instructing agent (Debtor FI).
 */
public class InstgAgtTag extends Tag {

    public InstgAgtTag() {
        super(
            "InstgAgt",
            "Instructing Agent",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstgAgt",
            "Agent that instructs the next party in the chain to carry out the (set of) instruction(s).",
            "This is the Instructing Agent (Debtor FI) that initiates the Credit Transfer into RTP. Notwithstanding the ISO term 'agent' this entity will always be a Member FI and party to a RTP payment.",
            "<InstgAgt>",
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
