package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Financial Institution Identification (FinInstnId) tag within
 * PrvsInstgAgt1.
 * Container for unique and unambiguous identification of a financial
 * institution.
 * Cardinality: [1..1], Status: M (Mandatory)
 */
public class PrvsInstgAgt1FinInstnIdTag extends Tag {

    public PrvsInstgAgt1FinInstnIdTag() {
        super(
                "PrvsInstgAgt1FinInstnId",
                "Financial Institution Identification",
                "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1/FinInstnId",
                "Unique and unambiguous identification of a financial institution, as assigned under an internationally recognised or proprietary identification scheme.",
                "Identification of the Financial Institution of the Previous Instructing Agent 1 in the payment chain.",
                "<FinInstnId>",
                "[1..1]",
                null,
                null,
                null,
                Collections.emptyList(),
                Collections.emptyMap(),
                Collections.singletonList("Contains either BICFI or ClrSysMmbId as a choice group."),
                null,
                Collections.emptyMap(),
                null,
                null);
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
