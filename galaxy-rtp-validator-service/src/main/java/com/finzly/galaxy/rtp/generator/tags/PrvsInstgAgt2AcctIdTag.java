package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Identification (Id) tag within Previous Instructing Agent 2 Account.
 * Container for unique and unambiguous identification for the account.
 */
public class PrvsInstgAgt2AcctIdTag extends Tag {

    public PrvsInstgAgt2AcctIdTag() {
        super(
            "PrvsInstgAgt2AcctId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt2Acct/Id",
            "Unique and unambiguous identification for the account between the account owner and the account servicer.",
            null, // Product Usage not specified in image
            "<Id>",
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
