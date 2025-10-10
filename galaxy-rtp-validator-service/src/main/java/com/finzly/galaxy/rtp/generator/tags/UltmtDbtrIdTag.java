package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Identification (Id) tag within UltmtDbtr.
 * Container for unique and unambiguous identification of a party.
 */
public class UltmtDbtrIdTag extends Tag {

    public UltmtDbtrIdTag() {
        super(
            "UltmtDbtrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id",
            "Unique and unambiguous identification of a party.",
            "This element is used on a conditional basis for Identification of any other specific identifier of the ultimate sender.",
            "<Id>",
            "[0..1]",
            null,
            null,
            null,
            Collections.singletonList("Either one element PrivateIdentification / Other or OrganisationIdentification / LEI is being used."),
            Collections.emptyMap(),
            Collections.emptyList(),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // This is a container tag, so it doesn't have a direct value
        return null;
    }

    @Override
    public ValidationResult validate(String value) {
        // Container tags are validated by their structure and child elements
        return ValidationResult.valid();
    }
}
