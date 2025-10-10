package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Represents the Business Identifier Code for Financial Institutions (BICFI) tag within PrvsInstgAgt3.
 * Code allocated to a financial institution by the ISO 9362 Registration Authority.
 * Length: 11 characters (or 8, but for this context, 11 is implied by regex and length field).
 */
public class PrvsInstgAgt3BICFITag extends Tag {
    
    private static final String REGEX = "[A-Z0-9]{4,4}[A-Z]{2,2}[A-Z0-9]{2,2}([A-Z0-9]{3,3}){0,1}";
    private static final int LENGTH = 11; // Implied by regex and length field, though 8 is also valid for BICs generally.
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String ALPHA_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public PrvsInstgAgt3BICFITag() {
        super(
            "PrvsInstgAgt3BICFI",
            "Business Identifier Code for Financial Institutions",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt3/FinInstnId/BICFI",
            "Code allocated to a financial institution by the ISO 9362 Registration Authority as described in ISO 9362: 2014 - \"Banking - Banking telecommunication messages - Business identifier code (BIC)\".",
            "If Previous Instructing Agent3 is present, then Previous Instructing Agent3 identifies the agent between the Previous Instructing Agent2 and the Instructing Agent.",
            "<BICFI>",
            "[0..1]",
            null,
            LENGTH,
            REGEX,
            Arrays.asList(
                "Valid BICs for financial institutions are registered by the ISO 9362 Registration Authority in the BIC directory, and consist of eight (8) or eleven (11) contiguous characters.",
                "BICFI is only allowed when Local Instrument is \"OLO\" or \"IXB\"."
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
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if BICFI is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\".");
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
            System.err.println("Generated BICFI length mismatch: Expected " + LENGTH + ", Got " + generatedBIC.length());
        }

        Pattern pattern = Pattern.compile(REGEX);
        if (!pattern.matcher(generatedBIC).matches()) {
            System.err.println("Generated BICFI does not match regex: " + generatedBIC);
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

        // Rule: BICFI is only allowed when Local Instrument is "OLO" or "IXB".
        // This rule requires external context (the value of Local Instrument),
        // so it cannot be fully validated within this tag's standalone validate method.
        // It would be handled by a higher-level message validator.

        // Rule: The RTP Network will reject with code '650' if BICFI is used and Local Instrument is "INTERMEDIARY", etc.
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
