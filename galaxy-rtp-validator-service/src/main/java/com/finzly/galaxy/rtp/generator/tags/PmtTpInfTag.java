package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Payment Type Information (PmtTpInf) tag.
 * Container for elements used to further specify the type of transaction.
 */
public class PmtTpInfTag extends Tag {

    public PmtTpInfTag() {
        super(
            "PmtTpInf",
            "Payment Type Information",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf",
            "Set of elements used to further specify the type of transaction.",
            "Contains service level, local instrument, and category purpose information for the payment transaction.",
            "<PmtTpInf>",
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
