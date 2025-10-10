package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the Creation Date Time (CreDtTm) tag.
 * Format: YYYY-MM-DDThh:mm:ss
 * Must be within 1 calendar day of the system's date/time.
 * Date is required to be set to Eastern Time (ET).
 */
public class CreDtTmTag extends Tag {
    
    private static final String FORMAT = "YYYY-MM-DDThh:mm:ss";
    private static final int LENGTH = 19;
    private static final String REGEX = "\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}";
    private static final ZoneId EASTERN_TIME = ZoneId.of("America/New_York");

    public CreDtTmTag() {
        super(
            "CreDtTm",
            "Creation Date Time",
            "FITOFICstmrCdtTrf/GrpHdr/CreDtTm",
            "Date and time at which the message was created.",
            "This refers to the creation of the pacs.008 message itself, not when the customer request is initiated through a front-end channel, or the payment is assigned to a batch process, or any other activity that occurs prior to the creation of the pacs.008 message.",
            "<CreDtTm>",
            "[1..1]",
            FORMAT,
            LENGTH,
            REGEX,
            Arrays.asList(
                "Creation Date Time must be within 1 calendar day of the system's date/time."
            ),
            Collections.singletonMap("DT04", "Reject with code 'DT04' in pacs.002 for failing validation."),
            Arrays.asList(
                "The Creation Date Time is the creation of the pacs.008 message itself, not when the customer request is initiated through a front-end channel, or the payment is assigned to a batch process, or any other activity that occurs prior to the creation of the pacs.008 message.",
                "The date is required to be set to Eastern Time (ET)."
            ),
            "2017-11-12T10:05:00",
            Collections.emptyMap(),
            null,
            null
        );
    }

    @Override
    public String generateValue() {
        // Generate current time in Eastern Time
        LocalDateTime now = LocalDateTime.now(EASTERN_TIME);
        return now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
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
        
        // Parse and validate the datetime
        try {
            LocalDateTime dateTime = LocalDateTime.parse(value, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
            
            // Check if within 1 calendar day of current system time
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime oneDayAgo = now.minusDays(1);
            LocalDateTime oneDayFromNow = now.plusDays(1);
            
            return (!dateTime.isBefore(oneDayAgo) && !dateTime.isAfter(oneDayFromNow)) ? ValidationResult.valid() : ValidationResult.invalid("Date is not within acceptable range");
            
        } catch (Exception e) {
            return ValidationResult.invalid("Validation failed");
        }
    }
}
