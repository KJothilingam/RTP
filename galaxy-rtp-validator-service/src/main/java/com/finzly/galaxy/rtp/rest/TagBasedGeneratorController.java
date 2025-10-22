package com.finzly.galaxy.rtp.rest;

import com.finzly.galaxy.rtp.generator.TagBasedMessageGenerator;
import com.finzly.galaxy.rtp.generator.TagRegistry;
import com.finzly.galaxy.rtp.generator.HierarchicalFieldSelectionService;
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
import java.util.HashSet;
import java.util.ArrayList;

/**
 * REST controller for tag-based message generation.
 * Provides endpoints for generating PACS.008 messages using the new tag-based
 * approach.
 */
@RestController
@RequestMapping("/rtp/tag-based")
@Slf4j
public class TagBasedGeneratorController {

    @Autowired
    private TagBasedMessageGenerator messageGenerator;

    @Autowired
    private TagRegistry tagRegistry;

    // @Autowired
    // private HierarchicalFieldSelectionService hierarchicalSelectionService;

    /**
     * Get all available tags for message generation.
     * 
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
     * 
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
                    "conditionalTags", tagRegistry.getConditionalTags().size()));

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
     * 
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
     * 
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
     * 
     * @param tagName The tag name
     * @param value   The value to validate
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
     * 
     * @param request Generation request with selected tags
     * @return Generated message
     */
    @PostMapping("/generate")
    public ResponseEntity<Map<String, Object>> generateMessage(@RequestBody Map<String, Object> request) {
        try {
            Object selectedTagsObj = request.get("selectedTags");
            Set<String> selectedTags = new HashSet<>();

            if (selectedTagsObj instanceof List) {
                @SuppressWarnings("unchecked")
                List<String> selectedTagsList = (List<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsList);
            } else if (selectedTagsObj instanceof Set) {
                @SuppressWarnings("unchecked")
                Set<String> selectedTagsSet = (Set<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsSet);
            }

            Integer messageIndex = (Integer) request.getOrDefault("messageIndex", 1);

            if (selectedTags.isEmpty()) {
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
     * Get maximum possible combinations for selected tags.
     * 
     * @param request Request with selected tags
     * @return Maximum combinations count
     */
    @PostMapping("/max-combinations")
    public ResponseEntity<Map<String, Object>> getMaxCombinations(@RequestBody Map<String, Object> request) {
        try {
            log.info("Received max combinations request: {}", request);

            Object selectedTagsObj = request.get("selectedTags");
            Set<String> selectedTags = new HashSet<>();

            if (selectedTagsObj instanceof List) {
                @SuppressWarnings("unchecked")
                List<String> selectedTagsList = (List<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsList);
            } else if (selectedTagsObj instanceof Set) {
                @SuppressWarnings("unchecked")
                Set<String> selectedTagsSet = (Set<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsSet);
            }

            // Handle empty tags - return 1 combination (no tags selected)
            if (selectedTags.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("maxCombinations", 1);
                response.put("selectedTags", new ArrayList<>());
                response.put("calculatedAt", LocalDateTime.now().toString());
                return ResponseEntity.ok(response);
            }

            int maxCombinations = messageGenerator.calculateMaxCombinations(selectedTags);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("maxCombinations", maxCombinations);
            response.put("selectedTags", selectedTags);
            response.put("calculatedAt", LocalDateTime.now().toString());

            log.info("Calculated max combinations: {} for {} selected tags", maxCombinations, selectedTags.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error calculating max combinations: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Max combinations calculation failed: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Preview tag combinations for selected tags.
     * 
     * @param request Request with selected tags
     * @return Preview of possible combinations
     */
    @PostMapping("/preview")
    public ResponseEntity<Map<String, Object>> previewCombinations(@RequestBody Map<String, Object> request) {
        try {
            log.info("Received preview request: {}", request);

            Object selectedTagsObj = request.get("selectedTags");
            log.info("Selected tags object type: {}, value: {}",
                    selectedTagsObj != null ? selectedTagsObj.getClass().getSimpleName() : "null", selectedTagsObj);

            Set<String> selectedTags = new HashSet<>();

            if (selectedTagsObj instanceof List) {
                @SuppressWarnings("unchecked")
                List<String> selectedTagsList = (List<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsList);
                log.info("Converted List to Set: {}", selectedTags);
            } else if (selectedTagsObj instanceof Set) {
                @SuppressWarnings("unchecked")
                Set<String> selectedTagsSet = (Set<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsSet);
                log.info("Converted Set to Set: {}", selectedTags);
            } else {
                log.warn("Unknown selectedTags type: {}",
                        selectedTagsObj != null ? selectedTagsObj.getClass() : "null");
            }

            if (selectedTags.isEmpty()) {
                log.warn("No selected tags found in request");
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Selected tags are required");
                return ResponseEntity.badRequest().body(errorResponse);
            }

            List<Map<String, Object>> combinations = messageGenerator.previewTagCombinations(selectedTags);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Combinations preview generated successfully");
            response.put("combinations", combinations);
            response.put("totalCombinations", combinations.size());
            response.put("selectedTags", selectedTags);
            response.put("generatedAt", LocalDateTime.now().toString());

            log.info("Generated preview for {} combinations with {} selected tags", combinations.size(),
                    selectedTags.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error generating combinations preview: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Combinations preview failed: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Generate multiple PACS.008 messages with selected tags.
     * 
     * @param request Generation request with selected tags and number of messages
     * @return Generated messages
     */
    @PostMapping("/generate-multiple")
    public ResponseEntity<Map<String, Object>> generateMultipleMessages(@RequestBody Map<String, Object> request) {
        try {
            Object selectedTagsObj = request.get("selectedTags");
            Set<String> selectedTags = new HashSet<>();

            if (selectedTagsObj instanceof List) {
                @SuppressWarnings("unchecked")
                List<String> selectedTagsList = (List<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsList);
            } else if (selectedTagsObj instanceof Set) {
                @SuppressWarnings("unchecked")
                Set<String> selectedTagsSet = (Set<String>) selectedTagsObj;
                selectedTags.addAll(selectedTagsSet);
            }

            Integer numberOfMessages = (Integer) request.getOrDefault("numberOfMessages", 1);

            if (selectedTags.isEmpty()) {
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

            List<Map<String, Object>> messageDataList = messageGenerator
                    .generateMultipleMessagesWithPermutations(selectedTags, numberOfMessages);

            // Extract XML contents for backward compatibility
            List<String> xmlContents = messageDataList.stream()
                    .map(data -> (String) data.get("xmlContent"))
                    .collect(java.util.stream.Collectors.toList());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Messages generated successfully");
            response.put("messages", xmlContents);
            response.put("messageData", messageDataList); // New field with permutation details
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

    /**
     * Get tag hierarchy for UI display.
     * 
     * @return Hierarchical structure of tags
     */
    @GetMapping("/hierarchy")
    public ResponseEntity<Map<String, Object>> getTagHierarchy() {
        try {
            // TODO: Implement when HierarchicalFieldSelectionService is available
            // Map<String, Object> hierarchy =
            // hierarchicalSelectionService.getTagHierarchy();
            Map<String, Object> hierarchy = new HashMap<>();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("hierarchy", hierarchy);
            response.put("generatedAt", LocalDateTime.now().toString());

            log.info("Retrieved tag hierarchy");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error retrieving tag hierarchy: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to retrieve tag hierarchy: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Process field selection with cascading mandatory field selection.
     * 
     * @param request Request with selected tags
     * @return Processed tags including auto-selected mandatory children
     */
    @PostMapping("/process-selection")
    public ResponseEntity<Map<String, Object>> processFieldSelection(@RequestBody Map<String, Object> request) {
        try {
            @SuppressWarnings("unchecked")
            Set<String> selectedTags = (Set<String>) request.get("selectedTags");

            if (selectedTags == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Selected tags are required");
                return ResponseEntity.badRequest().body(errorResponse);
            }

            // TODO: Implement when HierarchicalFieldSelectionService is available
            // Process field selection with cascading mandatory fields
            // Set<String> processedTags =
            // hierarchicalSelectionService.processFieldSelection(selectedTags);
            Set<String> processedTags = new HashSet<>(selectedTags);

            // Get auto-selected fields
            Set<String> autoSelected = new HashSet<>(processedTags);
            autoSelected.removeAll(selectedTags);

            // Validate the selection
            // Map<String, Object> validation =
            // hierarchicalSelectionService.validateFieldSelection(processedTags);
            Map<String, Object> validation = new HashMap<>();
            validation.put("valid", true);
            validation.put("errors", new ArrayList<>());
            validation.put("warnings", new ArrayList<>());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("originalSelection", new ArrayList<>(selectedTags));
            response.put("processedSelection", new ArrayList<>(processedTags));
            response.put("autoSelected", new ArrayList<>(autoSelected));
            response.put("validation", validation);
            response.put("generatedAt", LocalDateTime.now().toString());

            log.info("Processed field selection: {} original -> {} total ({} auto-selected)",
                    selectedTags.size(), processedTags.size(), autoSelected.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error processing field selection: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to process field selection: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Get auto-selected fields when a specific field is selected.
     * 
     * @param tagName The tag being selected
     * @return Auto-selected mandatory child tags
     */
    @GetMapping("/auto-select/{tagName}")
    public ResponseEntity<Map<String, Object>> getAutoSelectedFields(@PathVariable String tagName) {
        try {
            // TODO: Implement when HierarchicalFieldSelectionService is available
            // Set<String> autoSelected =
            // hierarchicalSelectionService.getAutoSelectedFields(tagName);
            Set<String> autoSelected = new HashSet<>();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("selectedTag", tagName);
            response.put("autoSelected", new ArrayList<>(autoSelected));
            response.put("count", autoSelected.size());
            response.put("generatedAt", LocalDateTime.now().toString());

            log.info("Retrieved auto-selected fields for {}: {} fields", tagName, autoSelected.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error getting auto-selected fields for {}: {}", tagName, e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Failed to get auto-selected fields: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
