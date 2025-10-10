package com.finzly.galaxy.rtp.rest;

import com.finzly.galaxy.rtp.generator.TagBasedMessageGenerator;
import com.finzly.galaxy.rtp.generator.TagRegistry;
import com.finzly.galaxy.rtp.validator.ValidationResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * REST controller for tag-based message generation.
 * Provides endpoints for generating PACS.008 messages using the new tag-based approach.
 */
@RestController
@RequestMapping("/rtp/tag-based")
@Slf4j
public class TagBasedGeneratorController {
    
    @Autowired
    private TagBasedMessageGenerator messageGenerator;
    
    @Autowired
    private TagRegistry tagRegistry;
    
    /**
     * Get all available tags for message generation.
     * @return Map of tag names to their descriptions
     */
    @GetMapping("/tags")
    public ResponseEntity<Map<String, Object>> getAvailableTags() {
        try {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("tags", messageGenerator.getAvailableTags());
            response.put("totalTags", tagRegistry.getTagCount());
            response.put("mandatoryTags", tagRegistry.getMandatoryTags().size());
            response.put("optionalTags", tagRegistry.getOptionalTags().size());
            
            log.info("Retrieved {} available tags", tagRegistry.getTagCount());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error retrieving available tags: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to retrieve available tags: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    /**
     * Get complete tag registry with detailed information for UI.
     * @return Complete tag registry with types, categories, and metadata
     */
    @GetMapping("/registry")
    public ResponseEntity<Map<String, Object>> getTagRegistry() {
        try {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("tags", tagRegistry.getAllTagDetails());
            response.put("categories", tagRegistry.getCategories());
            response.put("statistics", Map.of(
                "totalTags", tagRegistry.getTagCount(),
                "mandatoryTags", tagRegistry.getMandatoryTags().size(),
                "optionalTags", tagRegistry.getOptionalTags().size(),
                "conditionalTags", tagRegistry.getConditionalTags().size()
            ));
            
            log.info("Retrieved complete tag registry with {} tags", tagRegistry.getTagCount());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error retrieving tag registry: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to retrieve tag registry: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    /**
     * Get detailed information about a specific tag.
     * @param tagName The tag name
     * @return Tag details
     */
    @GetMapping("/tags/{tagName}")
    public ResponseEntity<Map<String, Object>> getTagDetails(@PathVariable String tagName) {
        try {
            Map<String, Object> tagDetails = messageGenerator.getTagDetails(tagName);
            if (tagDetails == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Tag not found: " + tagName);
                return ResponseEntity.notFound().build();
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("tagDetails", tagDetails);
            
            log.info("Retrieved details for tag: {}", tagName);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error retrieving tag details for {}: {}", tagName, e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to retrieve tag details: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    /**
     * Generate a sample value for a specific tag.
     * @param tagName The tag name
     * @return Generated value
     */
    @GetMapping("/tags/{tagName}/generate")
    public ResponseEntity<Map<String, Object>> generateTagValue(@PathVariable String tagName) {
        try {
            String generatedValue = messageGenerator.generateTagValue(tagName);
            if (generatedValue == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Tag not found: " + tagName);
                return ResponseEntity.notFound().build();
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("tagName", tagName);
            response.put("generatedValue", generatedValue);
            response.put("generatedAt", LocalDateTime.now().toString());
            
            log.info("Generated value for tag {}: {}", tagName, generatedValue);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error generating value for tag {}: {}", tagName, e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to generate value: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    /**
     * Validate a value against a specific tag's rules.
     * @param tagName The tag name
     * @param value The value to validate
     * @return Validation result
     */
    @PostMapping("/tags/{tagName}/validate")
    public ResponseEntity<Map<String, Object>> validateTagValue(
            @PathVariable String tagName, 
            @RequestBody Map<String, String> request) {
        try {
            String value = request.get("value");
            if (value == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Value is required");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            ValidationResult validationResult = messageGenerator.validateTagValue(tagName, value);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("tagName", tagName);
            response.put("value", value);
            response.put("isValid", validationResult.isValid());
            response.put("errors", validationResult.getErrors());
            response.put("validatedAt", LocalDateTime.now().toString());
            
            log.info("Validated value for tag {}: {} -> {}", tagName, value, validationResult.isValid());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error validating value for tag {}: {}", tagName, e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to validate value: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    /**
     * Generate a single PACS.008 message with selected tags.
     * @param request Generation request with selected tags
     * @return Generated message
     */
    @PostMapping("/generate")
    public ResponseEntity<Map<String, Object>> generateMessage(@RequestBody Map<String, Object> request) {
        try {
            @SuppressWarnings("unchecked")
            Set<String> selectedTags = (Set<String>) request.get("selectedTags");
            Integer messageIndex = (Integer) request.getOrDefault("messageIndex", 1);
            
            if (selectedTags == null || selectedTags.isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Selected tags are required");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            String xmlContent = messageGenerator.generateMessage(selectedTags, messageIndex);
            
            Map<String, Object> response = new HashMap<>();
            if (xmlContent != null) {
                response.put("success", true);
                response.put("message", "Message generated successfully");
                response.put("xmlContent", xmlContent);
                response.put("selectedTags", selectedTags);
                response.put("messageIndex", messageIndex);
                response.put("generatedAt", LocalDateTime.now().toString());
                
                log.info("Generated message {} with {} selected tags", messageIndex, selectedTags.size());
            } else {
                response.put("success", false);
                response.put("error", "Failed to generate message");
            }
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error generating message: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Message generation failed: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    /**
     * Generate multiple PACS.008 messages with selected tags.
     * @param request Generation request with selected tags and number of messages
     * @return Generated messages
     */
    @PostMapping("/generate-multiple")
    public ResponseEntity<Map<String, Object>> generateMultipleMessages(@RequestBody Map<String, Object> request) {
        try {
            @SuppressWarnings("unchecked")
            Set<String> selectedTags = (Set<String>) request.get("selectedTags");
            Integer numberOfMessages = (Integer) request.getOrDefault("numberOfMessages", 1);
            
            if (selectedTags == null || selectedTags.isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Selected tags are required");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            if (numberOfMessages <= 0 || numberOfMessages > 100) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Number of messages must be between 1 and 100");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            List<String> xmlContents = messageGenerator.generateMultipleMessages(selectedTags, numberOfMessages);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Messages generated successfully");
            response.put("messages", xmlContents);
            response.put("selectedTags", selectedTags);
            response.put("requestedMessages", numberOfMessages);
            response.put("generatedMessages", xmlContents.size());
            response.put("generatedAt", LocalDateTime.now().toString());
            
            log.info("Generated {} messages with {} selected tags", xmlContents.size(), selectedTags.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error generating multiple messages: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Message generation failed: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
