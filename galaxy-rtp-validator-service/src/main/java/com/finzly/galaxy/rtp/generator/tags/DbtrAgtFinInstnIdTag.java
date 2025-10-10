package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Financial Institution Identification (FinInstnId) tag within the Debtor Agent.
 * Unique and unambiguous identification of a financial institution, as assigned under an internationally recognised or proprietary identification scheme.
 */
public class DbtrAgtFinInstnIdTag extends Tag {

    public DbtrAgtFinInstnIdTag() {
        super(
            "DbtrAgtFinInstnId",
            "Financial Institution Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAgt/FinInstnId",
            "Unique and unambiguous identification of a financial institution, as assigned under an internationally recognised or proprietary identification scheme.",
            null, // Product Usage not specified
            "<FinInstnId>",
            "[1..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("This element will include the Routing and Transit number as provided in the Member Identification field."), // Notes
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
