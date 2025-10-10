package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Scheme Name (SchmeNm) tag within UltmtDbtrPrvtIdOthr.
 * Container for name of the identification scheme.
 */
public class UltmtDbtrPrvtIdOthrSchmeNmTag extends Tag {

    public UltmtDbtrPrvtIdOthrSchmeNmTag() {
        super(
            "UltmtDbtrPrvtIdOthrSchmeNm",
            "Scheme Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/PrvtId/Othr/SchmeNm",
            "Name of the identification scheme.",
            null, // Product Usage not specified in image
            "<SchmeNm>",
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
