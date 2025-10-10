package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Creditor (Cdtr) tag.
 * Party to which an amount of money is due.
 */
public class CdtrTag extends Tag {

    public CdtrTag() {
        super(
            "Cdtr",
            "Creditor",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Cdtr",
            "Party to which an amount of money is due.",
            "Except for special use cases, the party (Receiver) that receives payment from the Debtor / Sender.", // Product Usage
            "<Cdtr>",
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
