package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Ultimate Debtor (UltmtDbtr) tag.
 * Container for identification details of the ultimate debtor.
 */
public class UltmtDbtrTag extends Tag {

    public UltmtDbtrTag() {
        super(
            "UltmtDbtr",
            "Ultimate Debtor",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr",
            "Ultimate party that owes an amount of money to the (ultimate) creditor.",
            "Ultimate Debtor is only permitted when Local Instrument / Proprietary Code is set to 'INDIRECT DOMESTIC', 'OLO', 'IXB', 'INTERMEDIARY', or 'ZELLE'. See guidelines for these use cases for a description of how Ultimate Debtor is used.",
            "<UltmtDbtr>",
            "[0..1]",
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
