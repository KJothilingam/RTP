package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Invoicer (Invcr) tag within Structured Remittance Information.
 * Identification of the organisation issuing the invoice, when it is different from the creditor or ultimate creditor.
 */
public class InvcrTag extends Tag {

    public InvcrTag() {
        super(
            "Invcr",
            "Invoicer",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/Invcr",
            "Identification of the organisation issuing the invoice, when it is different from the creditor or ultimate creditor.",
            "The Invoicer is the creditor in the Credit Transfer (pacs.008), the field is used to carry identifications or account numbers related to the invoicer of the Credit Transfer (pacs.008).", // Product Usage
            "<Invcr>",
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
