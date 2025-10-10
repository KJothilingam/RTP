package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the IBAN (International Bank Account Number) tag within the Creditor Account Identification.
 */
public class CdtrAcctIdIBANTag extends Tag {

    private static final int LENGTH = 34;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public CdtrAcctIdIBANTag() {
        super(
            "CdtrAcctIdIBAN",
            "IBAN",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAcct/Id/IBAN",
            "International Bank Account Number (IBAN) - identifier used internationally by financial institutions to uniquely identify the account of a customer. Further specifications of the format and content of the IBAN can be found in the standard ISO 13616 \"Banking and related financial services - International Bank Account Number (IBAN)\" version 1997-10-01, or later revisions.",
            null, // Product Usage not specified
            "<IBAN>",
            "[1..1]", // Mandatory if chosen
            "2 letters + 2 digits + 1-30 alphanumeric (max 34 chars)",
            LENGTH,
            "[A-Z]{2,2}[0-9]{2,2}[a-zA-Z0-9]{1,30}", // Regex for IBAN format
            Arrays.asList(
                "A valid IBAN consists of all three of the following components: Country Code, check digits and BBAN.",
                "IBAN is only allowed when Local Instrument is \"OLO\" or \"IXB\"."
            ), // Rules
            new HashMap<String, String>() {{
                put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if IBAN is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\".");
            }}, // Reason Codes
            Collections.emptyList(), // Notes
            "AT611904300234573201", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random IBAN for demonstration
        StringBuilder sb = new StringBuilder();
        // Country Code (2 uppercase letters)
        sb.append("AT"); // Example country code
        // Check Digits (2 digits)
        sb.append(String.format("%02d", random.nextInt(100)));
        // BBAN (1 to 30 alphanumeric characters) - for simplicity, generate 20 alphanumeric
        for (int i = 0; i < 20; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Validation failed");
        }
        // Further validation for Local Instrument dependency would be done at a higher level
        return ValidationResult.valid();
    }
}
