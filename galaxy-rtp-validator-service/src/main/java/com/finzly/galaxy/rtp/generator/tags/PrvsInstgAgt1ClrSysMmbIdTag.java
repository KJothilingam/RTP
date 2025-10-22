package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Clearing System Member Identification (ClrSysMmbId) tag within
 * PrvsInstgAgt1.
 * Container for information used to identify a member within a clearing system.
 * Cardinality: [0..1], Status: C (Conditional)
 */
public class PrvsInstgAgt1ClrSysMmbIdTag extends Tag {

    public PrvsInstgAgt1ClrSysMmbIdTag() {
        super(
                "PrvsInstgAgt1ClrSysMmbId",
                "Clearing System Member Identification",
                "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1/FinInstnId/ClrSysMmbId",
                "Information used to identify a member within a clearing system.",
                "Identification of the Previous Instructing Agent 1 within a clearing system.",
                "<ClrSysMmbId>",
                "[0..1]",
                null,
                null,
                null,
                Collections.emptyList(),
                Collections.emptyMap(),
                Collections.singletonList("Contains MmbId as a child element."),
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
