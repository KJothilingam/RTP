package com.finzly.galaxy.rtp.generator.dto;

import java.util.Set;

/**
 * Request DTO for corrected message generation
 */
public class CorrectedGenerationRequest {

    private Set<String> selectedFields;
    private boolean generateMaxCombinations;
    private int maxMessages;
    private boolean includeChoiceGroupPermutations;
    private Set<String> specificChoiceGroups;

    public CorrectedGenerationRequest() {
    }

    public CorrectedGenerationRequest(Set<String> selectedFields, boolean generateMaxCombinations) {
        this.selectedFields = selectedFields;
        this.generateMaxCombinations = generateMaxCombinations;
        this.maxMessages = 100; // Default limit
        this.includeChoiceGroupPermutations = true;
    }

    public Set<String> getSelectedFields() {
        return selectedFields;
    }

    public void setSelectedFields(Set<String> selectedFields) {
        this.selectedFields = selectedFields;
    }

    public boolean isGenerateMaxCombinations() {
        return generateMaxCombinations;
    }

    public void setGenerateMaxCombinations(boolean generateMaxCombinations) {
        this.generateMaxCombinations = generateMaxCombinations;
    }

    public int getMaxMessages() {
        return maxMessages;
    }

    public void setMaxMessages(int maxMessages) {
        this.maxMessages = maxMessages;
    }

    public boolean isIncludeChoiceGroupPermutations() {
        return includeChoiceGroupPermutations;
    }

    public void setIncludeChoiceGroupPermutations(boolean includeChoiceGroupPermutations) {
        this.includeChoiceGroupPermutations = includeChoiceGroupPermutations;
    }

    public Set<String> getSpecificChoiceGroups() {
        return specificChoiceGroups;
    }

    public void setSpecificChoiceGroups(Set<String> specificChoiceGroups) {
        this.specificChoiceGroups = specificChoiceGroups;
    }
}
