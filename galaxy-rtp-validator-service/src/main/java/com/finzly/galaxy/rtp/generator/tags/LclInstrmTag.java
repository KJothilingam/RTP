package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Local Instrument (LclInstrm) tag.
 * User community specific instrument used to specify a local instrument,
 * local clearing option and/or further qualify the service or service level.
 */
public class LclInstrmTag extends Tag {

    public LclInstrmTag() {
        super(
            "LclInstrm",
            "Local Instrument",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/PmtTpInf/LclInstrm",
            "User community specific instrument.",
            "Identifies the origination condition of the instruction so as to allow the instructed agent to properly process the transaction. When sending a credit transfer as a return of funds, the Participant must use the Local Instrument of the original credit transfer for which funds are being returned.",
            "<LclInstrm>",
            "[1..1]",
            null,
            null,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.singletonList("Only element Proprietary is allowed."),
            null,
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // This is a container tag, so it doesn't have a direct value
        return null;
    }

    @Override
    public ValidationResult validate(String value) {
        // Container tags are validated by their structure and child elements
        return ValidationResult.valid();
    }
}
