package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within the Ultimate Creditor Organisation Identification.
 * Unique identification of an organisation, as assigned by an institution, using an identification scheme.
 */
public class UltmtCdtrIdOrgIdOthrTag extends Tag {

    public UltmtCdtrIdOrgIdOthrTag() {
        super(
            "UltmtCdtrIdOrgIdOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/OrgId/Othr",
            "Unique identification of an organisation, as assigned by an institution, using an identification scheme.",
            null, // Product Usage not specified
            "<Othr>",
            "[0..5]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // As a container tag, it does not generate a direct value.
        // Its children will generate values.
        return "";
    }

    @Override
    public ValidationResult validate(String value) {
        // As an optional container tag, its absence is valid.
        // If present, validation typically involves validating its children.
        return ValidationResult.valid();
    }
}
