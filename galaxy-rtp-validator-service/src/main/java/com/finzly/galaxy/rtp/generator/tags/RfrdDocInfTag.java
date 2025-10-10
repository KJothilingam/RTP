package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Referred Document Information (RfrdDocInf) tag within Structured Remittance Information.
 * Provides the identification and the content of the referred document.
 */
public class RfrdDocInfTag extends Tag {

    public RfrdDocInfTag() {
        super(
            "RfrdDocInf",
            "Referred Document Information",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocInf",
            "Provides the identification and the content of the referred document.",
            "Multiple occurrences are used to carry additional information related to the payment under specific conditions. When a Credit Transfer is used to return funds associated with a previously completed Credit Transfer, the identification of the original Credit Transfer being returned will be included in these fields. Specific to Bill Pay use cases, it may contain the end customer account number within the biller system or an invoice number.", // Product Usage
            "<RfrdDocInf>",
            "[0..5]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("This field must be used if the Credit Transfer is returning funds associated with a previously completed RTP Credit Transfer. It may be optionally used to carry biller account and invoice information."), // Notes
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
