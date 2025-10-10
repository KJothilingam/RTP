package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Referred Document Amount (RfrdDocAmt) tag within Structured Remittance Information.
 * Provides details on the amounts of the referred document.
 */
public class RfrdDocAmtTag extends Tag {

    public RfrdDocAmtTag() {
        super(
            "RfrdDocAmt",
            "Referred Document Amount",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocAmt",
            "Provides details on the amounts of the referred document.",
            "The element Referred Document Amount is used for the ability to show specific amounts referred either from the Creditor or Debtor (including their FIs).", // Product Usage
            "<RfrdDocAmt>",
            "[0..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("Please refer to the section \"Referred Document Amount Usage in RTP Credit Transfers\" for additional information on the usage of this field."), // Notes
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
