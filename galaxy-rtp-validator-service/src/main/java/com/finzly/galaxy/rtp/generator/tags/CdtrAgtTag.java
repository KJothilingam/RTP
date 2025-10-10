package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Creditor Agent (CdtrAgt) tag.
 * A financial institution servicing an account for the creditor.
 */
public class CdtrAgtTag extends Tag {

    public CdtrAgtTag() {
        super(
            "CdtrAgt",
            "Creditor Agent",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAgt",
            "A financial institution servicing an account for the creditor.",
            "This refers to the Creditor Financial Institution (FI) that holds the Creditor's account used for making the payment. Notwithstanding the ISO term 'agent' this entity is a Financial Institution and not an agent of the Creditor.", // Product Usage
            "<CdtrAgt>",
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
