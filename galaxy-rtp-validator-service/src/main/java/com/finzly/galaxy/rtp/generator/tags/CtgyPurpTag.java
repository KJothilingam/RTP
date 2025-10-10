package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Category Purpose (CtgyPurp) tag.
 * Container for category purpose information.
 */
public class CtgyPurpTag extends Tag {

    public CtgyPurpTag() {
        super(
            "CtgyPurp",
            "Category Purpose",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf/CtgyPurp",
            "Specifies the high level purpose of the instruction based on a set of pre-defined categories.",
            "Identifies the Debtor/Sender as either a business or consumer customer of the Debtor FI.",
            "<CtgyPurp>",
            "[1..1]",
            null,
            null,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.singletonList("Only element Proprietary is allowed."),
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
