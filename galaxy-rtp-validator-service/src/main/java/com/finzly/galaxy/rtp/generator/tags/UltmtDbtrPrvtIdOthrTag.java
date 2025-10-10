package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.util.Collections;

/**
 * Represents the Other (Othr) tag within UltmtDbtrPrvtId.
 * Container for unique identification of a person using an identification scheme.
 */
public class UltmtDbtrPrvtIdOthrTag extends Tag {

    public UltmtDbtrPrvtIdOthrTag() {
        super(
            "UltmtDbtrPrvtIdOthr",
            "Other",
            "FITOFICstmrCdtTrf/CdtTrfTxInf/UltmtDbtr/Id/PrvtId/Othr",
            "Unique identification of a person, as assigned by an institution, using an identification scheme.",
            "In the case of a Consumer/Person Ultimate Debtor, the first two instances of Identification may be populated to carry over the Sender of the Credit Transfer when Receiving an RTP Credit Transfer from a party outside the RTP network.",
            "<Othr>",
            "[0..5]",
            null,
            null,
            null,
            Collections.emptyList(),
            Collections.emptyMap(),
            Collections.emptyList(),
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
