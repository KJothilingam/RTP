package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Remittance Location Details (RmtLctnDtls) tag within the Related Remittance Information.
 * Set of elements used to provide information on the location and/or delivery of the remittance information.
 */
public class RltdRmtInfRmtLctnDtlsTag extends Tag {

    public RltdRmtInfRmtLctnDtlsTag() {
        super(
            "RltdRmtInfRmtLctnDtls",
            "Remittance Location Details",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RltdRmtInf/RmtLctnDtls",
            "Set of elements used to provide information on the location and/or delivery of the remittance information.",
            null, // Product Usage not specified
            "<RmtLctnDtls>",
            "[0..1]",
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
