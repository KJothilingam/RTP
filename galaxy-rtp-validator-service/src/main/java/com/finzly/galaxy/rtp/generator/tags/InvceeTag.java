package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Invoicee (Invcee) tag within Structured Remittance Information.
 * Identification of the party to whom an invoice is issued, when it is different from the debtor or ultimate debtor.
 */
public class InvceeTag extends Tag {

    public InvceeTag() {
        super(
            "Invcee",
            "Invoicee",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/Invcee",
            "Identification of the party to whom an invoice is issued, when it is different from the debtor or ultimate debtor.",
            "The Invoicee is the debtor of the credit transfer, this field is used to carry identifications or account numbers related to the invoicee of the Credit Transfer (pacs.008).", // Product Usage
            "<Invcee>",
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
