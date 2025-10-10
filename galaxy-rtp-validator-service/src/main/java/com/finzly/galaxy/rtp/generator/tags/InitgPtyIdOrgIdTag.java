package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Organisation Identification (OrgId) tag within the Initiating Party Identification.
 * Unique and unambiguous way to identify an organisation.
 */
public class InitgPtyIdOrgIdTag extends Tag {

    public InitgPtyIdOrgIdTag() {
        super(
            "InitgPtyIdOrgId",
            "Organisation Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InitgPty/Id/OrgId",
            "Unique and unambiguous way to identify an organisation.",
            null, // Product Usage not specified in image
            "<OrgId>",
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
        // As a mandatory container tag, its presence is expected if the parent is present.
        // Validation typically involves validating its children.
        return ValidationResult.valid();
    }
}
