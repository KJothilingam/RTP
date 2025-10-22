package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for handling hierarchical field selection and cascading mandatory
 * field selection.
 * Implements the logic for automatically selecting mandatory child fields when
 * parent fields are selected.
 */
// @Service
@Slf4j
public class HierarchicalFieldSelectionService {

    @Autowired
    private TagRegistry tagRegistry;

    @Autowired
    private FieldCategorizationService fieldCategorizationService;

    /**
     * Process field selection with cascading mandatory field selection.
     * When a field is selected, all its mandatory children are automatically
     * selected.
     * 
     * @param selectedTags The initially selected tags
     * @return Set of all tags including auto-selected mandatory children
     */
    public Set<String> processFieldSelection(Set<String> selectedTags) {
        Set<String> allSelectedTags = new HashSet<>(selectedTags);
        Set<String> processedTags = new HashSet<>();

        // Process each selected tag and its children
        for (String tagName : selectedTags) {
            processTagAndChildren(tagName, allSelectedTags, processedTags);
        }

        log.info("Processed field selection: {} initial -> {} total (including auto-selected)",
                selectedTags.size(), allSelectedTags.size());

        return allSelectedTags;
    }

    /**
     * Recursively process a tag and its mandatory children.
     */
    private void processTagAndChildren(String tagName, Set<String> allSelectedTags, Set<String> processedTags) {
        if (processedTags.contains(tagName)) {
            return; // Already processed
        }

        processedTags.add(tagName);
        Tag tag = tagRegistry.getTag(tagName);

        if (tag == null) {
            log.warn("Tag not found in registry: {}", tagName);
            return;
        }

        // Get all mandatory children and add them
        List<String> mandatoryChildren = tag.getMandatoryChildren(tagRegistry);
        for (String childTagName : mandatoryChildren) {
            if (!allSelectedTags.contains(childTagName)) {
                allSelectedTags.add(childTagName);
                log.debug("Auto-selected mandatory child: {} (parent: {})", childTagName, tagName);

                // Recursively process the child
                processTagAndChildren(childTagName, allSelectedTags, processedTags);
            }
        }
    }

    /**
     * Generate all possible combinations for CHOICE elements.
     * For example, if UltmtDbtr is selected, generate combinations with OrgId and
     * PrvtId.
     * 
     * @param selectedTags The selected tags
     * @return List of all possible tag combinations
     */
    public List<Set<String>> generateChoiceCombinations(Set<String> selectedTags) {
        List<Set<String>> combinations = new ArrayList<>();
        combinations.add(new HashSet<>(selectedTags)); // Start with base selection

        // Find all choice groups in selected tags
        Map<String, List<String>> choiceGroups = findChoiceGroups(selectedTags);

        if (choiceGroups.isEmpty()) {
            return combinations; // No choice elements, return single combination
        }

        // Generate all permutations of choice groups
        return generateChoicePermutations(combinations, choiceGroups);
    }

    /**
     * Find all choice groups in the selected tags.
     */
    private Map<String, List<String>> findChoiceGroups(Set<String> selectedTags) {
        Map<String, List<String>> choiceGroups = new HashMap<>();

        for (String tagName : selectedTags) {
            Tag tag = tagRegistry.getTag(tagName);
            if (tag != null && tag.isChoiceElement() && tag.getChoiceGroupName() != null) {
                String groupName = tag.getChoiceGroupName();
                if (!choiceGroups.containsKey(groupName)) {
                    choiceGroups.put(groupName, new ArrayList<>());
                }
                choiceGroups.get(groupName).add(tagName);
            }
        }

        return choiceGroups;
    }

    /**
     * Generate all permutations of choice groups.
     */
    private List<Set<String>> generateChoicePermutations(List<Set<String>> baseCombinations,
            Map<String, List<String>> choiceGroups) {
        List<Set<String>> result = new ArrayList<>();

        for (Set<String> baseCombination : baseCombinations) {
            result.addAll(generatePermutationsForCombination(baseCombination, choiceGroups, 0));
        }

        return result;
    }

    /**
     * Recursively generate permutations for a single combination.
     */
    private List<Set<String>> generatePermutationsForCombination(Set<String> baseCombination,
            Map<String, List<String>> choiceGroups,
            int groupIndex) {
        List<String> groupNames = new ArrayList<>(choiceGroups.keySet());

        if (groupIndex >= groupNames.size()) {
            return Arrays.asList(new HashSet<>(baseCombination));
        }

        String currentGroupName = groupNames.get(groupIndex);
        List<String> choiceElements = choiceGroups.get(currentGroupName);

        List<Set<String>> result = new ArrayList<>();

        // For each choice element, create a new combination
        for (String choiceElement : choiceElements) {
            Set<String> newCombination = new HashSet<>(baseCombination);

            // Remove other elements from the same choice group
            for (String otherElement : choiceElements) {
                if (!otherElement.equals(choiceElement)) {
                    newCombination.remove(otherElement);
                }
            }

            // Add the current choice element
            newCombination.add(choiceElement);

            // Recursively process remaining groups
            result.addAll(generatePermutationsForCombination(newCombination, choiceGroups, groupIndex + 1));
        }

        return result;
    }

    /**
     * Calculate the maximum possible combinations for selected tags.
     * This considers choice elements and their permutations.
     * 
     * @param selectedTags The selected tags
     * @return Maximum number of possible combinations
     */
    public int calculateMaxCombinations(Set<String> selectedTags) {
        // Find all choice groups in selected tags
        Map<String, List<String>> choiceGroups = findChoiceGroups(selectedTags);

        if (choiceGroups.isEmpty()) {
            return 1; // No choice elements, only one combination possible
        }

        // Calculate total combinations by multiplying choices in each group
        int totalCombinations = 1;
        for (Map.Entry<String, List<String>> entry : choiceGroups.entrySet()) {
            List<String> choices = entry.getValue();
            totalCombinations *= choices.size();
        }

        return totalCombinations;
    }

    /**
     * Get the hierarchical structure of tags for UI display.
     * 
     * @return Map of tag hierarchy for UI rendering
     */
    public Map<String, Object> getTagHierarchy() {
        Map<String, Object> hierarchy = new HashMap<>();

        // Get all tags grouped by category
        Map<String, List<Tag>> tagsByCategory = new HashMap<>();
        for (Tag tag : tagRegistry.getAllTags().values()) {
            String category = tag.getFieldCategory().name();
            tagsByCategory.computeIfAbsent(category, k -> new ArrayList<>()).add(tag);
        }

        // Build hierarchical structure
        for (Map.Entry<String, List<Tag>> entry : tagsByCategory.entrySet()) {
            String category = entry.getKey();
            List<Tag> tags = entry.getValue();

            Map<String, Object> categoryData = new HashMap<>();
            categoryData.put("count", tags.size());
            categoryData.put("tags", buildTagTree(tags));

            hierarchy.put(category, categoryData);
        }

        return hierarchy;
    }

    /**
     * Build a tree structure of tags for UI display.
     */
    private List<Map<String, Object>> buildTagTree(List<Tag> tags) {
        Map<String, Tag> tagMap = tags.stream()
                .collect(Collectors.toMap(Tag::getTagName, tag -> tag));

        List<Map<String, Object>> rootTags = new ArrayList<>();
        Set<String> processedTags = new HashSet<>();

        // Find root tags (tags without parents in the current set)
        for (Tag tag : tags) {
            if (tag.getParentTag() == null || !tagMap.containsKey(tag.getParentTag())) {
                rootTags.add(buildTagNode(tag, tagMap, processedTags));
            }
        }

        return rootTags;
    }

    /**
     * Build a single tag node with its children.
     */
    private Map<String, Object> buildTagNode(Tag tag, Map<String, Tag> tagMap, Set<String> processedTags) {
        Map<String, Object> node = new HashMap<>();
        node.put("tagName", tag.getTagName());
        node.put("name", tag.getName());
        node.put("xpath", tag.getXpath());
        node.put("category", tag.getFieldCategory().name());
        node.put("occurrence", tag.getOccurrence());
        node.put("isMandatory", tag.isMandatory());
        node.put("isOptional", tag.isOptional());
        node.put("isConditional", tag.isConditional());
        node.put("isChoiceElement", tag.isChoiceElement());
        node.put("choiceGroupName", tag.getChoiceGroupName());

        // Build children
        List<Map<String, Object>> children = new ArrayList<>();
        for (String childTagName : tag.getChildTags()) {
            Tag childTag = tagMap.get(childTagName);
            if (childTag != null && !processedTags.contains(childTagName)) {
                processedTags.add(childTagName);
                children.add(buildTagNode(childTag, tagMap, processedTags));
            }
        }

        if (!children.isEmpty()) {
            node.put("children", children);
        }

        return node;
    }

    /**
     * Get auto-selected fields when a field is selected.
     * 
     * @param selectedTag The tag being selected
     * @return Set of auto-selected mandatory child tags
     */
    public Set<String> getAutoSelectedFields(String selectedTag) {
        Set<String> autoSelected = new HashSet<>();
        Set<String> processed = new HashSet<>();

        processTagAndChildren(selectedTag, autoSelected, processed);
        autoSelected.remove(selectedTag); // Remove the original selection

        return autoSelected;
    }

    /**
     * Validate field selection for business rules.
     * 
     * @param selectedTags The selected tags
     * @return Validation result with any errors
     */
    public Map<String, Object> validateFieldSelection(Set<String> selectedTags) {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        // Check for missing mandatory fields
        Set<String> allMandatoryTags = tagRegistry.getMandatoryTags().stream()
                .map(Tag::getTagName)
                .collect(Collectors.toSet());

        Set<String> missingMandatory = new HashSet<>(allMandatoryTags);
        missingMandatory.removeAll(selectedTags);

        if (!missingMandatory.isEmpty()) {
            errors.add("Missing mandatory fields: " + String.join(", ", missingMandatory));
        }

        // Check choice group constraints
        Map<String, List<String>> choiceGroups = findChoiceGroups(selectedTags);
        for (Map.Entry<String, List<String>> entry : choiceGroups.entrySet()) {
            String groupName = entry.getKey();
            List<String> selectedInGroup = entry.getValue();

            if (selectedInGroup.size() > 1) {
                errors.add("Multiple elements selected in choice group '" + groupName + "': " +
                        String.join(", ", selectedInGroup));
            }
        }

        result.put("valid", errors.isEmpty());
        result.put("errors", errors);
        result.put("warnings", warnings);

        return result;
    }
}
