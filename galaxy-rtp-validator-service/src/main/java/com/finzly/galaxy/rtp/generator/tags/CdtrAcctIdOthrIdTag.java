package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Identification (Id) tag within the Creditor Account Other Identification.
 * Identification assigned by an institution.
 */
public class CdtrAcctIdOthrIdTag extends Tag {

    private static final int LENGTH = 34;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 -";
    private static final Random random = new Random();

    public CdtrAcctIdOthrIdTag() {
        super(
            "CdtrAcctIdOthrId",
            "Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/CdtrAcct/Id/Othr/Id",
            "Identification assigned by an institution.",
            "Identification of the account, this value may be a token account number. Identification is limited to 34 characters which may be alphanumeric (A-Z, a-z, 0-9), and include space and hyphen/minus (-). Note that Identification cannot start or end with a space or minus, and consecutive spaces or minuses are not allowed.", // Product Usage
            "<Id>",
            "[1..1]",
            "Alphanumeric with spaces and hyphens up to 34 characters",
            LENGTH,
            "^(?![- ])(?!.*  )(?!.*--)[a-zA-Z0-9 -]{1," + LENGTH + "}(?<![- ])$", // Regex: no leading/trailing space/hyphen, no consecutive space/hyphen
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Arrays.asList(
                "When local instrument is set to Zelle, the Receiving Participant will obtain the Recipient Payment Profile ID from the RTP Creditor Account field.",
                "Identification cannot start or end with a space or minus.",
                "Consecutive spaces or minuses are not allowed."
            ), // Notes
            "12000194212199000", // Example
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
        return ValidationResult.valid();
    }
}
