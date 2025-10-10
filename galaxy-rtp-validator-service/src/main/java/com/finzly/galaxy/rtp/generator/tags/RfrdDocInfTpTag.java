package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Type (Tp) tag within the Referred Document Information.
 * Specifies the type of referred document.
 */
public class RfrdDocInfTpTag extends Tag {

    public RfrdDocInfTpTag() {
        super(
            "RfrdDocInfTp",
            "Type",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf/Tp",
            "Specifies the type of referred document.",
            "Used to provide additional information throughout the payment chain for Bill Pay use cases (e.g., biller account numbers or invoice numbers).", // Product Usage
            "<Tp>",
            "[0..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("Use of 'Type' may optionally be used even when payment is not Bill Pay related."), // Notes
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
