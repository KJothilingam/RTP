package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Discount Applied Amount (DscntApldAmt) tag within the Referred Document Amount.
 * Amount specified for the referred document is the amount of discount to be applied to the amount due and payable to the creditor.
 */
public class DscntApldAmtTag extends Tag {

    public DscntApldAmtTag() {
        super(
            "DscntApldAmt",
            "Discount Applied Amount",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/RmtInf/Strd/RfrdDocAmt/DscntApldAmt",
            "Amount specified for the referred document is the amount of discount to be applied to the amount due and payable to the creditor.",
            "The element Referred Document Amount is used for the ability to show an additional amount, the usage of which is defined by the Proprietary Type code.", // Product Usage
            "<DscntApldAmt>",
            "[0..2]",
            null, // Format not specified for container
            null, // Length not specified for container
            null, // Regex not specified for container
            Collections.singletonList("If type code 'DSCT' is present the code 'FULL' must be also present."), // Rules
            Collections.singletonMap("9953", "Reject with code '9953' in Message Status Report (pacs.002) if code 'DSCT' is present without code 'FULL'."), // Reason Codes
            Collections.emptyList(), // Notes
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
