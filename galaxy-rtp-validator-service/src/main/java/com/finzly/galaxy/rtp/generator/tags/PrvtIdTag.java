package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Private Identification (PrvtId) tag.
 * This is part of a CHOICE group with OrgId in the Id field.
 * 
 * Example from PACS.008 structure:
 * 2.764 PrvtId Private Identification [1..1] C
 * - 2.765 DtAndPlcOfBirth Date And Place Of Birth [0..1] O
 * - 2.766 BirthDt Birth Date [1..1] M
 * - 2.768 CityOfBirth City Of Birth [1..1] M
 * - 2.769 CtryOfBirth Country Of Birth [1..1] M
 * - 2.770 Othr Other [0..5] O
 * - 2.771 Id Identification [1..1] M
 * - 2.772 SchmeNm Scheme Name [0..1] O
 * - 2.774 Prtry Proprietary [1..1] M
 */
public class PrvtIdTag extends Tag {

    public PrvtIdTag() {
        super(
                "PrvtId",
                "Private Identification",
                "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/PrvtId",
                "Unique and unambiguous way to identify a person.",
                "Private identification can be provided using any of the identification schemes.",
                "<PrvtId>",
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
        this.addChildTag("DtAndPlcOfBirth");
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


