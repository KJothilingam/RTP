package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within PrvsInstgAgt2Acct.
 * Container for unique identification of an account using an identification scheme.
 */
public class PrvsInstgAgt2AcctOthrTag extends Tag {

    public PrvsInstgAgt2AcctOthrTag() {
        super(
            "PrvsInstgAgt2AcctOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt2Acct/Id/Othr",
            "Unique identification of an account, as assigned by the account servicer, using an identification scheme.",
            null, // Product Usage not specified in image
            "<Othr>",
            "[1..1]",
            null,
            null,
            null,
            Collections.emptyList(),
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
