package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Identification (Id) tag within the Ultimate Creditor.
 * Unique and unambiguous identification of a party.
 */
public class UltmtCdtrIdTag extends Tag {

    public UltmtCdtrIdTag() {
        super(
            "UltmtCdtrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id",
            "Unique and unambiguous identification of a party.",
            "This element is used on a conditional basis for Identification of any other specific identifier of the ultimate recipient.", // Product Usage
            "<Id>",
            "[0..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("Either one element PrivateIdentification / Other or OrganisationIdentification / LEI is being used."), // Notes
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
