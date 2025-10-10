package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Debtor Agent Account (DbtrAgtAcct) tag.
 * Unambiguous identification of the account of the debtor agent at its servicing agent in the payment chain.
 */
public class DbtrAgtAcctTag extends Tag {

    public DbtrAgtAcctTag() {
        super(
            "DbtrAgtAcct",
            "Debtor Agent Account",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAgtAcct",
            "Unambiguous identification of the account of the debtor agent at its servicing agent in the payment chain.",
            "Identification of the account of the Debtor FI at its correspondent bank.", // Product Usage
            "<DbtrAgtAcct>",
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
