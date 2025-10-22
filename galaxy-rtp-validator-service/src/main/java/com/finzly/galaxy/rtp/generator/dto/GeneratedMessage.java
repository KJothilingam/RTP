package com.finzly.galaxy.rtp.generator.dto;

import java.util.Map;
import java.util.Set;

/**
 * DTO for generated message
 */
public class GeneratedMessage {

    private int messageIndex;
    private String xmlContent;
    private Map<String, String> choiceGroupSelections;
    private Set<String> includedFields;
    private String generationMethod;
    private Map<String, Object> metadata;
    private Map<String, Object> testCaseDetails;
    private String tagCombinationSignature;
    private String structuralSignature;

    public GeneratedMessage() {
    }

    public GeneratedMessage(int messageIndex, String xmlContent, Map<String, String> choiceGroupSelections,
            Set<String> includedFields) {
        this.messageIndex = messageIndex;
        this.xmlContent = xmlContent;
        this.choiceGroupSelections = choiceGroupSelections;
        this.includedFields = includedFields;
        this.generationMethod = "Corrected Logic";
    }

    public int getMessageIndex() {
        return messageIndex;
    }

    public void setMessageIndex(int messageIndex) {
        this.messageIndex = messageIndex;
    }

    public String getXmlContent() {
        return xmlContent;
    }

    public void setXmlContent(String xmlContent) {
        this.xmlContent = xmlContent;
    }

    public Map<String, String> getChoiceGroupSelections() {
        return choiceGroupSelections;
    }

    public void setChoiceGroupSelections(Map<String, String> choiceGroupSelections) {
        this.choiceGroupSelections = choiceGroupSelections;
    }

    public Set<String> getIncludedFields() {
        return includedFields;
    }

    public void setIncludedFields(Set<String> includedFields) {
        this.includedFields = includedFields;
    }

    public String getGenerationMethod() {
        return generationMethod;
    }

    public void setGenerationMethod(String generationMethod) {
        this.generationMethod = generationMethod;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }

    public Map<String, Object> getTestCaseDetails() {
        return testCaseDetails;
    }

    public void setTestCaseDetails(Map<String, Object> testCaseDetails) {
        this.testCaseDetails = testCaseDetails;
    }

    public String getTagCombinationSignature() {
        return tagCombinationSignature;
    }

    public void setTagCombinationSignature(String tagCombinationSignature) {
        this.tagCombinationSignature = tagCombinationSignature;
    }

    public String getStructuralSignature() {
        return structuralSignature;
    }

    public void setStructuralSignature(String structuralSignature) {
        this.structuralSignature = structuralSignature;
    }
}
