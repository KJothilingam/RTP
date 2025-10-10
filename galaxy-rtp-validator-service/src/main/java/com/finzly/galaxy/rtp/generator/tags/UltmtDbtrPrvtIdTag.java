package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Private Identification (PrvtId) tag within UltmtDbtrId.
 * Container for unique and unambiguous identification of a person.
 */
public class UltmtDbtrPrvtIdTag extends Tag {

    public UltmtDbtrPrvtIdTag() {
        super(
            "UltmtDbtrPrvtId",
            "Private Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/PrvtId",
            "Unique and unambiguous identification of a person, for example a passport.",
            null, // Product Usage not specified in image
            "<PrvtId>",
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
