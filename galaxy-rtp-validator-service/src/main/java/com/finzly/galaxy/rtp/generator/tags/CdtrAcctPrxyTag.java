package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Proxy (Prxy) tag within the Creditor Account.
 * Specifies an alternate assumed name for the identification of the account.
 */
public class CdtrAcctPrxyTag extends Tag {

    public CdtrAcctPrxyTag() {
        super(
            "CdtrAcctPrxy",
            "Proxy",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAcct/Prxy",
            "Specifies an alternate assumed name for the identification of the account.",
            "This field must be used to include the alias (proxy) used to address a transaction initiated via ZELLE.", // Product Usage
            "<Prxy>",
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
