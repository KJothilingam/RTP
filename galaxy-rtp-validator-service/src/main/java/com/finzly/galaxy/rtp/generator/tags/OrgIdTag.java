package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Organisation Identification (OrgId) tag.
 * This is part of a CHOICE group with PrvtId in the Id field.
 * 
 * Example from PACS.008 structure:
 * 2.755 OrgId Organisation Identification [1..1] C
 * - 2.756 AnyBIC Any BIC [0..1] O
 * - 2.757 LEI LEI [0..1] C
 * - 2.758 Othr Other [0..5] O
 * - 2.759 Id Identification [1..1] M
 * - 2.760 SchmeNm Scheme Name [0..1] O
 * - 2.762 Prtry Proprietary [1..1] M
 */
public class OrgIdTag extends Tag {

    public OrgIdTag() {
        super(
                "OrgId",
                "Organisation Identification",
                "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId",
                "Unique and unambiguous way to identify an organisation.",
                "Organisation identification can be provided using any of the identification schemes.",
                "<OrgId>",
                "[1..1]",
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
        this.addChildTag("AnyBIC");
        this.addChildTag("LEI");
        this.addChildTag("Othr");

        // Mark as choice element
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
        // As a conditional container tag, validation involves its children.
        return ValidationResult.valid();
    }
}


