package com.finzly.galaxy.rtp.generator;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Rule 2: Generate permutations for Choice Groups (Or fields)
 * Generates 2^24 = 16,777,216 combinations
 */
@Component
public class ChoiceGroupPermutationGenerator {

    // Define all Choice Groups with their options
    private static final Map<String, List<String>> CHOICE_GROUPS = new HashMap<>();

    static {
        // Agent ID Choice Groups (8 groups)
        CHOICE_GROUPS.put("PrvsInstgAgt1FinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("PrvsInstgAgt2FinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("PrvsInstgAgt3FinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("IntrmyAgt1FinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("IntrmyAgt2FinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("IntrmyAgt3FinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("DbtrAgtFinInstnId", List.of("BICFI", "ClrSysMmbId"));
        CHOICE_GROUPS.put("CdtrAgtFinInstnId", List.of("BICFI", "ClrSysMmbId"));

        // Account ID Choice Groups (10 groups)
        CHOICE_GROUPS.put("PrvsInstgAgt1AcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("PrvsInstgAgt2AcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("PrvsInstgAgt3AcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("IntrmyAgt1AcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("IntrmyAgt2AcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("IntrmyAgt3AcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("DbtrAcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("DbtrAgtAcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("CdtrAcctId", List.of("IBAN", "Othr"));
        CHOICE_GROUPS.put("CdtrAgtAcctId", List.of("IBAN", "Othr"));

        // Party ID Choice Groups (4 groups)
        CHOICE_GROUPS.put("UltmtDbtrId", List.of("OrgId", "PrvtId"));
        CHOICE_GROUPS.put("DbtrId", List.of("OrgId", "PrvtId"));
        CHOICE_GROUPS.put("CdtrId", List.of("OrgId", "PrvtId"));
        CHOICE_GROUPS.put("UltmtCdtrId", List.of("OrgId", "PrvtId"));

        // Purpose Choice Group (1 group)
        CHOICE_GROUPS.put("Purp", List.of("Cd", "Prtry"));

        // Document Type Choice Group (1 group)
        CHOICE_GROUPS.put("RfrdDocInfTpCdOrPrtry", List.of("Cd", "Prtry"));
    }

    /**
     * Generate all permutations for Choice Groups
     * Returns 2^24 = 16,777,216 combinations
     */
    public List<Map<String, String>> generateChoiceGroupPermutations() {
        List<Map<String, String>> permutations = new ArrayList<>();
        List<String> choiceGroupNames = new ArrayList<>(CHOICE_GROUPS.keySet());

        // Generate all possible combinations using binary representation
        int totalCombinations = (int) Math.pow(2, choiceGroupNames.size());

        for (int i = 0; i < totalCombinations; i++) {
            Map<String, String> permutation = new HashMap<>();

            for (int j = 0; j < choiceGroupNames.size(); j++) {
                String choiceGroupName = choiceGroupNames.get(j);
                List<String> options = CHOICE_GROUPS.get(choiceGroupName);

                // Use bit j to determine which option to choose
                int optionIndex = (i >> j) & 1;
                String selectedOption = options.get(optionIndex);

                permutation.put(choiceGroupName, selectedOption);
            }

            permutations.add(permutation);
        }

        return permutations;
    }

    /**
     * Generate a specific permutation based on index
     */
    public Map<String, String> generateSpecificPermutation(int index) {
        Map<String, String> permutation = new HashMap<>();
        List<String> choiceGroupNames = new ArrayList<>(CHOICE_GROUPS.keySet());

        for (int j = 0; j < choiceGroupNames.size(); j++) {
            String choiceGroupName = choiceGroupNames.get(j);
            List<String> options = CHOICE_GROUPS.get(choiceGroupName);

            int optionIndex = (index >> j) & 1;
            String selectedOption = options.get(optionIndex);

            permutation.put(choiceGroupName, selectedOption);
        }

        return permutation;
    }

    /**
     * Generate permutations for a subset of choice groups
     */
    public List<Map<String, String>> generateSubsetPermutations(Set<String> selectedChoiceGroups) {
        List<Map<String, String>> permutations = new ArrayList<>();
        List<String> filteredChoiceGroups = CHOICE_GROUPS.keySet().stream()
                .filter(selectedChoiceGroups::contains)
                .collect(Collectors.toList());

        int totalCombinations = (int) Math.pow(2, filteredChoiceGroups.size());

        for (int i = 0; i < totalCombinations; i++) {
            Map<String, String> permutation = new HashMap<>();

            for (int j = 0; j < filteredChoiceGroups.size(); j++) {
                String choiceGroupName = filteredChoiceGroups.get(j);
                List<String> options = CHOICE_GROUPS.get(choiceGroupName);

                int optionIndex = (i >> j) & 1;
                String selectedOption = options.get(optionIndex);

                permutation.put(choiceGroupName, selectedOption);
            }

            permutations.add(permutation);
        }

        return permutations;
    }

    /**
     * Get all available choice groups
     */
    public Set<String> getAllChoiceGroups() {
        return CHOICE_GROUPS.keySet();
    }

    /**
     * Get options for a specific choice group
     */
    public List<String> getChoiceGroupOptions(String choiceGroupName) {
        return CHOICE_GROUPS.getOrDefault(choiceGroupName, Collections.emptyList());
    }

    /**
     * Get choice groups by category
     */
    public Map<String, List<String>> getChoiceGroupsByCategory() {
        Map<String, List<String>> categorized = new HashMap<>();

        // Agent ID Choice Groups
        List<String> agentGroups = CHOICE_GROUPS.keySet().stream()
                .filter(name -> name.contains("FinInstnId"))
                .collect(Collectors.toList());
        categorized.put("Agent ID Groups", agentGroups);

        // Account ID Choice Groups
        List<String> accountGroups = CHOICE_GROUPS.keySet().stream()
                .filter(name -> name.contains("AcctId"))
                .collect(Collectors.toList());
        categorized.put("Account ID Groups", accountGroups);

        // Party ID Choice Groups
        List<String> partyGroups = CHOICE_GROUPS.keySet().stream()
                .filter(name -> name.contains("Id") && !name.contains("FinInstnId") && !name.contains("AcctId"))
                .collect(Collectors.toList());
        categorized.put("Party ID Groups", partyGroups);

        // Purpose and Document Type Groups
        List<String> otherGroups = CHOICE_GROUPS.keySet().stream()
                .filter(name -> !name.contains("FinInstnId") && !name.contains("AcctId") && !name.contains("Id"))
                .collect(Collectors.toList());
        categorized.put("Other Groups", otherGroups);

        return categorized;
    }

    /**
     * Calculate total permutations for all choice groups
     */
    public long getTotalPermutations() {
        return (long) Math.pow(2, CHOICE_GROUPS.size());
    }

    /**
     * Calculate permutations for a subset
     */
    public long getSubsetPermutations(Set<String> selectedGroups) {
        return (long) Math.pow(2, selectedGroups.size());
    }

    /**
     * Get permutation statistics
     */
    public Map<String, Object> getPermutationStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalChoiceGroups", CHOICE_GROUPS.size());
        stats.put("totalPermutations", getTotalPermutations());
        stats.put("choiceGroups", CHOICE_GROUPS.keySet()); // Add this line
        stats.put("agentIdGroups", CHOICE_GROUPS.keySet().stream()
                .filter(name -> name.contains("FinInstnId")).count());
        stats.put("accountIdGroups", CHOICE_GROUPS.keySet().stream()
                .filter(name -> name.contains("AcctId")).count());
        stats.put("partyIdGroups", CHOICE_GROUPS.keySet().stream()
                .filter(name -> name.contains("Id") && !name.contains("FinInstnId") && !name.contains("AcctId"))
                .count());

        return stats;
    }

}
