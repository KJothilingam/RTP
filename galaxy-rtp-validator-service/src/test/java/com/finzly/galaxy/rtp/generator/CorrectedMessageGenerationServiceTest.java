package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.dto.CorrectedGenerationRequest;
import com.finzly.galaxy.rtp.generator.dto.CorrectedGenerationResponse;
import com.finzly.galaxy.rtp.generator.dto.GeneratedMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for CorrectedMessageGenerationService
 */
@SpringBootTest
public class CorrectedMessageGenerationServiceTest {

    @Autowired
    private CorrectedMessageGenerationService correctedGenerationService;

    @Autowired
    private MessageCombinationCalculator combinationCalculator;

    @Autowired
    private ChoiceGroupPermutationGenerator permutationGenerator;

    @Autowired
    private MandatoryFieldAutoSelector mandatoryFieldSelector;

    @Test
    public void testMessageCombinationCalculator() {
        // Test theoretical max combinations
        var theoreticalMax = combinationCalculator.calculateMaxCombinations();
        assertNotNull(theoreticalMax);
        assertTrue(theoreticalMax.compareTo(java.math.BigInteger.ZERO) > 0);

        // Test choice group combinations
        var choiceGroupMax = combinationCalculator.calculateChoiceGroupCombinations();
        assertNotNull(choiceGroupMax);
        assertEquals(16777216, choiceGroupMax.intValue()); // 2^24

        // Test practical max
        int practicalMax = combinationCalculator.getPracticalMaxCombinations();
        assertEquals(16777216, practicalMax);

        // Test formula
        String formula = combinationCalculator.getFormula();
        assertNotNull(formula);
        assertTrue(formula.contains("2^24"));
    }

    @Test
    public void testChoiceGroupPermutationGenerator() {
        // Test total permutations
        long totalPermutations = permutationGenerator.getTotalPermutations();
        assertEquals(16777216, totalPermutations); // 2^24

        // Test specific permutation generation
        var permutation = permutationGenerator.generateSpecificPermutation(0);
        assertNotNull(permutation);
        assertFalse(permutation.isEmpty());

        // Test choice groups
        var allChoiceGroups = permutationGenerator.getAllChoiceGroups();
        assertNotNull(allChoiceGroups);
        assertFalse(allChoiceGroups.isEmpty());

        // Test statistics
        var stats = permutationGenerator.getPermutationStatistics();
        assertNotNull(stats);
        assertTrue(stats.containsKey("totalChoiceGroups"));
    }

    @Test
    public void testMandatoryFieldAutoSelector() {
        // Test with sample selections
        Set<String> userSelections = Set.of("PrvsInstgAgt1", "DbtrAgt");

        var requiredFields = mandatoryFieldSelector.selectMandatoryFields(userSelections);
        assertNotNull(requiredFields);
        assertTrue(requiredFields.containsAll(userSelections));

        // Test validation and correction
        var correctedSelections = mandatoryFieldSelector.validateAndCorrectSelections(userSelections);
        assertNotNull(correctedSelections);
        assertTrue(correctedSelections.size() >= userSelections.size());
    }

    @Test
    public void testCorrectedMessageGeneration() {
        // Test with sample fields
        Set<String> selectedFields = Set.of("PrvsInstgAgt1", "DbtrAgt", "CdtrAgt");

        // Test limited generation
        var messages = correctedGenerationService.generateMessages(selectedFields, false, 4);
        assertNotNull(messages);
        assertFalse(messages.isEmpty());

        // Verify message structure
        GeneratedMessage firstMessage = messages.get(0);
        assertNotNull(firstMessage);
        assertNotNull(firstMessage.getXmlContent());
        assertNotNull(firstMessage.getChoiceGroupSelections());
        assertNotNull(firstMessage.getIncludedFields());

        // Test statistics
        var stats = correctedGenerationService.getMaxCombinationStatistics();
        assertNotNull(stats);
        assertTrue(stats.containsKey("theoreticalMax"));
        assertTrue(stats.containsKey("choiceGroupMax"));
        assertTrue(stats.containsKey("practicalMax"));
    }

    @Test
    public void testMaxCombinationCalculation() {
        // Test the mathematical formula
        var theoreticalMax = combinationCalculator.calculateMaxCombinations();
        var choiceGroupMax = combinationCalculator.calculateChoiceGroupCombinations();

        // Verify that theoretical max is much larger than choice group max
        assertTrue(theoreticalMax.compareTo(choiceGroupMax) > 0);

        // Test breakdown
        String breakdown = combinationCalculator.getChoiceGroupBreakdown();
        assertNotNull(breakdown);
        assertTrue(breakdown.contains("Agent ID Groups"));
        assertTrue(breakdown.contains("Account ID Groups"));
        assertTrue(breakdown.contains("Party ID Groups"));
    }

    @Test
    public void testChoiceGroupCategories() {
        var categorized = permutationGenerator.getChoiceGroupsByCategory();
        assertNotNull(categorized);

        // Verify categories exist
        assertTrue(categorized.containsKey("Agent ID Groups"));
        assertTrue(categorized.containsKey("Account ID Groups"));
        assertTrue(categorized.containsKey("Party ID Groups"));
        assertTrue(categorized.containsKey("Other Groups"));

        // Verify category sizes
        var agentGroups = categorized.get("Agent ID Groups");
        assertEquals(8, agentGroups.size());

        var accountGroups = categorized.get("Account ID Groups");
        assertEquals(10, accountGroups.size());

        var partyGroups = categorized.get("Party ID Groups");
        assertEquals(4, partyGroups.size());
    }

    @Test
    public void testPermutationGeneration() {
        // Test limited permutations
        var limitedPermutations = permutationGenerator.generateSubsetPermutations(
                Set.of("PrvsInstgAgt1FinInstnId", "DbtrAgtFinInstnId"));
        assertNotNull(limitedPermutations);
        assertEquals(4, limitedPermutations.size()); // 2^2 = 4

        // Test specific permutation
        var specificPermutation = permutationGenerator.generateSpecificPermutation(1);
        assertNotNull(specificPermutation);
        assertFalse(specificPermutation.isEmpty());
    }
}
