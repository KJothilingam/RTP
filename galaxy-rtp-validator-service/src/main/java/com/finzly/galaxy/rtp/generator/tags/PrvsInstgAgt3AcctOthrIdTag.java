package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within Other identification in PrvsInstgAgt3Acct.
 * Identification assigned by an institution.
 * Length: 34 characters
 */
public class PrvsInstgAgt3AcctOthrIdTag extends Tag {
    
    private static final int LENGTH = 34;
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public PrvsInstgAgt3AcctOthrIdTag() {
        super(
            "PrvsInstgAgt3AcctOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt3Acct/Id/Othr/Id",
            "Identification assigned by an institution.",
            null, // Product Usage not specified in image
            "<Id>",
            "[1..1]",
            null,
            LENGTH,
            null,
            Arrays.asList(
                "Only allowed when Local Instrument is \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\"."
            ),
            createReasonCodes(),
            Collections.emptyList(),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createReasonCodes() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if Previous Instructing Agent Account is provided and Local Instrument is not \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\".");
        return reasons;
    }

    @Override
    public String generateValue() {
        // Generate a unique alphanumeric identification
        // Format: OTHR3-{timestamp}-{random}
        String timestamp = String.valueOf(System.currentTimeMillis() % 1000000); // 6 digits
        String randomPart = generateRandomAlphaNumeric(8);
        String generatedId = "OTHR3-" + timestamp + "-" + randomPart;
        
        // Ensure it fits within 34 characters
        if (generatedId.length() > LENGTH) {
            return generatedId.substring(0, LENGTH);
        }
        
        return generatedId;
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
        
        // Basic alphanumeric validation
        return value.matches("[A-Za-z0-9\\-_]{1,34}") ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    private String generateRandomAlphaNumeric(int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return builder.toString();
    }
}
