package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;

/**
 * Represents the End To End Identification (EndToEndId) tag.
 * Unique identification assigned by the initiating party to unambiguously identify the transaction.
 * Passed on, unchanged, throughout the entire end-to-end chain.
 */
public class EndToEndIdTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final String REGEX = "[A-Za-z0-9\\-_]{1,35}";
    private static final String NOREF_VALUE = "NOREF";

    public EndToEndIdTag() {
        super(
            "EndToEndId",
            "End To End Identification",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtId/EndToEndId",
            "Unique identification, as assigned by the initiating party, to unambiguously identify the transaction. This identification is passed on, unchanged, throughout the entire end-to-end chain.",
            "The identifier assigned by the initiating party (i.e. the person or organisation submitting the payment instruction), to uniquely identify the transaction. This is the customer reference assigned to the transaction. The E2E identification must be passed on throughout the entire payment chain without being changed.",
            "<EndToEndId>",
            "[1..1]",
            "Max35Text",
            LENGTH,
            REGEX,
            Collections.emptyList(),
            Collections.emptyMap(),
            Arrays.asList(
                "The end-to-end identification can be used by the end users for reconciliation or to link tasks relating to the transaction. It can be included in several messages related to the transaction.",
                "In case there are technical limitations to pass on multiple references, the end-to-end identification must be passed on throughout the entire end-to-end chain.",
                "If the user does not provide a reference number for a payment, TCH recommends the use of 'NOREF' within the End To End ID field."
            ),
            "E2E-Ref001",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate a unique end-to-end ID
        // Format: E2E-{timestamp}-{random}
        String timestamp = String.valueOf(System.currentTimeMillis());
        String randomPart = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String generatedId = "E2E-" + timestamp + "-" + randomPart;
        
        // Ensure it fits within 35 characters
        if (generatedId.length() > LENGTH) {
            return generatedId.substring(0, LENGTH);
        }
        
        return generatedId;
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() > LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check format using regex
        return value.matches(REGEX) ? ValidationResult.valid() : ValidationResult.invalid("Pattern validation failed");
    }

    /**
     * Generate a NOREF value as recommended by TCH when no reference is provided.
     * @return NOREF value
     */
    public String generateNOREFValue() {
        return NOREF_VALUE;
    }
}
