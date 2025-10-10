package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Currency (Ccy) tag.
 * Only USD is supported by RTP.
 * Format: 3 uppercase letters (ISO 4217)
 */
public class CcyTag extends Tag {
    
    private static final String REGEX = "[A-Z]{3,3}";
    private static final int LENGTH = 3;
    private static final String SUPPORTED_CURRENCY = "USD";

    public CcyTag() {
        super(
            "Ccy",
            "Currency",
            "FITOFICstmrCdtTrf/GrpHdr/TtlIntrBkSttlmAmt/Ccy",
            "A code allocated to a currency by a Maintenance Agency under an international identification scheme as described in the latest edition of the international standard ISO 4217 \"Codes for the representation of currencies and funds\".",
            "Only Currency supported by RTP is US Dollar.",
            "<Ccy>",
            "[required]",
            "3 uppercase letters",
            LENGTH,
            REGEX,
            Arrays.asList(
                "Only Currency supported by RTP is US Dollar."
            ),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if: - The currency code is not valid"),
            Collections.emptyList(),
            SUPPORTED_CURRENCY,
            Collections.singletonMap("USD", "US Dollar"),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        return SUPPORTED_CURRENCY;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Currency code cannot be empty");
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Currency code must be exactly 3 characters");
        }
        
        // Check format (3 uppercase letters)
        if (!value.matches(REGEX)) {
            return ValidationResult.invalid("Currency code must be 3 uppercase letters");
        }
        
        // Check if supported currency
        return SUPPORTED_CURRENCY.equals(value) ? ValidationResult.valid() : ValidationResult.invalid("Unsupported currency: " + value);
    }
}
