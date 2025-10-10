package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Represents the Any BIC (AnyBIC) tag within UltmtDbtrOrgId.
 * Business identification code of the organisation.
 * Length: 11 characters
 */
public class UltmtDbtrOrgIdAnyBICTag extends Tag {
    
    private static final int LENGTH = 11;
    private static final String REGEX = "[A-Z0-9]{4,4}[A-Z]{2,2}[A-Z0-9]{2,2}([A-Z0-9]{3,3}){0,1}";
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String ALPHA_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public UltmtDbtrOrgIdAnyBICTag() {
        super(
            "UltmtDbtrOrgIdAnyBIC",
            "Any BIC",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/OrgId/AnyBIC",
            "Business identification code of the organisation.",
            null, // Product Usage not specified in image
            "<AnyBIC>",
            "[0..1]",
            null,
            LENGTH,
            REGEX,
            Arrays.asList(
                "Only a valid Business identifier code is allowed. Business identifier codes for financial or non-financial institutions are registered by the ISO 9362 Registration Authority in the BIC directory, and consists of eight (8) or eleven (11) contiguous characters.",
                "Only allowed when Local Instrument is \"OLO\" or \"IXB\"."
            ),
            createReasonCodes(),
            Collections.emptyList(),
            "CHASUS33",
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createReasonCodes() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if AnyBIC is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\".");
        return reasons;
    }

    @Override
    public String generateValue() {
        // Generate 4 alphanumeric (Institution Code)
        String institutionCode = generateRandomString(ALPHANUMERIC_CHARS, 4);
        // Generate 2 alphabetic (Country Code)
        String countryCode = generateRandomString(ALPHA_CHARS, 2);
        // Generate 2 alphanumeric (Location Code)
        String locationCode = generateRandomString(ALPHANUMERIC_CHARS, 2);
        // Generate 3 alphanumeric (Branch Code) - optional, but for length 11, it's present
        String branchCode = generateRandomString(ALPHANUMERIC_CHARS, 3);

        String generatedBIC = institutionCode + countryCode + locationCode + branchCode;

        if (generatedBIC.length() != LENGTH) {
            System.err.println("Generated AnyBIC length mismatch: Expected " + LENGTH + ", Got " + generatedBIC.length());
        }

        Pattern pattern = Pattern.compile(REGEX);
        if (!pattern.matcher(generatedBIC).matches()) {
            System.err.println("Generated AnyBIC does not match regex: " + generatedBIC);
            return "CHASUS33"; // Fallback to example
        }
        return generatedBIC;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            // Occurrence is [0..1], so null/empty is valid if not present.
            // However, if present, it must be valid.
            // This validation assumes the tag is present if this method is called.
            return ValidationResult.invalid("Validation failed");
        }

        if (value.length() != 8 && value.length() != LENGTH) { // BICs can be 8 or 11 characters
            return ValidationResult.invalid("Validation failed");
        }

        Pattern pattern = Pattern.compile(REGEX);
        if (!pattern.matcher(value).matches()) {
            return ValidationResult.invalid("Validation failed");
        }

        // Rule: AnyBIC is only allowed when Local Instrument is "OLO" or "IXB".
        // This rule requires external context (the value of Local Instrument),
        // so it cannot be fully validated within this tag's standalone validate method.
        // It would be handled by a higher-level message validator.

        // Rule: The RTP Network will reject with code '650' if AnyBIC is used and Local Instrument is "INTERMEDIARY", etc.
        // Similar to the above, this requires external context.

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
