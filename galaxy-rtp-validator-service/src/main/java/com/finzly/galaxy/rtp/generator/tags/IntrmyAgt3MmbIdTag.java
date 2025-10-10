package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Member Identification (MmbId) tag within IntrmyAgt3.
 * Identification of a member of a clearing system.
 * Length: 9 characters
 */
public class IntrmyAgt3MmbIdTag extends Tag {
    
    private static final int LENGTH = 9;
    private static final Random random = new Random();
    private static final String NUMERIC_CHARS = "0123456789";

    public IntrmyAgt3MmbIdTag() {
        super(
            "IntrmyAgt3MmbId",
            "Member Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrmyAgt3/FinInstnId/ClrSysMmbId/MmbId",
            "Identification of a member of a clearing system.",
            "Identification of the Routing and Transit Number of the Intermediary FI between the Creditor FI and the RTP Receiving Participant. Intermediary Agent 2 and 3 (if present) are between Intermediary 1 and the Creditor Agent.",
            "<MmbId>",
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
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if MmbId for Intermediary Agent is provided and Local Instrument is not \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\".");
        return reasons;
    }

    @Override
    public String generateValue() {
        // Generate a 9-digit routing/transit number
        return generateRandomNumeric(LENGTH);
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
        
        // Check if all characters are numeric
        return value.matches("\\d{" + LENGTH + "}") ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    private String generateRandomNumeric(int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append(NUMERIC_CHARS.charAt(random.nextInt(NUMERIC_CHARS.length())));
        }
        return builder.toString();
    }
}
