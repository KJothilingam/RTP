package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Credit Transfer Transaction Information (CdtTrfTxInf) tag.
 * Container for all credit transfer transaction details.
 */
public class CdtTrfTxInfTag extends Tag {

    public CdtTrfTxInfTag() {
        super(
            "CdtTrfTxInf",
            "Credit Transfer Transaction Information",
            "FITOFICstmrCdtTrf/CdtTrfTxInf",
            "Set of elements used to provide information on the credit side of the payment transaction.",
            "Contains all the information related to a single credit transfer transaction within the pacs.008 message.",
            "<CdtTrfTxInf>",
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
