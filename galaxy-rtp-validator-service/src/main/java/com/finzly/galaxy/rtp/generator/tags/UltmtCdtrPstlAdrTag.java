package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Postal Address (PstlAdr) tag within the Ultimate Creditor.
 * Information that locates and identifies a specific address, as defined by postal services.
 */
public class UltmtCdtrPstlAdrTag extends Tag {

    public UltmtCdtrPstlAdrTag() {
        super(
            "UltmtCdtrPstlAdr",
            "Postal Address",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/PstlAdr",
            "Information that locates and identifies a specific address, as defined by postal services.",
            null, // Product Usage not specified
            "<PstlAdr>",
            "[0..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Arrays.asList(
                "Only structured Address possible plus one Address Line available. If Postal Address is included, Street Name, Post Code, Town Name, Country Subdivision, and Country are required."
            ), // Rules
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
