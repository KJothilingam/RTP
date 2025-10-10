package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Identification (Id) tag within the Invoicee.
 * Unique and unambiguous identification of a party.
 */
public class InvceeIdTag extends Tag {

    public InvceeIdTag() {
        super(
            "InvceeId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/Invcee/Id",
            "Unique and unambiguous identification of a party.",
            "This element is used on a conditional basis for Identification of any other specific identifier of the ultimate receiver.", // Product Usage
            "<Id>",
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
