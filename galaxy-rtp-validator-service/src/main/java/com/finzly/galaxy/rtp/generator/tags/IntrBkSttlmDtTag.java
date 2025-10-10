package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Interbank Settlement Date (IntrBkSttlmDt) tag.
 * Format: YYYY-MM-DD
 * Must be a valid reconciliation window date.
 */
public class IntrBkSttlmDtTag extends Tag {
    
    private static final String FORMAT = "YYYY-MM-DD";
    private static final int LENGTH = 10;
    private static final String REGEX = "\\d{4}-\\d{2}-\\d{2}";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public IntrBkSttlmDtTag() {
        super(
            "IntrBkSttlmDt",
            "Interbank Settlement Date",
            "FITOFICstmrCdtTrf/GrpHdr/IntrBkSttlmDt",
            "Date on which the amount of money ceases to be available to the agent that owes it and when the amount of money becomes available to the agent to which it is due.",
            "Date of the Reconciliation Window within which this transaction is processed and settled.",
            "<IntrBkSttlmDt>",
            "[1..1]",
            FORMAT,
            LENGTH,
            REGEX,
            Arrays.asList(
                "Must be a valid reconciliation window date."
            ),
            Collections.singletonMap("650", "The RTP Network will reject with code '650' in Administration Advice message (admi.002) in case of invalid date structure"),
            Arrays.asList(
                "Interbank Settlement Date must be sent on all Credit Transfer messages sent by participants (as required according to ISO 20022 standards).",
                "However, if the provided date in the initial Credit Transfer request message from the Debtor FI is not identical to the actual Reconciliation Window date within the system, RTP will replace the date provided by the Debtor FI with the Reconciliation Window date within the system.",
                "In this scenario, the Debtor FI will be made aware of the system Reconciliation Window date when it is returned in the Message Status Report (pacs.002) sent in response to the Credit Transfer request (see TCH RTP Message Status Report - Index 3.289).",
                "To reconcile its transaction logs against RTP reports, the Debtor FI should always use the date provided by RTP in the Message Status Report as the date associated with the Reconciliation Window in which the transaction will be included in reports."
            ),
            "2017-11-12",
            Collections.emptyMap(),
            "If a message starts being processed at the end of a Reconciliation Window and during processing crosses into another Reconciliation Window, the date of the Reconciliation Window during which the process started will be used.",
            "See Section 7.1.5 for more information."
        );
    }

    @Override
    public String generateValue() {
        // Generate today's date as a default
        return LocalDate.now().format(DATE_FORMATTER);
    }

    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isEmpty()) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check length
        if (value.length() != LENGTH) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Check format using regex
        if (!value.matches(REGEX)) {
            return ValidationResult.invalid("Validation failed");
        }
        
        // Parse and validate the date
        try {
            LocalDate date = LocalDate.parse(value, DATE_FORMATTER);
            
            // Basic date validation (not in the past, not too far in the future)
            LocalDate today = LocalDate.now();
            LocalDate oneYearFromNow = today.plusYears(1);
            
            return (!date.isBefore(today.minusDays(1)) && !date.isAfter(oneYearFromNow)) ? ValidationResult.valid() : ValidationResult.invalid("Date is not within acceptable range");
            
        } catch (Exception e) {
            return ValidationResult.invalid("Validation failed");
        }
    }

    /**
     * Placeholder method to check if a date is a valid reconciliation window date.
     * In a real implementation, this would check against actual reconciliation windows.
     */
    public boolean isValidReconciliationWindowDate(String dateString) {
        // TODO: Implement actual reconciliation window validation
        // This would typically involve:
        // 1. Querying a service for active reconciliation windows
        // 2. Checking if the provided date falls within an active window
        // 3. Considering business days, holidays, etc.
        
        // For now, return true for any valid date format
        return validate(dateString).isValid();
    }
}
