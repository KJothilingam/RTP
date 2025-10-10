package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Represents the Currency (Ccy) tag within Interbank Settlement Amount.
 * Only USD is supported by RTP.
 * Format: 3 uppercase letters (ISO 4217)
 */
public class IntrBkSttlmAmtCcyTag extends Tag {
    
    private static final String REGEX = "[A-Z]{3,3}";
    private static final int LENGTH = 3;
    private static final String EXPECTED_VALUE = "USD";
    private static final Map<String, String> PERMITTED_CODES = Collections.singletonMap("USD", "US Dollar");

    public IntrBkSttlmAmtCcyTag() {
        super(
            "IntrBkSttlmAmtCcy",
            "Currency",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrBkSttlmAmt/Ccy",
            "A code allocated to a currency by a Maintenance Agency under an international identification scheme as described in the latest edition of the international standard ISO 4217 \"Codes for the representation of currencies and funds\".",
            "Currency must be a currency that is supported by RTP (US Dollar).",
            "<Ccy>",
            "[required]",
            "3 uppercase letters",
            LENGTH,
            REGEX,
            Collections.singletonList("Currency must be a currency that is supported by RTP (US Dollar)."),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if: - The currency code is not valid"),
            Collections.singletonList("RTP is only supporting USD and the maximum decimal digits allowed are two."),
            EXPECTED_VALUE,
            PERMITTED_CODES,
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        return EXPECTED_VALUE;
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
        
        // Check format using regex
        if (!Pattern.matches(REGEX, value)) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check if value is USD
        return EXPECTED_VALUE.equals(value) ? ValidationResult.valid() : ValidationResult.invalid("Validation failed");
    }
}
