package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Identification (Id) tag within the Debtor.
 * Unique identification of an account, a person or an organisation, as assigned by an institution.
 */
public class DbtrIdTag extends Tag {

    public DbtrIdTag() {
        super(
            "DbtrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr/Id",
            "Unique identification of an account, a person or an organisation, as assigned by an institution.",
            null, // Product Usage not specified in image
            "<Id>",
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
