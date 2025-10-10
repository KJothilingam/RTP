package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Creditor Agent Account (CdtrAgtAcct) tag.
 * Unambiguous identification of the account of the creditor agent at its servicing agent to which a credit entry will be made as a result of the payment transaction.
 */
public class CdtrAgtAcctTag extends Tag {

    public CdtrAgtAcctTag() {
        super(
            "CdtrAgtAcct",
            "Creditor Agent Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAgtAcct",
            "Unambiguous identification of the account of the creditor agent at its servicing agent to which a credit entry will be made as a result of the payment transaction.",
            "Identification of the account of the Creditor FI at its correspondent bank. This should only be used when local instrument is \"OLO\", \"INDIRECT DOMESTIC\", or \"IXB\".", // Product Usage
            "<CdtrAgtAcct>",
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
