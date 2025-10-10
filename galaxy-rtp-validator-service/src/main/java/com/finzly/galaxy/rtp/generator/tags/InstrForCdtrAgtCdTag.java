package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Code (Cd) tag within the Instruction For Creditor Agent.
 * Coded information related to the processing of the payment instruction, provided by the initiating party, and intended for the creditor's agent.
 */
public class InstrForCdtrAgtCdTag extends Tag {

    private static final int LENGTH = 4;
    private static final String[] PERMITTED_CODES = {
        "PRTK", "TKCM", "TKSG", "TKSP", "TKVE", "TKXP", "TOKN", "VLTK"
    };
    private static final Random random = new Random();

    public InstrForCdtrAgtCdTag() {
        super(
            "InstrForCdtrAgtCd",
            "Code",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstrForCdtrAgt/Cd",
            "Coded information related to the processing of the payment instruction, provided by the initiating party, and intended for the creditor's agent.",
            "The codes 'PRTK', 'TOKN', and 'VLTK' are used to differentiate the information provided in the Instruction Information field. 'PRTK' indicates a payer token request, 'TOKN' used for 'Token Information', and 'VLTK' used for 'Validation Token'. Codes 'TKCM' to 'TKXP' are used for different Token control information that may be passed to the Creditor FI as additional information to impact its decision to accept or reject the transaction.", // Product Usage
            "<Cd>",
            "[1..1]",
            "4 character code",
            LENGTH,
            "[A-Z]{4,4}", // Regex for exactly 4 uppercase letters
            Collections.singletonList("Only specified valid codes (according code list) are expected."), // Rules
            new HashMap<String, String>() {{
                put("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) if Instruction Code is not valid.");
            }}, // Reason Codes
            Collections.emptyList(), // Notes
            "TOKN", // Example
            new HashMap<String, String>() {{
                put("PRTK", "SenderTokenRequested");
                put("TKCM", "Counterparty Mismatch");
                put("TKSG", "Single Use Token Already Used");
                put("TKSP", "Token Suspended Status");
                put("TKVE", "Token Value Limit Breach");
                put("TKXP", "Token Expired");
                put("TOKN", "Token Information");
                put("VLTK", "Token Validation Information or Foreign Exchange and Currency Information (IXB)");
            }}, // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // Generate a random permitted code for demonstration
        return PERMITTED_CODES[random.nextInt(PERMITTED_CODES.length)];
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
        if (!Arrays.asList(PERMITTED_CODES).contains(value)) {
            return ValidationResult.invalid("Validation failed");
        }
        return ValidationResult.valid();
    }
}
