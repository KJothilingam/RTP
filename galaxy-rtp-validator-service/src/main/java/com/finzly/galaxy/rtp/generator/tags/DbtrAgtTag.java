package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Debtor Agent (DbtrAgt) tag.
 * Financial institution servicing an account for the debtor.
 */
public class DbtrAgtTag extends Tag {

    public DbtrAgtTag() {
        super(
            "DbtrAgt",
            "Debtor Agent",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAgt",
            "Financial institution servicing an account for the debtor.",
            "This is the Debtor FI that holds the Debtor's account that is used to make the payment. Notwithstanding the ISO term 'agent' this entity is a Financial Institution and not an agent of the Debtor.", // Product Usage
            "<DbtrAgt>",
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
