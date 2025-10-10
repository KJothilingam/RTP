package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Represents the BICFI tag within the Debtor Agent Financial Institution Identification.
 * Code allocated to a financial institution by the ISO 9362 Registration Authority as described in ISO 9362: 2014 - "Banking - Banking telecommunication messages - Business identifier code (BIC)".
 */
public class DbtrAgtFinInstnIdBICFITag extends Tag {

    private static final int LENGTH = 11;
    private static final String BIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public DbtrAgtFinInstnIdBICFITag() {
        super(
            "DbtrAgtFinInstnIdBICFI",
            "BICFI",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAgt/FinInstnId/BICFI",
            "Code allocated to a financial institution by the ISO 9362 Registration Authority as described in ISO 9362: 2014 - \"Banking - Banking telecommunication messages - Business identifier code (BIC)\".",
            "Identification of the FI of the Debtor at its correspondent bank. This should only be used when local instrument is \"OLO\" or \"IXB\". Notwithstanding the ISO term 'agent' this entity is a financial institution and not an agent of the Debtor and may not be an RTP Participant.", // Product Usage
            "<BICFI>",
            "[0..1]",
            "Alphanumeric",
            LENGTH,
            "[A-Z0-9]{4,4}[A-Z]{2,2}[A-Z0-9]{2,2}([A-Z0-9]{3,3}){0,1}", // Regex for BIC format
            Arrays.asList(
                "Valid BICs for financial institutions are registered by the ISO 9362 Registration Authority in the BIC directory, and consist of eight (8) or eleven (11) contiguous characters.",
                "BICFI is only allowed when Local Instrument is \"OLO\" or \"IXB\"."
            ), // Rules
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if BICFI is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\"."), // Reason Codes
            Collections.emptyList(), // Notes
            "CHASUS33", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random BIC-like string for demonstration
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(BIC_CHARS.charAt(random.nextInt(BIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.valid(); // Optional field
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("BICFI format is invalid. Must be 8 or 11 characters: 4 alphanumeric (institution) + 2 letters (country) + 2 alphanumeric (location) + optional 3 alphanumeric (branch).", "RTP-003");
        }
        return ValidationResult.valid();
    }
}
