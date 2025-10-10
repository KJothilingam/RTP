package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Organisation Identification (OrgId) tag within UltmtDbtrId.
 * Container for unique and unambiguous way to identify an organisation.
 */
public class UltmtDbtrOrgIdTag extends Tag {

    public UltmtDbtrOrgIdTag() {
        super(
            "UltmtDbtrOrgId",
            "Organisation Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId",
            "Unique and unambiguous way to identify an organisation.",
            null, // Product Usage not specified in image
            "<OrgId>",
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
