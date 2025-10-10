package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Clearing System Member Identification (ClrSysMmbId) tag within the Debtor Agent Financial Institution Identification.
 * Information used to identify a member within a clearing system.
 */
public class DbtrAgtFinInstnIdClrSysMmbIdTag extends Tag {

    public DbtrAgtFinInstnIdClrSysMmbIdTag() {
        super(
            "DbtrAgtFinInstnIdClrSysMmbId",
            "Clearing System Member Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAgt/FinInstnId/ClrSysMmbId",
            "Information used to identify a member within a clearing system.",
            null, // Product Usage not specified
            "<ClrSysMmbId>",
            "[0..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            "CHASUS33", // Example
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
