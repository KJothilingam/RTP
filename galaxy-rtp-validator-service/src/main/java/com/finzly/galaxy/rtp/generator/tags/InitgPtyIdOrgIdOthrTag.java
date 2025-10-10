package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within the Initiating Party Organisation Identification.
 * Unique identification of an organisation, as assigned by an institution, using an identification scheme.
 */
public class InitgPtyIdOrgIdOthrTag extends Tag {

    public InitgPtyIdOrgIdOthrTag() {
        super(
            "InitgPtyIdOrgIdOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InitgPty/Id/OrgId/Othr",
            "Unique identification of an organisation, as assigned by an institution, using an identification scheme.",
            "Used to carry the multiple occurrences of unique identifiers for specific use case or scheme (e.g. Zelle Payment ID).",
            "<Othr>",
            "[1..5]",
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
        // As a mandatory container tag (with multiple occurrences), its presence is expected if the parent is present.
        // Validation typically involves validating its children.
        return ValidationResult.valid();
    }
}
