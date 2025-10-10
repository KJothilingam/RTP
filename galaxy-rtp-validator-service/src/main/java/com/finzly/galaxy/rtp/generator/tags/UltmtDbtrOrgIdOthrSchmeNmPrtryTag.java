package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Proprietary (Prtry) tag within UltmtDbtrOrgIdOthrSchmeNm.
 * Name of the identification scheme, in a free text form.
 * Length: 35 characters
 */
public class UltmtDbtrOrgIdOthrSchmeNmPrtryTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final Random random = new Random();
    private static final String[] SAMPLE_SCHEMES = {
        "BIC", "LEI", "DUNS", "EIN", "SSN", "TAX_ID", "REG_NUM", "CUSTOM_ID"
    };

    public UltmtDbtrOrgIdOthrSchmeNmPrtryTag() {
        super(
            "UltmtDbtrOrgIdOthrSchmeNmPrtry",
            "Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId/Othr/SchmeNm/Prtry",
            "Name of the identification scheme, in a free text form.",
            "The instance of the specified scheme must match the instance used in the Identification field.",
            "<Prtry>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            "BIC",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a random scheme name from the sample list
        return SAMPLE_SCHEMES[random.nextInt(SAMPLE_SCHEMES.length)];
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Basic validation - scheme name should not be empty and within length limit
        return !value.trim().isEmpty() ? ValidationResult.invalid("Value cannot be empty") : ValidationResult.valid();
    }
}
