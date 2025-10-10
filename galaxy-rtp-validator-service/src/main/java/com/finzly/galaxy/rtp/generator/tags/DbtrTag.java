package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Debtor (Dbtr) tag.
 * Party that owes an amount of money to the (ultimate) creditor.
 */
public class DbtrTag extends Tag {

    public DbtrTag() {
        super(
            "Dbtr",
            "Debtor",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr",
            "Party that owes an amount of money to the (ultimate) creditor.",
            "Except for special use cases, the party (Sender) that instructs its Financial Institution to pay the Creditor / Receiver.",
            "<Dbtr>",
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
