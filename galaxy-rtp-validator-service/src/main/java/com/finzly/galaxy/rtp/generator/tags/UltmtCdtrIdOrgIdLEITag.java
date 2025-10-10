package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the LEI (Legal Entity Identifier) tag within the Ultimate Creditor Organisation Identification.
 * Legal entity identification as an alternate identification for a party.
 */
public class UltmtCdtrIdOrgIdLEITag extends Tag {

    private static final int LENGTH = 20;
    private static final String LEI_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public UltmtCdtrIdOrgIdLEITag() {
        super(
            "UltmtCdtrIdOrgIdLEI",
            "LEI",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/OrgId/LEI",
            "Legal entity identification as an alternate identification for a party.",
            "Optional legal entity identifier when the referenced party is not a consumer.", // Product Usage
            "<LEI>",
            "[0..1]",
            "Max 20 alphanumeric characters",
            LENGTH,
            "[A-Z0-9]{18,18}[0-9]{2,2}", // Regex for LEI format: 18 alphanumeric + 2 digits
            Collections.singletonList("The first 20 characters of Instruction Identification are validated for structural alignment in accordance with the format specification above."), // Rules
            new HashMap<String, String>() {{
                put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if AnyBIC is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\".");
            }}, // Reason Codes
            Collections.singletonList("LEI has to be present if Othr is not present under Id>>OrgId."), // Notes
            "54930084UKLVMY22DS16", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random LEI-like string for demonstration
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(LEI_CHARS.charAt(random.nextInt(LEI_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.valid(); // Optional field
        }
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
