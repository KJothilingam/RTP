package com.finzly.galaxy.rtp.generator.dto;

import java.util.List;
import java.util.Map;

/**
 * Response DTO for corrected message generation
 */
public class CorrectedGenerationResponse {

    private List<GeneratedMessage> messages;
    private int totalGenerated;
    private int maxPossibleCombinations;
    private String formula;
    private Map<String, Object> statistics;
    private String generationMethod;
    private long processingTimeMs;

    public CorrectedGenerationResponse() {
    }

    public List<GeneratedMessage> getMessages() {
        return messages;
    }

    public void setMessages(List<GeneratedMessage> messages) {
        this.messages = messages;
    }

    public int getTotalGenerated() {
        return totalGenerated;
    }

    public void setTotalGenerated(int totalGenerated) {
        this.totalGenerated = totalGenerated;
    }

    public int getMaxPossibleCombinations() {
        return maxPossibleCombinations;
    }

    public void setMaxPossibleCombinations(int maxPossibleCombinations) {
        this.maxPossibleCombinations = maxPossibleCombinations;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public Map<String, Object> getStatistics() {
        return statistics;
    }

    public void setStatistics(Map<String, Object> statistics) {
        this.statistics = statistics;
    }

    public String getGenerationMethod() {
        return generationMethod;
    }

    public void setGenerationMethod(String generationMethod) {
        this.generationMethod = generationMethod;
    }

    public long getProcessingTimeMs() {
        return processingTimeMs;
    }

    public void setProcessingTimeMs(long processingTimeMs) {
        this.processingTimeMs = processingTimeMs;
    }
}
