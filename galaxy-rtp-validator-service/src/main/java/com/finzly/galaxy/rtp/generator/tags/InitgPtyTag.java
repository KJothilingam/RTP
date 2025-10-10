package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents the Initiating Party (InitgPty) tag.
 * Party that initiates the payment.
 */
public class InitgPtyTag extends Tag {

    public InitgPtyTag() {
        super(
            "InitgPty",
            "Initiating Party",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/InitgPty",
            "Party that initiates the payment.",
            "This can be either the debtor or a party that initiates the credit transfer on behalf of the debtor.",
            "<InitgPty>",
            "[0..1]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Arrays.asList("If Local Instrument = ZELLE this element must be present."),
            createReasonCodes(),
            Collections.emptyList(), // Notes
            null, // Example
            Collections.emptyMap(), // Permitted Codes
            "Used to provide Message sender identifications for a specific scheme (i.e., Zelle) or for a specific use case. Refer to implementation documentation for more detail.",
            null  // Further Info Reference
        );
    }

    private static Map<String, String> createReasonCodes() {
        Map<String, String> reasons = new HashMap<>();
        reasons.put("9914", "Reject with Message Status Report (pacs.002) if Local instrument = ZELLE and element is not present (reason code '9914')");
        return reasons;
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
        // Simulate conditional validation based on a hypothetical "Local Instrument" context
        String localInstrument = "ZELLE"; // This would come from the message context
        if (Arrays.asList("ZELLE").contains(localInstrument) && (value == null || value.isEmpty())) {
            return ValidationResult.invalid(this.getReasonCodes().get("9914"), "9914");
        }
        return ValidationResult.valid();
    }
}
