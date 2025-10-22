package com.finzly.galaxy.rtp.generator.dto;

import java.math.BigInteger;
import java.util.Map;

/**
 * Response DTO for max combination calculations
 */
public class MaxCombinationResponse {

    private BigInteger theoreticalMaxCombinations;
    private BigInteger choiceGroupMaxCombinations;
    private int practicalMaxCombinations;
    private String formula;
    private Map<String, Object> breakdown;
    private Map<String, Object> choiceGroupStatistics;

    public MaxCombinationResponse() {
    }

    public BigInteger getTheoreticalMaxCombinations() {
        return theoreticalMaxCombinations;
    }

    public void setTheoreticalMaxCombinations(BigInteger theoreticalMaxCombinations) {
        this.theoreticalMaxCombinations = theoreticalMaxCombinations;
    }

    public BigInteger getChoiceGroupMaxCombinations() {
        return choiceGroupMaxCombinations;
    }

    public void setChoiceGroupMaxCombinations(BigInteger choiceGroupMaxCombinations) {
        this.choiceGroupMaxCombinations = choiceGroupMaxCombinations;
    }

    public int getPracticalMaxCombinations() {
        return practicalMaxCombinations;
    }

    public void setPracticalMaxCombinations(int practicalMaxCombinations) {
        this.practicalMaxCombinations = practicalMaxCombinations;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public Map<String, Object> getBreakdown() {
        return breakdown;
    }

    public void setBreakdown(Map<String, Object> breakdown) {
        this.breakdown = breakdown;
    }

    public Map<String, Object> getChoiceGroupStatistics() {
        return choiceGroupStatistics;
    }

    public void setChoiceGroupStatistics(Map<String, Object> choiceGroupStatistics) {
        this.choiceGroupStatistics = choiceGroupStatistics;
    }
}
