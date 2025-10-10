package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Financial Institution Identification (FinInstnId) tag within InstdAgt.
 * Container for unique and unambiguous identification of a financial institution.
 */
public class InstdAgtFinInstnIdTag extends Tag {

    public InstdAgtFinInstnIdTag() {
        super(
            "InstdAgtFinInstnId",
            "Financial Institution Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstdAgt/FinInstnId",
            "Unique and unambiguous identification of a financial institution, as assigned under an internationally recognised or proprietary identification scheme.",
            null, // Product Usage not specified in image
            "<FinInstnId>",
            "[1..1]",
            null,
            null,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.singletonList("This element will include the Routing and Transit number and is provided in the Member Identification field."),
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
