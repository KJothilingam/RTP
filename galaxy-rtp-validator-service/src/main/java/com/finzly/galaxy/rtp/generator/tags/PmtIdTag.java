package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Payment Identification (PmtId) tag.
 * Container for payment identification details including instruction ID, end-to-end ID, and transaction ID.
 */
public class PmtIdTag extends Tag {

    public PmtIdTag() {
        super(
            "PmtId",
            "Payment Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtId",
            "Set of elements used to provide information on the payment identification.",
            "Contains all the identification elements for a payment transaction within the pacs.008 message.",
            "<PmtId>",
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
