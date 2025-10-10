package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Member Identification (MmbId) tag within InstgAgt.
 * Identification of a member of a clearing system.
 * Length: 9 characters
 */
public class InstgAgtMmbIdTag extends Tag {
    
    private static final int LENGTH = 9;
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public InstgAgtMmbIdTag() {
        super(
            "InstgAgtMmbId",
            "Member Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstgAgt/FinInstnId/ClrSysMmbId/MmbId",
            "Identification of a member of a clearing system.",
            "Identification of the Instructing Participant, which must carry the real Routing and Transit number of the FI (not a token routing number).",
            "<MmbId>",
            "[1..1]",
            "9 character Routing and Transit Number (alphabetic characters may be present)",
            LENGTH,
            null,
            Arrays.asList(
                "Member Identification must be valid 9 character Routing and Transit Number stored in the RTP system."
            ),
            createReasonCodes(),
            Collections.emptyList(),
            "021200201",
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createReasonCodes() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if Routing and Transit number is not supported in RTP database.");
        reasons.put("RC02", "Reject with Message Status Report (pacs.002) if Routing and Transit number is different than the sending FI, not a valid Participant, or not authorized to send this specific message.");
        reasons.put("9934", "Reject with Message Status Report (pacs.002) if agent is signed off.");
        reasons.put("9946", "Reject with Message Status Report (pacs.002) if agent is suspended.");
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
