package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Represents the IBAN tag within the Creditor Agent Account Identification.
 * International Bank Account Number (IBAN) - identifier used internationally by financial institutions to uniquely identify the account of a customer.
 */
public class CdtrAgtAcctIdIBANTag extends Tag {

    private static final int LENGTH = 34;
    private static final String IBAN_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public CdtrAgtAcctIdIBANTag() {
        super(
            "CdtrAgtAcctIdIBAN",
            "IBAN",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAgtAcct/Id/IBAN",
            "International Bank Account Number (IBAN) - identifier used internationally by financial institutions to uniquely identify the account of a customer. Further specifications of the format and content of the IBAN can be found in the standard ISO 13616 \"Banking and related financial services - International Bank Account Number (IBAN)\" version 1997-10-01, or later revisions.",
            null, // Product Usage not specified
            "<IBAN>",
            "[1..1]",
            "Max 34 alphanumeric characters",
            LENGTH,
            "[A-Z]{2,2}[0-9]{2,2}[a-zA-Z0-9]{1,30}", // Regex for IBAN format
            Arrays.asList(
                "A valid IBAN consists of all three of the following components: Country Code, check digits and BBAN.",
                "IBAN is only allowed when Local Instrument is \"OLO\" or \"IXB\".",
                "A Debtor Agent Account Other Id or IBAN or a Creditor Agent Account Other Id or IBAN is required when there is a Local Instrument of \"OLO\" or \"IXB\"."
            ), // Rules
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if: -IBAN is used and Local Instrument is \"INTERMEDIARY\", or \"INDIRECT DOMESTIC\", or \"STANDARD\", or \"ZELLE\". -Local Instrument is \"OLO\" or \"IXB\" and there is no Debtor Agent Account Other Id or IBAN or Creditor Agent Account Other Id or IBAN."), // Reason Codes
            Collections.emptyList(), // Notes
            "AT611904300234573201", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random IBAN-like string for demonstration
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(IBAN_CHARS.charAt(random.nextInt(IBAN_CHARS.length())));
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
            return ValidationResult.invalid("IBAN format is invalid. Must start with 2 letters (country code), followed by 2 digits (check digits), then 1-30 alphanumeric characters (BBAN).", "RTP-003");
        }
        return ValidationResult.valid();
    }
}
