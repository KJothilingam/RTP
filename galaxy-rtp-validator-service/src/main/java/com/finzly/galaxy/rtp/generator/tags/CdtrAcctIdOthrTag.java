package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within the Creditor Account Identification.
 * Unique identification of an account, as assigned by the account servicer, using an identification scheme.
 */
public class CdtrAcctIdOthrTag extends Tag {

    public CdtrAcctIdOthrTag() {
        super(
            "CdtrAcctIdOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAcct/Id/Othr",
            "Unique identification of an account, as assigned by the account servicer, using an identification scheme.",
            "Unique identification of a Creditor Customer account, as assigned by the Creditor FI.", // Product Usage
            "<Othr>",
            "[1..1]", // Mandatory if chosen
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
        // As a mandatory container tag (if chosen), its presence is implied by its children.
        // Validation typically involves validating its children.
        return ValidationResult.valid();
    }
}
