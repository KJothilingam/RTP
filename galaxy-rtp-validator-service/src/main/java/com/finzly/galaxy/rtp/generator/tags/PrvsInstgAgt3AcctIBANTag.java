package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Represents the International Bank Account Number (IBAN) tag within PrvsInstgAgt3Acct.
 * Identifier used internationally by financial institutions to uniquely identify the account of a customer.
 * Conforms to ISO 13616 standard.
 */
public class PrvsInstgAgt3AcctIBANTag extends Tag {
    
    private static final int LENGTH = 34;
    private static final String REGEX = "[A-Z]{2,2}[0-9]{2,2}[a-zA-Z0-9]{1,30}";
    private static final Random random = new Random();
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String ALPHA_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMERIC_CHARS = "0123456789";

    public PrvsInstgAgt3AcctIBANTag() {
        super(
            "PrvsInstgAgt3AcctIBAN",
            "International Bank Account Number",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt3Acct/Id/IBAN",
            "International Bank Account Number (IBAN) - identifier used internationally by financial institutions to uniquely identify the account of a customer. Further specifications of the format and content of the IBAN can be found in the standard ISO 13616 \"Banking and related financial services - International Bank Account Number (IBAN)\" version 1997-10-01, or later revisions.",
            null, // Product Usage not specified in image
            "<IBAN>",
            "[1..1]",
            null,
            LENGTH,
            REGEX,
            Arrays.asList(
                "A valid IBAN consists of all three of the following components: Country Code, check digits and BBAN.",
                "IBAN is only allowed when Local Instrument is \"OLO\" or \"IXB\"."
            ),
            createReasonCodes(),
            Collections.emptyList(),
            "AT611904300234573201",
            Collections.emptyMap(),
            null,
            null
        );
    }

    private static Map<String, String> createReasonCodes() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if IBAN is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\".");
        return reasons;
    }

    @Override
    public String generateValue() {
        // Generate a plausible, but not necessarily mathematically valid, IBAN for demonstration.
        // Real IBAN generation involves country-specific BBAN formats and checksum calculation.
        String countryCode = generateRandomString(ALPHA_CHARS, 2); // 2 uppercase letters
        String checkDigits = generateRandomString(NUMERIC_CHARS, 2); // 2 digits
        String bban = generateRandomString(ALPHANUMERIC_CHARS, random.nextInt(20) + 10); // 10-30 alphanumeric

        String generatedIBAN = countryCode + checkDigits + bban;

        // Ensure it fits within LENGTH, truncate if necessary
        if (generatedIBAN.length() > LENGTH) {
            generatedIBAN = generatedIBAN.substring(0, LENGTH);
        }

        return generatedIBAN;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        if (!Pattern.matches(REGEX, value)) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // TODO: For full compliance, implement ISO 13616 validation (country-specific format, checksum).
        // This is a complex validation that would typically involve an external library or a comprehensive lookup table.
        return ValidationResult.valid();
    }

    private String generateRandomString(String characters, int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            builder.append(characters.charAt(random.nextInt(characters.length())));
        }
        return builder.toString();
    }
}
