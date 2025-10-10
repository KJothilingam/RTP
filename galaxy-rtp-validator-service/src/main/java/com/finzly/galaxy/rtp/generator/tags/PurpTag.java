package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Purpose (Purp) tag.
 * Underlying reason for the payment transaction.
 */
public class PurpTag extends Tag {

    public PurpTag() {
        super(
            "Purp",
            "Purpose",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Purp",
            "Underlying reason for the payment transaction.",
            "Purpose is used by the end-customers (initiating party, ultimate debtor, ultimate creditor) to provide information concerning the nature of the payment. It is a content element, not used for processing by any agents in the payment chain.", // Product Usage
            "<Purp>",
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
