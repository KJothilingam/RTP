package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * Represents the Category Purpose Proprietary (CtgyPurp/Prtry) tag.
 * Category purpose, in a proprietary form.
 * Identifies the Debtor/Sender as either a business or consumer customer.
 */
public class CtgyPurpPrtryTag extends Tag {
    
    private static final int LENGTH = 35;
    private static final String REGEX = "(BUSINESS|CONSUMER)";
    private static final Random random = new Random();
    private static final String[] PERMITTED_VALUES = {"BUSINESS", "CONSUMER"};

    public CtgyPurpPrtryTag() {
        super(
            "CtgyPurpPrtry",
            "Category Purpose Proprietary",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf/CtgyPurp/Prtry",
            "Category purpose, in a proprietary form.",
            "Identifies the Debtor/Sender as either a business or consumer customer of the Debtor FI.",
            "<Prtry>",
            "[1..1]",
            "Max35Text",
            LENGTH,
            REGEX,
            Collections.emptyList(),
            Collections.emptyMap(),
            Arrays.asList(
                "This field will assist Member FIs in identifying whether the sender of the message is a consumer or business.",
                "Note, intermediated transactions that are part of an end-to-end flow that involves a payer that is not the RTP Sender and/or a payee that is not the RTP Receiver, must carry the entity type of the Sender."
            ),
            "CONSUMER",
            new HashMap<String, String>() {{
                put("BUSINESS", "Business initiated Request for Payment");
                put("CONSUMER", "Consumer initiated Request for Payment");
            }},
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Randomly select between BUSINESS and CONSUMER
        return PERMITTED_VALUES[random.nextInt(PERMITTED_VALUES.length)];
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
        
        // Check if value is one of the permitted values
        return Arrays.asList(PERMITTED_VALUES).contains(value) ? ValidationResult.valid() : ValidationResult.invalid("Value not in permitted list");
    }
}
