package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Scheme Name (SchmeNm) tag within the Initiating Party Organisation Identification Other.
 * Name of the identification scheme.
 */
public class InitgPtyIdOrgIdOthrSchmeNmTag extends Tag {

    public InitgPtyIdOrgIdOthrSchmeNmTag() {
        super(
            "InitgPtyIdOrgIdOthrSchmeNm",
            "Scheme Name",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InitgPty/Id/OrgId/Othr/SchmeNm",
            "Name of the identification scheme.",
            "Used to carry multiple occurrences for use case specific identification(s) and code(s) (e.g., Zelle Product Type or Sender type).",
            "<SchmeNm>",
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
