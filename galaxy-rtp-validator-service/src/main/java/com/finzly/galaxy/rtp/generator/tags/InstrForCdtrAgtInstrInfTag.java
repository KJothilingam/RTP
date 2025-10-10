package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;
import java.util.Random;

/**
 * Represents the Instruction Information (InstrInf) tag within the Instruction For Creditor Agent.
 * Further information complementing the coded instruction or instruction to the creditor's agent that is bilaterally agreed or specific to a user community.
 */
public class InstrForCdtrAgtInstrInfTag extends Tag {

    private static final int LENGTH = 140;
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    private static final Random random = new Random();

    public InstrForCdtrAgtInstrInfTag() {
        super(
            "InstrForCdtrAgtInstrInf",
            "Instruction Information",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstrForCdtrAgt/InstrInf",
            "Further information complementing the coded instruction or instruction to the creditor's agent that is bilaterally agreed or specific to a user community.",
            "Information about the necessary data. For code 'TOKN': Creditor FI will always receive the real account number in the account ID field, and receive the Creditor's token used in the transaction in this field if a token was used for the Creditor's account in the transaction. For code 'VLTK': Supports the optional additional validation methods in conjunction with the token, e.g., B2B cypher, device ID, cryptograms, etc. Or, in the case of IXB may be a token related to Foreign Exchange and Currency information. This information will be used up to 3 times. For code 'PRTK': Debtor FI requests the Debtor Account ID be tokenized. When used, Instruction Information (InstrInf) will be populated with 'PRTK' to indicate that the Debtor Account ID is a token. Note, the Debtor's account number in the clear will not be present in the Credit Transfer. For codes 'TKCM' to 'TKXP': the description of the code has to be provided (see details under Note).", // Product Usage
            "<InstrInf>",
            "[1..1]",
            "Max 140 alphanumeric characters",
            LENGTH,
            "[a-zA-Z0-9 ]{1," + LENGTH + "}", // Regex for alphanumeric and spaces
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("The following fixed texts are used for codes: TKXP: 'Token found but with expired status.' TKCM: 'Token found with counterparty mismatch.'"), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random alphanumeric string for demonstration
        int actualLength = random.nextInt(LENGTH) + 1; // Length between 1 and 140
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
