package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within the Creditor Agent Account Other identification.
 * Identification assigned by an institution.
 */
public class CdtrAgtAcctIdOthrIdTag extends Tag {

    private static final int LENGTH = 34;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 -";
    private static final Random random = new Random();

    public CdtrAgtAcctIdOthrIdTag() {
        super(
            "CdtrAgtAcctIdOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAgtAcct/Id/Othr/Id",
            "Identification assigned by an institution.",
            null, // Product Usage not specified
            "<Id>",
            "[1..1]",
            "Max 34 alphanumeric characters with spaces and hyphens",
            LENGTH,
            "[a-zA-Z0-9 -]{1," + LENGTH + "}", // Regex for alphanumeric, spaces, and hyphens
            Arrays.asList(
                "Only allowed when Local Instrument is \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\".",
                "Debtor Agent Account Other Id or Creditor Agent Account Other Id is required when Local Instrument is \"INDIRECT DOMESTIC\".",
                "Debtor Agent Account Other Id or IBAN or a Creditor Agent Account Other Id or IBAN is required when there is a Local Instrument of \"OLO\" or \"IXB\"."
            ), // Rules
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if: -Creditor Agent Account is provided and Local Instrument is not \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\". -Local Instrument is \"INDIRECT DOMESTIC\" and there is no Debtor Agent Account Other ID or Creditor Agent Account Other ID. -Local Instrument is \"OLO\" or \"IXB\" and there is no Debtor Agent Account Other Id or IBAN or Creditor Agent Account Other ID or IBAN."), // Reason Codes
            Collections.emptyList(), // Notes
            "11000179512199000", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 34
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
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
        if (value.startsWith(" ") || value.startsWith("-") || value.endsWith(" ") || value.endsWith("-")) {
            return ValidationResult.invalid("Validation failed");
        }
        if (value.contains("  ") || value.contains("--")) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
