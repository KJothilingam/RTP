package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Member Identification (MmbId) tag within PrvsInstgAgt2.
 * Identification of a member of a clearing system.
 * Length: 9 characters
 */
public class PrvsInstgAgt2MmbIdTag extends Tag {
    
    private static final int LENGTH = 9;
    private static final Random random = new Random();
    private static final String NUMERIC_CHARS = "0123456789";

    public PrvsInstgAgt2MmbIdTag() {
        super(
            "PrvsInstgAgt2MmbId",
            "Member Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt2/FinInstnId/ClrSysMmbId/MmbId",
            "Identification of a member of a clearing system.",
            "Identification of the Routing and Transit number of the Intermediary FI between the Debtor FI and the RTP Sending Participant. The number of the Intermediary FI (1, 2, or 3) is counted from its distance from Debtor FI.",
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
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if MmbId for Previous Instructing Agent is provided and Local Instrument is not \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\".");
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
