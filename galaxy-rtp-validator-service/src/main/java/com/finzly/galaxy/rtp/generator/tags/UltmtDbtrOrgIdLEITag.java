package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Represents the Legal Entity Identifier (LEI) tag within UltmtDbtrOrgId.
 * Legal entity identification as an alternate identification for a party.
 * Length: 20 characters
 */
public class UltmtDbtrOrgIdLEITag extends Tag {
    
    private static final int LENGTH = 20;
    private static final String REGEX = "[A-Z0-9]{18,18}[0-9]{2,2}";
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String NUMERIC_CHARS = "0123456789";

    public UltmtDbtrOrgIdLEITag() {
        super(
            "UltmtDbtrOrgIdLEI",
            "Legal Entity Identifier",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId/LEI",
            "Legal entity identification as an alternate identification for a party.",
            "Optional legal entity identifier when the referenced party is not a consumer.",
            "<LEI>",
            "[0..1]",
            null,
            LENGTH,
            REGEX,
            Collections.singletonList("The first 20 characters of Instruction Identification are validated for structural alignment in accordance with the format specification above."),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002)."),
            Collections.singletonList("LEI has to be present if Othr is not present under Id>>OrgId."),
            "123456789012345000",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate 18 alphanumeric characters
        String alphanumericPart = generateRandomString(ALPHANUMERIC_CHARS, 18);
        // Generate 2 numeric characters
        String numericPart = generateRandomString(NUMERIC_CHARS, 2);
        
        String generatedLEI = alphanumericPart + numericPart;

        if (generatedLEI.length() != LENGTH) {
            System.err.println("Generated LEI length mismatch: Expected " + LENGTH + ", Got " + generatedLEI.length());
        }

        Pattern pattern = Pattern.compile(REGEX);
        if (!pattern.matcher(generatedLEI).matches()) {
            System.err.println("Generated LEI does not match regex: " + generatedLEI);
            return "123456789012345000"; // Fallback to example
        }
        return generatedLEI;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            // Occurrence is [0..1], so null/empty is valid if not present.
            // However, if present, it must be valid.
            // This validation assumes the tag is present if this method is called.
            return ValidationResult.invalid("Validation failed");
        }

        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }

        Pattern pattern = Pattern.compile(REGEX);
        if (!pattern.matcher(value).matches()) {
            return ValidationResult.invalid("Validation failed");
        }

        // Rule: LEI has to be present if Othr is not present under Id>>OrgId.
        // This rule requires external context (checking if Othr is present),
        // so it cannot be fully validated within this tag's standalone validate method.
        // It would be handled by a higher-level message validator.

        return ValidationResult.valid();
    }

    private String generateRandomString(String characters, int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append(characters.charAt(random.nextInt(characters.length())));
        }
        return builder.toString();
    }
}
