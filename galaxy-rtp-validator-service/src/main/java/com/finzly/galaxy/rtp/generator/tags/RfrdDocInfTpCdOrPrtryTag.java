package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Code Or Proprietary (CdOrPrtry) tag within the Referred Document Information Type.
 * Provides the type details of the referred document.
 */
public class RfrdDocInfTpCdOrPrtryTag extends Tag {

    public RfrdDocInfTpCdOrPrtryTag() {
        super(
            "RfrdDocInfTpCdOrPrtry",
            "Code Or Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf/Tp/CdOrPrtry",
            "Provides the type details of the referred document.",
            null, // Product Usage not specified
            "<CdOrPrtry>",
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
