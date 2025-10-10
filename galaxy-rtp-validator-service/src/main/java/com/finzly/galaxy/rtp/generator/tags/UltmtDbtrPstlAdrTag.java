package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Postal Address (PstlAdr) tag within UltmtDbtr.
 * Container for information that locates and identifies a specific address.
 */
public class UltmtDbtrPstlAdrTag extends Tag {

    public UltmtDbtrPstlAdrTag() {
        super(
            "UltmtDbtrPstlAdr",
            "Postal Address",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/PstlAdr",
            "Information that locates and identifies a specific address, as defined by postal services.",
            null, // Product Usage not specified in image
            "<PstlAdr>",
            "[0..1]",
            null,
            null,
            null,
            Collections.singletonList("Only structured Address possible plus one Address Line available. If Postal Address is included, Street Name, Post Code, Town Name, Country Subdivision, and Country are required."),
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
