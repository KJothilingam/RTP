package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents the Postal Address (PstlAdr) tag within the Debtor.
 * Information that locates and identifies a specific address.
 */
public class DbtrPstlAdrTag extends Tag {

    public DbtrPstlAdrTag() {
        super(
            "DbtrPstlAdr", // tagName
            "Postal Address", // name
            "FITOFICstmrCdtTrf/CdtTrfTxInf/Dbtr/PstlAdr", // xpath
            "Information that locates and identifies a specific address, as defined by postal services.", // isoDescription
            null, // productUsage (not explicitly stated as a usage, but as a rule condition)
            "<PstlAdr>", // xmlTag
            "[0..1]", // occurrence
            null, // format (container tag)
            null, // length (container tag)
            null, // regex (container tag)
            Arrays.asList(
                "Only structured Address possible plus one Address Line available. If Postal Address is included, Street Name, Post Code, Town Name, Country Subdivision, and Country are required.",
                "When using 'Postal Address' for Local Instruments of \"OLO\", or \"INDIRECT DOMESTIC\", or \"IXB\", a Message Sending Participant must populate the following fields: 'Street Name', 'Post Code' or 'Town Name' with the relevant address information associated with the Message Receiver. Other mandatory fields may be populated with the relevant address information associated with the Message Receiver or \"NOREF\" if such information is unavailable. 'Country Code' must be populated with the correct code."
            ), // rules
            Collections.emptyMap(), // reasonCodes (none explicitly given)
            Collections.emptyList(), // notes (none explicitly given)
            null, // example (none explicitly given)
            Collections.emptyMap(), // permittedCodes (none explicitly given)
            null, // contextualInfo (none explicitly given)
            null  // furtherInfoReference (none explicitly given)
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
        // The rules imply that if this tag is present (value is not null/empty),
        // its mandatory children (Street Name, Post Code, Town Name, Country Subdivision, and Country)
        // must also be present and valid. This specific validation would be handled by the
        // message generator/validator when assembling the XML, checking for the presence
        // and validity of child tags.
        return ValidationResult.valid();
    }
}
