package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Ultimate Creditor (UltmtCdtr) tag.
 * Ultimate party to which an amount of money is due.
 */
public class UltmtCdtrTag extends Tag {

    public UltmtCdtrTag() {
        super(
            "UltmtCdtr",
            "Ultimate Creditor",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr",
            "Ultimate party to which an amount of money is due.",
            "Ultimate Creditor is only permitted when Local Instrument / Proprietary code is set to 'INDIRECT DOMESTIC', 'OLO', 'IXB', 'INTERMEDIARY', or 'ZELLE'. Please refer to the guidelines for these use cases.", // Product Usage
            "<UltmtCdtr>",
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
