package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Ultimate Debtor (UltmtDbtr) tag.
 * This is an optional field that can contain either OrgId or PrvtId as a
 * CHOICE.
 * 
 * Example from PACS.008 structure:
 * 2.730 UltmtDbtr Ultimate Debtor [0..1] O
 * - 2.731 Nm Name [1..1] M
 * - 2.732 PstlAdr Postal Address [0..1] O
 * - 2.754 Id Identification [0..1] C
 * - CHOICE: 2.755 OrgId OR 2.764 PrvtId
 */
public class UltmtDbtrTag extends Tag {

    public UltmtDbtrTag() {
        super(
                "UltmtDbtr",
                "Ultimate Debtor",
                "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr",
                "Ultimate party that owes an amount of money to the (ultimate) creditor.",
                "The ultimate debtor is the party that owes an amount of money to the (ultimate) creditor.",
                "<UltmtDbtr>",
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
                null // Further Info Reference
        );

        // Set up child tags
        this.addChildTag("Nm");
        this.addChildTag("PstlAdr");
        this.addChildTag("Id");

        // Set up choice group for Id field
        this.setChoiceGroup("IdChoice", Arrays.asList("OrgId", "PrvtId"));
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