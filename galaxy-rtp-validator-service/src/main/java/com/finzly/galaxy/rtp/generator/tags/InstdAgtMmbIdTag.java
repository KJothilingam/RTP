package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Member Identification (MmbId) tag within InstdAgt.
 * Identification of a member of a clearing system.
 * Length: 9 characters
 */
public class InstdAgtMmbIdTag extends Tag {
    
    private static final int LENGTH = 9;
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public InstdAgtMmbIdTag() {
        super(
            "InstdAgtMmbId",
            "Member Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstdAgt/FinInstnId/ClrSysMmbId/MmbId",
            "Identification of a member of a clearing system.",
            "Identification of the Instructed Participant, which must carry the real Routing and Transit number of the FI (not a token routing number).",
            "<MmbId>",
            "[1..1]",
            "9 character Routing and Transit Number (alphabetic characters may be present)",
            LENGTH,
            null,
            Arrays.asList(
                "Member Identification must be valid 9 character Routing and Transit Number. Note that alphabetic characters may be used."
            ),
            createReasonCodes(),
            Collections.emptyList(),
            "020010001",
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createReasonCodes() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("RC04", "Reject with Message Status Report (pacs.002) if Routing and Transit number is not supported in RTP.");
        reasons.put("AG01", "Reject with Message Status Report (pacs.002) if Routing and Transit number is not authorized to receive this specific message.");
        reasons.put("9910", "Reject with Message Status Report (pacs.002) if agent is signed off.");
        reasons.put("9947", "Reject with Message Status Report (pacs.002) if agent is suspended.");
        reasons.put("9912", "Reject with Message Status Report (pacs.002) if receiver connection is not available.");
        return reasons;
    }

    @Override
    public String generateValue() {
        // Generate a 9-character routing/transit number
        // Format: 9 character Routing and Transit Number (alphabetic characters may be present)
        return generateRandomAlphaNumeric(LENGTH);
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check if all characters are alphanumeric
        return value.matches("[A-Za-z0-9]{" + LENGTH + "}") ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    private String generateRandomAlphaNumeric(int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return builder.toString();
    }
}
