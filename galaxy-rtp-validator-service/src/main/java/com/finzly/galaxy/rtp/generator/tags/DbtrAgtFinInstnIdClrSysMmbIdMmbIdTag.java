package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Member Identification (MmbId) tag within the Debtor Agent Clearing System Member Identification.
 * Identification of a member of a clearing system.
 */
public class DbtrAgtFinInstnIdClrSysMmbIdMmbIdTag extends Tag {

    private static final int LENGTH = 9;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random random = new Random();

    public DbtrAgtFinInstnIdClrSysMmbIdMmbIdTag() {
        super(
            "DbtrAgtFinInstnIdClrSysMmbIdMmbId",
            "Member Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/DbtrAgt/FinInstnId/ClrSysMmbId/MmbId",
            "Identification of a member of a clearing system.",
            "For Standard, Zelle and Intermediary, Routing and Transit Number that belongs to the Debtor FI. This may also be a token routing number, when a token is present for the Debtor. For Local Instrument of \"OLO\", and \"INDIRECT DOMESTIC\", Routing and Transit Number identifies the Debtor FI that may or may not be an RTP Participant.", // Product Usage
            "<MmbId>",
            "[1..1]",
            "9 character Routing and Transit Number (alphabetic characters may be present)",
            LENGTH,
            "[a-zA-Z0-9]{9,9}", // Regex for exactly 9 alphanumeric characters
            Arrays.asList(
                "Member Identification must be valid 9 character Routing and Transit Number. Note, this value may include alphabetic characters. This routing and transit number will also be used by the Receiving FI for routing purposes when creating any subsequent non-payment messages (e.g., Request for Return of Funds)."
            ), // Rules
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if Routing and Transit number is not included in the RTP routing database and Local Instrument is \"STANDARD\", or \"ZELLE\", or \"INTERMEDIARY\"."), // Reason Codes
            Collections.emptyList(), // Notes
            "021200201", // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random 9-character alphanumeric string for demonstration
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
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
