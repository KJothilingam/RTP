package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Related Remittance Information (RltdRmtInf) tag.
 * Provides information related to the handling of the remittance information by any of the agents in the transaction processing chain.
 */
public class RltdRmtInfTag extends Tag {

    public RltdRmtInfTag() {
        super(
            "RltdRmtInf",
            "Related Remittance Information",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RltdRmtInf",
            "Provides information related to the handling of the remittance information by any of the agents in the transaction processing chain.",
            "This element will be used if a remittance advice has been sent (remt.001) by the Debtor or for identification of the external location of the remittance information if the remt.001 message is not used.", // Product Usage
            "<RltdRmtInf>",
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
