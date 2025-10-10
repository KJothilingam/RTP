package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Proprietary (Prtry) tag within the Ultimate Creditor Private Identification Other Scheme Name.
 * Name of the identification scheme, in a free text form.
 */
public class UltmtCdtrIdPrvtIdOthrSchmeNmPrtryTag extends Tag {

    private static final int LENGTH = 35;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public UltmtCdtrIdPrvtIdOthrSchmeNmPrtryTag() {
        super(
            "UltmtCdtrIdPrvtIdOthrSchmeNmPrtry",
            "Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtCdtr/Id/PrvtId/Othr/SchmeNm/Prtry",
            "Name of the identification scheme, in a free text form.",
            null, // Product Usage not specified
            "<Prtry>",
            "[1..1]",
            "Max 35 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.emptyList(), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 35
        StringBuilder sb = new StringBuilder(actualLength);
        for (int i = 0; i < actualLength; i++) {
            sb.append(ALPHANUMERIC_CHARS.charAt(random.nextInt(ALPHANUMERIC_CHARS.length())));
        }
        return sb.toString();
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Proprietary cannot be empty.", "RTP-Prtry-001");
        }
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Proprietary length exceeds " + LENGTH + " characters.", "RTP-Prtry-002");
        }
        if (!value.matches(this.getRegex())) {
            return ValidationResult.invalid("Proprietary contains invalid characters or format.", "RTP-Prtry-003");
        }
        return ValidationResult.valid();
    }
}
