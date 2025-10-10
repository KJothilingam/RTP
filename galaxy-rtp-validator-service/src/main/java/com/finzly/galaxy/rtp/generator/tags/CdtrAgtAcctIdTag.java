package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Identification (Id) tag within the Creditor Agent Account.
 * Unique and unambiguous identification for the account between the account owner and the account servicer.
 */
public class CdtrAgtAcctIdTag extends Tag {

    public CdtrAgtAcctIdTag() {
        super(
            "CdtrAgtAcctId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAgtAcct/Id",
            "Unique and unambiguous identification for the account between the account owner and the account servicer.",
            null, // Product Usage not specified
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
