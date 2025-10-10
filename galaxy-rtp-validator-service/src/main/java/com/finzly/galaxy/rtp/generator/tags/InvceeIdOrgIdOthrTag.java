package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within the Invoicee Organisation Identification.
 * Unique identification of an organisation, as assigned by an institution, using an identification scheme.
 */
public class InvceeIdOrgIdOthrTag extends Tag {

    public InvceeIdOrgIdOthrTag() {
        super(
            "InvceeIdOrgIdOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/Invcee/Id/OrgId/Othr",
            "Unique identification of an organisation, as assigned by an institution, using an identification scheme.",
            null, // Product Usage not specified
            "<Othr>",
            "[1..1]",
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
        // As a mandatory container tag, its presence is implied by its children.
        // Validation typically involves validating its children.
        return ValidationResult.valid();
    }
}
