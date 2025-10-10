package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Structured (Strd) tag within Remittance Information.
 * Information supplied to enable the matching/reconciliation of an entry with the items that the payment is intended to settle, in a structured form.
 */
public class StrdTag extends Tag {

    public StrdTag() {
        super(
            "Strd",
            "Structured",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd",
            "Information supplied to enable the matching/reconciliation of an entry with the items that the payment is intended to settle, in a structured form.",
            "This element is used to provide additional amounts to describe discounts taken in certain commercial use cases. It must also be used when a pacs.008 is generated as a result of a Request for Return of Funds.", // Product Usage
            "<Strd>",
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
