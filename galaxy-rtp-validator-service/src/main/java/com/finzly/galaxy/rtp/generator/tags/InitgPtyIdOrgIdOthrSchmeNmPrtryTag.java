package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Proprietary (Prtry) tag within the Initiating Party Organisation Identification Other Scheme Name.
 * Name of the identification scheme, in a free text form.
 */
public class InitgPtyIdOrgIdOthrSchmeNmPrtryTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public InitgPtyIdOrgIdOthrSchmeNmPrtryTag() {
        super(
            "InitgPtyIdOrgIdOthrSchmeNmPrtry",
            "Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InitgPty/Id/OrgId/Othr/SchmeNm/Prtry",
            "Name of the identification scheme, in a free text form.",
            "Used to carry Zelle related information such as: Zelle Product Type, Zelle Sender Type. **Please refer to the \"Zelle Implementation Guide\" for details on specific mapping guidance.**",
            "<Prtry>",
            "[1..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Arrays.asList("**Please refer to the \"Zelle Implementation Guide\" for details on specific mapping guidance.**"), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 35
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
