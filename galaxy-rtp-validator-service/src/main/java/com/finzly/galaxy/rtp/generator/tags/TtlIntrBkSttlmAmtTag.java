package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Total Interbank Settlement Amount (TtlIntrBkSttlmAmt) tag.
 * Contains amount with currency validation.
 * Frac Digits: 2, Total Digits: 18
 */
public class TtlIntrBkSttlmAmtTag extends Tag {
    
    private static final int FRAC_DIGITS = 2;
    private static final int TOTAL_DIGITS = 18;
    private static final String CURRENCY_CODE = "USD";
    private static final Random random = new Random();

    public TtlIntrBkSttlmAmtTag() {
        super(
            "TtlIntrBkSttlmAmt",
            "Total Interbank Settlement Amount",
            "FITOFICstmrCdtTrf/GrpHdr/TtlIntrBkSttlmAmt",
            "Total amount of money moved between the instructing agent and the instructed agent.",
            "The total amount that the Debtor FI will be obligated to pay the Creditor FI upon the Creditor FI's acceptance of the payment instructed by the Credit Transfer (pacs.008) message.",
            "<TtlIntrBkSttlmAmt>",
            "[1..1]",
            "Decimal with 2 fractional digits",
            TOTAL_DIGITS,
            null,
            Arrays.asList(
                "Currency must be a currency that is supported by RTP.",
                "Total Interbank Settlement Amount is equal to Interbank Settlement Amount."
            ),
            createRejectionReasons(),
            Arrays.asList(
                "The maximum decimal digits allowed are two."
            ),
            "525.25",
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createRejectionReasons() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if: " +
                "The value of the request is less than or equal to zero, " +
                "The value is greater than supported by the ISO definition for the maximum number of digits, " +
                "The currency code is not valid, " +
                "The number of decimal digits is greater than the specified number of digits as defined by the ISO4217 definition");
        reasons.put("AM12", "Total Interbank Settlement Amount is not equal to Interbank Settlement Amount.");
        return reasons;
    }

    @Override
    public String generateValue() {
        // Generate a random amount between 1.00 and 999999999999999.99
        // Maximum integer part = TOTAL_DIGITS - FRAC_DIGITS = 16 digits
        long maxIntegerPart = (long) Math.pow(10, TOTAL_DIGITS - FRAC_DIGITS) - 1;
        long integerPart = 1 + (long) (random.nextDouble() * (maxIntegerPart - 1));
        
        // Generate fractional part (0-99)
        int fractionalPart = random.nextInt(100);
        
        BigDecimal amount = new BigDecimal(integerPart + "." + String.format("%02d", fractionalPart));
        return amount.setScale(FRAC_DIGITS, RoundingMode.HALF_UP).toPlainString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        try {
            BigDecimal amount = new BigDecimal(value);
            
            // Check if positive
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                return ValidationResult.invalid("Validation failed");
            }
            
            // Check fractional digits
            int scale = amount.scale();
            if (scale > FRAC_DIGITS) {
                return ValidationResult.invalid("Validation failed");
            }
            
            // Check total digits
            String plainString = amount.toPlainString();
            String[] parts = plainString.split("\\.");
            int integerDigits = parts[0].length();
            int fractionalDigits = parts.length > 1 ? parts[1].length() : 0;
            
            if (integerDigits + fractionalDigits > TOTAL_DIGITS) {
                return ValidationResult.invalid("Validation failed");
            }
            
            return ValidationResult.valid();
            
        } catch (NumberFormatException e) {
            return ValidationResult.invalid("Validation failed");
        }
    }

    public int getFracDigits() {
        return FRAC_DIGITS;
    }

    public int getTotalDigits() {
        return TOTAL_DIGITS;
    }

    public String getCurrencyCode() {
        return CURRENCY_CODE;
    }
}
