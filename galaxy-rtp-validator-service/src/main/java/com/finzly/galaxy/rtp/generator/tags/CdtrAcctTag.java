package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Creditor Account (CdtrAcct) tag.
 * Unambiguous identification of the account of the creditor.
 */
public class CdtrAcctTag extends Tag {

    public CdtrAcctTag() {
        super(
            "CdtrAcct",
            "Creditor Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAcct",
            "Unambiguous identification of the account of the creditor to which a credit entry will be made as a result of the payment transaction.",
            "Identification of the account of the Creditor at its Financial Institution. This is the account to which the payment is to be credited.", // Product Usage
            "<CdtrAcct>",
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
