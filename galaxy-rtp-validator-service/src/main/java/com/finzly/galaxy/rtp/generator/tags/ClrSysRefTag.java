package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Clearing System Reference (ClrSysRef) tag.
 * Unique reference assigned by a clearing system to unambiguously identify the instruction.
 * Length: 35 characters (Max35Text)
 */
public class ClrSysRefTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final String REGEX = "[A-Za-z0-9]{1,35}";
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public ClrSysRefTag() {
        super(
            "ClrSysRef",
            "Clearing System Reference",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtId/ClrSysRef",
            "Unique reference, as assigned by a clearing system, to unambiguously identify the instruction.",
            "Identification of the Reconciliation Window within which this transaction is processed. The identification is supplied by RTP and must not be submitted by the Debtor FI.",
            "<ClrSysRef>",
            "[0..1]",
            "Max35Text",
            LENGTH,
            REGEX,
            Arrays.asList(
                "The identification is supplied by RTP and must not be submitted by the Debtor FI."
            ),
            new HashMap<String, String>() {{
                put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if XML parsing error occurs.");
            }},
            Collections.emptyList(),
            "1",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a unique alphanumeric reference
        // Format: RTP-{timestamp}-{random}
        String timestamp = String.valueOf(System.currentTimeMillis() % 1000000); // 6 digits
        String randomPart = generateRandomAlphaNumeric(8);
        String generatedRef = "RTP-" + timestamp + "-" + randomPart;
        
        // Ensure it fits within 35 characters
        if (generatedRef.length() > LENGTH) {
            return generatedRef.substring(0, LENGTH);
        }
        
        return generatedRef;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            // ClrSysRef is optional, so null/empty is valid
            return ValidationResult.valid();
        }
        
        // Check length
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check format using regex
        return value.matches(REGEX) ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    private String generateRandomAlphaNumeric(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }
}
