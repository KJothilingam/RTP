package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.*;
import com.finzly.galaxy.rtp.model.Document;
import com.finzly.galaxy.rtp.util.XmlProcessor;
import com.finzly.galaxy.rtp.validator.ValidationResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Tag-based message generator for PACS.008 messages.
 * Uses individual tag classes to generate and validate message content.
 */
@Service
@Slf4j
public class TagBasedMessageGenerator {
    
    @Autowired
    private TagRegistry tagRegistry;
    
    @Autowired
    private XmlProcessor xmlProcessor;
    
    /**
     * Generate a single PACS.008 message using tag-based approach.
     * @param selectedTags Set of tag names to include in the message
     * @param messageIndex Index for generating unique values
     * @return Generated XML content
     */
    public String generateMessage(Set<String> selectedTags, int messageIndex) {
        log.info("Generating message {} with {} selected tags", messageIndex, selectedTags.size());
        
        try {
            // Create document structure
            Document document = createDocument(selectedTags, messageIndex);
            
            // Marshal to XML
            String xmlContent = xmlProcessor.marshalToXml(document);
            
            // Validate the generated XML
            if (validateGeneratedXml(xmlContent)) {
                log.info("Successfully generated and validated message {}", messageIndex);
                return xmlContent;
            } else {
                log.warn("Generated message {} failed validation", messageIndex);
                return null;
            }
            
        } catch (Exception e) {
            log.error("Error generating message {}: {}", messageIndex, e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Generate multiple PACS.008 messages.
     * @param selectedTags Set of tag names to include
     * @param numberOfMessages Number of messages to generate
     * @return List of generated XML contents
     */
    public List<String> generateMultipleMessages(Set<String> selectedTags, int numberOfMessages) {
        log.info("Generating {} messages with {} selected tags", numberOfMessages, selectedTags.size());
        
        List<String> generatedMessages = new ArrayList<>();
        
        for (int i = 1; i <= numberOfMessages; i++) {
            String xmlContent = generateMessage(selectedTags, i);
            if (xmlContent != null) {
                generatedMessages.add(xmlContent);
                
                // Save to file
                saveMessageToFile(xmlContent, i);
            }
        }
        
        log.info("Generated {} valid messages out of {} requested", generatedMessages.size(), numberOfMessages);
        return generatedMessages;
    }
    
    /**
     * Create a PACS.008 document using tag-based approach.
     * @param selectedTags Set of tag names to include
     * @param messageIndex Index for generating unique values
     * @return Document object
     */
    private Document createDocument(Set<String> selectedTags, int messageIndex) {
        // This would need to be implemented based on your existing Document model
        // For now, we'll create a basic structure
        
        // TODO: Implement document creation using the tag classes
        // This would involve:
        // 1. Creating the root Document object
        // 2. Creating FIToFICstmrCdtTrf
        // 3. Creating GrpHdr with selected tags
        // 4. Creating CdtTrfTxInf with transaction details
        
        log.info("Creating document with selected tags: {}", selectedTags);
        
        // Placeholder implementation
        return new Document();
    }
    
    /**
     * Validate generated XML content.
     * @param xmlContent The XML content to validate
     * @return true if valid, false otherwise
     */
    private boolean validateGeneratedXml(String xmlContent) {
        try {
            // Use existing validation logic
            // This would call the validation service
            return true; // Placeholder
        } catch (Exception e) {
            log.error("Error validating XML: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Save generated message to file.
     * @param xmlContent The XML content to save
     * @param messageIndex The message index
     */
    private void saveMessageToFile(String xmlContent, int messageIndex) {
        try {
            Path outputFile = Paths.get("output/pacs.008." + messageIndex + ".xml");
            Files.createDirectories(outputFile.getParent());
            Files.writeString(outputFile, xmlContent);
            log.info("Saved message to: {}", outputFile.toAbsolutePath());
        } catch (Exception e) {
            log.error("Error saving message {} to file: {}", messageIndex, e.getMessage());
        }
    }
    
    /**
     * Get available tags for selection.
     * @return Map of tag names to their descriptions
     */
    public Map<String, String> getAvailableTags() {
        return tagRegistry.getAllTags().entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                    Map.Entry::getKey,
                    entry -> entry.getValue().getName()
                ));
    }
    
    /**
     * Get tag details for a specific tag.
     * @param tagName The tag name
     * @return Tag details or null if not found
     */
    public Map<String, Object> getTagDetails(String tagName) {
        Tag tag = tagRegistry.getTag(tagName);
        if (tag == null) {
            return null;
        }
        
        Map<String, Object> details = new java.util.HashMap<>();
        details.put("name", tag.getName());
        details.put("xpath", tag.getXpath());
        details.put("occurrence", tag.getOccurrence());
        details.put("length", tag.getLength());
        details.put("format", tag.getFormat());
        details.put("example", tag.getExample());
        details.put("rules", tag.getRules());
        details.put("reasonCodes", tag.getReasonCodes());
        details.put("notes", tag.getNotes());
        details.put("permittedCodes", tag.getPermittedCodes());
        
        return details;
    }
    
    /**
     * Generate a sample value for a specific tag.
     * @param tagName The tag name
     * @return Generated value or null if tag not found
     */
    public String generateTagValue(String tagName) {
        Tag tag = tagRegistry.getTag(tagName);
        if (tag == null) {
            return null;
        }
        
        return tag.generateValue();
    }
    
    /**
     * Validate a value against a specific tag's rules.
     * @param tagName The tag name
     * @param value The value to validate
     * @return ValidationResult with validation status and any errors
     */
    public ValidationResult validateTagValue(String tagName, String value) {
        Tag tag = tagRegistry.getTag(tagName);
        if (tag == null) {
            return ValidationResult.invalid("Tag not found: " + tagName);
        }
        
        return tag.validate(value);
    }
}
