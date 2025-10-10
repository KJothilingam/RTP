package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within UltmtDbtrOrgId.
 * Container for unique identification of an organisation using an identification scheme.
 */
public class UltmtDbtrOrgIdOthrTag extends Tag {

    public UltmtDbtrOrgIdOthrTag() {
        super(
            "UltmtDbtrOrgIdOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId/Othr",
            "Unique identification of an organisation, as assigned by an institution, using an identification scheme.",
            null, // Product Usage not specified in image
            "<Othr>",
            "[0..5]",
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
