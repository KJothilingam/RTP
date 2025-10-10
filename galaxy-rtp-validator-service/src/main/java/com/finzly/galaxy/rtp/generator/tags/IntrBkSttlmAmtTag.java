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
 * Represents the Interbank Settlement Amount (IntrBkSttlmAmt) tag.
 * Amount of money moved between the instructing agent and the instructed agent.
 * Frac Digits: 2, Total Digits: 18
 */
public class IntrBkSttlmAmtTag extends Tag {
    
    private static final int FRAC_DIGITS = 2;
    private static final int TOTAL_DIGITS = 18;
    private static final Random random = new Random();

    public IntrBkSttlmAmtTag() {
        super(
            "IntrBkSttlmAmt",
            "Interbank Settlement Amount",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/IntrBkSttlmAmt",
            "Amount of money moved between the instructing agent and the instructed agent.",
            "The total amount that the Debtor FI will be obligated to pay the Creditor FI upon the Creditor FI's acceptance of the payment instructed by the Credit Transfer (pacs.008) message.",
            "<IntrBkSttlmAmt>",
            "[1..1]",
            "Decimal with 2 fractional digits, total 18 digits",
            TOTAL_DIGITS,
            null,
            Arrays.asList(
                "Transaction is validated against: Global Transaction Limit (SITL)",
                "Transaction is validated against: Payment Type Limit (STL)",
                "Transaction is validated against: Net Position to ensure the transaction amount will not cause the Prefunded Balance to be exceeded",
                "Total Interbank Settlement Amount must be equal to Interbank Settlement Amount (Index 1.6)"
            ),
            createRejectionReasons(),
            Collections.emptyList(),
            "12345.67",
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createRejectionReasons() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("AM02", "Reject with code 'AM02' if Global Transaction Limit breach (SITL)");
        reasons.put("AM13", "Reject with code 'AM13' if Payment Type Limit breach (STL)");
        reasons.put("AM04", "Reject with code 'AM04' if Net Position breaches Prefunded Balance");
        reasons.put("AM12", "Reject with code 'AM12' if Interbank Settlement Amount does not equal Total Interbank Settlement Amount (Index 1.6)");
        reasons.put("650", "In case for structural validation failure, the RTP Network will reject with code '650' in Administration Advice message");
        return reasons;
    }

    @Override
    public String generateValue() {
        int maxIntegerDigits = TOTAL_DIGITS - FRAC_DIGITS;
        long integerPart = 0;
        long maxIntVal = (long) Math.pow(10, Math.min(maxIntegerDigits, 15)) - 1;
        if (maxIntVal > 0) {
            integerPart = 1 + (long)(random.nextDouble() * (maxIntVal - 1));
        } else {
            integerPart = 1;
        }

        int fractionalPart = random.nextInt((int) Math.pow(10, FRAC_DIGITS));
        String fractionalPartStr = String.format("%0" + FRAC_DIGITS + "d", fractionalPart);

        BigDecimal generatedValue = new BigDecimal(integerPart + "." + fractionalPartStr);
        return generatedValue.setScale(FRAC_DIGITS, RoundingMode.HALF_UP).toPlainString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }

        BigDecimal amount;
        try {
            amount = new BigDecimal(value);
        } catch (NumberFormatException e) {
            return ValidationResult.invalid("Validation failed");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return ValidationResult.invalid("Validation failed");
        }

        String[] parts = value.split("\\.");
        String integerPartStr = parts[0];
        String fractionalPartStr = (parts.length > 1) ? parts[1] : "";

        int integerPartLength = integerPartStr.length();
        int fractionalPartLength = fractionalPartStr.length();

        if (integerPartLength + fractionalPartLength > TOTAL_DIGITS) {
            return ValidationResult.invalid("Validation failed");
        }

        if (fractionalPartLength > FRAC_DIGITS) {
            return ValidationResult.invalid("Validation failed");
        }

        return ValidationResult.valid();
    }
}
