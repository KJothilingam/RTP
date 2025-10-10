package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Instruction For Creditor Agent (InstrForCdtrAgt) tag.
 * Further information related to the processing of the payment instruction, provided by the initiating party, and intended for the creditor agent.
 */
public class InstrForCdtrAgtTag extends Tag {

    public InstrForCdtrAgtTag() {
        super(
            "InstrForCdtrAgt",
            "Instruction For Creditor Agent",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InstrForCdtrAgt",
            "Further information related to the processing of the payment instruction, provided by the initiating party, and intended for the creditor agent.",
            "The Instruction for Creditor Agent is used to inform the Creditor FI about the usage of tokenized account information. Refer to implementation documentation for more details.", // Product Usage
            "<InstrForCdtrAgt>",
            "[0..5]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.emptyList(), // Rules
            Collections.emptyMap(), // Reason Codes
            Collections.singletonList("The code VLTK can be used up to 3 times to allow all the validation data to be provided."), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            null, // Contextual Info
            null  // Further Info Reference
        );
    }

    @Override
    public String generateValue() {
        // As a container tag, it does not generate a direct value.
        // Its children will generate values.
        return "";
    }

    @Override
    public ValidationResult validate(String value) {
        // As an optional container tag, its absence is valid.
        // If present, validation typically involves validating its children.
        return ValidationResult.valid();
    }
}
