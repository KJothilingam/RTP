package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Enhanced service for handling hierarchical field selection and cascading mandatory
 * field selection based on the PACS.008 schema structure.
 * 
 * Implements the logic for:
 * 1. When parent field is selected, mandatory subtree should be selected as well
 * 2. If there are OR possibilities, both combinations should be generated
 * 
 * Based on the schema images showing hierarchical structure with {Or ... Or} blocks
 * and mandatory/optional/conditional field relationships.
 */
@Service
@Slf4j
public class EnhancedHierarchicalSelectionService {

    @Autowired
    private TagRegistry tagRegistry;

    // @Autowired
    // private FieldCategorizationService fieldCategorizationService;

    /**
     * Process field selection with cascading mandatory field selection.
     * When a field is selected, all its mandatory children are automatically selected.
     * 
     * @param selectedTags The initially selected tags
     * @return Set of all tags including auto-selected mandatory children
     */
    public Set<String> processFieldSelection(Set<String> selectedTags) {
        Set<String> allSelectedTags = new HashSet<>(selectedTags);
        Set<String> processedTags = new HashSet<>();

        log.info("Processing field selection with {} initial tags", selectedTags.size());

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
     * Based on the schema structure where parent selection requires mandatory children.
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
        List<String> mandatoryChildren = getMandatoryChildren(tag);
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
     * Get mandatory children for a tag based on schema structure.
     * Based on the images showing [1..1] M (Mandatory) fields.
     */
    private List<String> getMandatoryChildren(Tag tag) {
        List<String> mandatoryChildren = new ArrayList<>();
        
        // Get all child tags from the tag registry
        List<String> allChildTags = tag.getChildTags();
        
        for (String childTagName : allChildTags) {
            Tag childTag = tagRegistry.getTag(childTagName);
            if (childTag != null && childTag.isMandatory()) {
                mandatoryChildren.add(childTagName);
            }
        }
        
        return mandatoryChildren;
    }

    /**
     * Generate all possible combinations for OR/CHOICE elements.
     * Based on the schema images showing {Or ... Or} blocks.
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

        log.info("Found {} choice groups in selected tags", choiceGroups.size());

        // Generate all permutations of choice groups
        return generateChoicePermutations(combinations, choiceGroups);
    }

    /**
     * Find all choice groups in the selected tags.
     * Based on the schema structure showing {Or ... Or} blocks.
     */
    private Map<String, List<String>> findChoiceGroups(Set<String> selectedTags) {
        Map<String, List<String>> choiceGroups = new HashMap<>();

        // Define choice groups based on the schema images
        Map<String, List<String>> knownChoiceGroups = getKnownChoiceGroups();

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

        // Also check for known choice groups
        for (Map.Entry<String, List<String>> entry : knownChoiceGroups.entrySet()) {
            String groupName = entry.getKey();
            List<String> groupElements = entry.getValue();
            
            // Check if any elements from this choice group are selected
            List<String> selectedInGroup = groupElements.stream()
                    .filter(selectedTags::contains)
                    .collect(Collectors.toList());
            
            if (!selectedInGroup.isEmpty()) {
                choiceGroups.put(groupName, selectedInGroup);
            }
        }

        return choiceGroups;
    }

    /**
     * Get known choice groups based on the schema structure.
     * Based on the images showing {Or ... Or} blocks.
     */
    private Map<String, List<String>> getKnownChoiceGroups() {
        Map<String, List<String>> choiceGroups = new HashMap<>();
        
        // Based on the schema images, these are the main choice groups:
        
        // 1. Identification choice: OrgId vs PrvtId
        choiceGroups.put("IdChoice", Arrays.asList("OrgId", "PrvtId"));
        
        // 2. Financial Institution Identification choice: BICFI vs ClrSysMmbId
        choiceGroups.put("FinInstnIdChoice", Arrays.asList("BICFI", "ClrSysMmbId"));
        
        // 3. Account Identification choice: IBAN vs Othr
        choiceGroups.put("AcctIdChoice", Arrays.asList("IBAN", "Othr"));
        
        // 4. Purpose choice: Cd vs Prtry
        choiceGroups.put("PurpChoice", Arrays.asList("Cd", "Prtry"));
        
        // 5. Debtor Agent choice: FinInstnId vs BrnchId
        choiceGroups.put("DbtrAgtChoice", Arrays.asList("FinInstnId", "BrnchId"));
        
        // 6. Creditor Agent choice: FinInstnId vs BrnchId
        choiceGroups.put("CdtrAgtChoice", Arrays.asList("FinInstnId", "BrnchId"));
        
        // 7. Previous Instructing Agent choices
        choiceGroups.put("PrvsInstgAgt1Choice", Arrays.asList("BICFI", "ClrSysMmbId"));
        choiceGroups.put("PrvsInstgAgt2Choice", Arrays.asList("BICFI", "ClrSysMmbId"));
        choiceGroups.put("PrvsInstgAgt3Choice", Arrays.asList("BICFI", "ClrSysMmbId"));
        
        // 8. Intermediary Agent choices
        choiceGroups.put("IntrmyAgt1Choice", Arrays.asList("BICFI", "ClrSysMmbId"));
        choiceGroups.put("IntrmyAgt2Choice", Arrays.asList("BICFI", "ClrSysMmbId"));
        choiceGroups.put("IntrmyAgt3Choice", Arrays.asList("BICFI", "ClrSysMmbId"));
        
        // 9. Account choices for various agents
        choiceGroups.put("PrvsInstgAgt1AcctChoice", Arrays.asList("IBAN", "Othr"));
        choiceGroups.put("PrvsInstgAgt2AcctChoice", Arrays.asList("IBAN", "Othr"));
        choiceGroups.put("PrvsInstgAgt3AcctChoice", Arrays.asList("IBAN", "Othr"));
        choiceGroups.put("IntrmyAgt1AcctChoice", Arrays.asList("IBAN", "Othr"));
        choiceGroups.put("IntrmyAgt2AcctChoice", Arrays.asList("IBAN", "Othr"));
        choiceGroups.put("IntrmyAgt3AcctChoice", Arrays.asList("IBAN", "Othr"));
        
        return choiceGroups;
    }

    /**
     * Generate all permutations of choice groups.
     * Creates separate combinations for each OR possibility.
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
     * For each choice group, creates separate combinations for each option.
     */
    private List<Set<String>> generatePermutationsForCombination(Set<String> baseCombination,
            Map<String, List<String>> choiceGroups, int groupIndex) {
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

    /**
     * Calculate the maximum possible combinations for selected tags.
     * 
     * @param selectedTags Set of tag names to include
     * @return Maximum number of possible combinations
     */
    public int calculateMaxCombinations(Set<String> selectedTags) {
        Map<String, List<String>> choiceGroups = findChoiceGroups(selectedTags);
        
        int combinations = 1;
        for (List<String> groupElements : choiceGroups.values()) {
            combinations *= groupElements.size();
        }
        
        return combinations;
    }

    /**
     * Get detailed information about choice groups in selected tags.
     * 
     * @param selectedTags The selected tags
     * @return Map with choice group information
     */
    public Map<String, Object> getChoiceGroupInfo(Set<String> selectedTags) {
        Map<String, Object> result = new HashMap<>();
        Map<String, List<String>> choiceGroups = findChoiceGroups(selectedTags);
        
        result.put("choiceGroups", choiceGroups);
        result.put("maxCombinations", calculateMaxCombinations(selectedTags));
        result.put("hasChoices", !choiceGroups.isEmpty());
        
        return result;
    }
}
