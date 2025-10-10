package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Instructed Agent (InstdAgt) tag.
 * Container for identification details of the instructed agent (Creditor FI).
 */
public class InstdAgtTag extends Tag {

    public InstdAgtTag() {
        super(
            "InstdAgt",
            "Instructed Agent",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstdAgt",
            "Agent that is instructed by the previous party in the chain to carry out the (set of) instruction(s).",
            "This is the Instructed Agent (Creditor FI) that receives the Credit Transfer from RTP. Notwithstanding the ISO term 'agent' this entity will always be a Member FI and party to a RTP payment.",
            "<InstdAgt>",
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
