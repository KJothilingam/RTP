package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Local Instrument Proprietary (LclInstrm/Prtry) tag.
 * Proprietary information related to the local instrument.
 * Length: 35 characters
 */
public class LclInstrmPrtryTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final String REGEX = "[A-Za-z0-9]{1,35}";
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public LclInstrmPrtryTag() {
        super(
            "LclInstrmPrtry",
            "Local Instrument Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf/LclInstrm/Prtry",
            "Proprietary information related to the local instrument.",
            "Contains proprietary details about the local instrument used for the transaction.",
            "<Prtry>",
            "[1..1]",
            "Max35Text",
            LENGTH,
            REGEX,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a unique alphanumeric reference for local instrument
        // Format: LCL-{timestamp}-{random}
        String timestamp = String.valueOf(System.currentTimeMillis() % 1000000); // 6 digits
        String randomPart = generateRandomAlphaNumeric(8);
        String generatedRef = "LCL-" + timestamp + "-" + randomPart;
        
        // Ensure it fits within 35 characters
        if (generatedRef.length() > LENGTH) {
            return generatedRef.substring(0, LENGTH);
        }
        
        return generatedRef;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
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
