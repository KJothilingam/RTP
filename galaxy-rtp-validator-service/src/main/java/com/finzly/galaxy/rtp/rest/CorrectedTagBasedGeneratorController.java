package com.finzly.galaxy.rtp.rest;

import com.finzly.galaxy.rtp.generator.*;
import com.finzly.galaxy.rtp.generator.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * REST Controller for corrected message generation with three rules
 * implementation
 */
@RestController
@RequestMapping("/api/rtp-message")
@CrossOrigin(origins = "*")
@Slf4j
public class CorrectedTagBasedGeneratorController {

    @Autowired
    private CorrectedMessageGenerationService correctedGenerationService;

    @Autowired
    private ExcelExportService excelExportService;

    @Autowired
    private MessageCombinationCalculator combinationCalculator;

    @Autowired
    private ChoiceGroupPermutationGenerator permutationGenerator;

    @Autowired
    private MandatoryFieldAutoSelector mandatoryFieldSelector;

    /**
     * Generate messages using corrected logic
     * POST /api/rtp-message/generate-corrected
     */
    @PostMapping("/generate-corrected")
    public ResponseEntity<CorrectedGenerationResponse> generateCorrectedMessages(
            @RequestBody CorrectedGenerationRequest request) {

        try {
            long startTime = System.currentTimeMillis();

            // Generate messages using corrected logic
            List<GeneratedMessage> messages = correctedGenerationService.generateMessages(
                    request.getSelectedFields(),
                    request.isGenerateMaxCombinations(),
                    request.getMaxMessages());

            // Calculate statistics
            Map<String, Object> statistics = correctedGenerationService.getMaxCombinationStatistics();

            // Create response
            CorrectedGenerationResponse response = new CorrectedGenerationResponse();
            response.setMessages(messages);
            response.setTotalGenerated(messages.size());
            response.setMaxPossibleCombinations(combinationCalculator.getPracticalMaxCombinations());
            response.setFormula(combinationCalculator.getFormula());
            response.setStatistics(statistics);
            response.setGenerationMethod("Corrected Logic with Three Rules");
            response.setProcessingTimeMs(System.currentTimeMillis() - startTime);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // Return error response
            CorrectedGenerationResponse errorResponse = new CorrectedGenerationResponse();
            errorResponse.setTotalGenerated(0);
            errorResponse.setFormula("Error: " + e.getMessage());
            errorResponse.setGenerationMethod("Error");
            errorResponse.setProcessingTimeMs(0);

            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Get maximum combination calculations
     * GET /api/rtp-message/max-combinations
     */
    @GetMapping("/max-combinations")
    public ResponseEntity<MaxCombinationResponse> getMaxCombinations() {
        try {
            MaxCombinationResponse response = new MaxCombinationResponse();

            // Calculate theoretical max
            BigInteger theoreticalMax = combinationCalculator.calculateMaxCombinations();
            response.setTheoreticalMaxCombinations(theoreticalMax);

            // Calculate choice group max
            BigInteger choiceGroupMax = combinationCalculator.calculateChoiceGroupCombinations();
            response.setChoiceGroupMaxCombinations(choiceGroupMax);

            // Calculate practical max
            int practicalMax = combinationCalculator.getPracticalMaxCombinations();
            response.setPracticalMaxCombinations(practicalMax);

            // Set formula
            response.setFormula(combinationCalculator.getFormula());

            // Set breakdown
            Map<String, Object> breakdown = new HashMap<>();
            breakdown.put("choiceGroupBreakdown", combinationCalculator.getChoiceGroupBreakdown());
            breakdown.put("permutationStatistics", permutationGenerator.getPermutationStatistics());
            response.setBreakdown(breakdown);

            // Set choice group statistics
            response.setChoiceGroupStatistics(permutationGenerator.getPermutationStatistics());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            MaxCombinationResponse errorResponse = new MaxCombinationResponse();
            errorResponse.setFormula("Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Get choice group information
     * GET /api/rtp-message/choice-groups
     */
    @GetMapping("/choice-groups")
    public ResponseEntity<Map<String, Object>> getChoiceGroups() {
        try {
            Map<String, Object> response = new HashMap<>();

            response.put("allChoiceGroups", permutationGenerator.getAllChoiceGroups());
            response.put("choiceGroupsByCategory", permutationGenerator.getChoiceGroupsByCategory());
            response.put("totalPermutations", permutationGenerator.getTotalPermutations());
            response.put("statistics", permutationGenerator.getPermutationStatistics());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Get mandatory field information
     * GET /api/rtp-message/mandatory-fields
     */
    @GetMapping("/mandatory-fields")
    public ResponseEntity<Map<String, Object>> getMandatoryFields() {
        try {
            Map<String, Object> response = new HashMap<>();

            response.put("allMandatoryFields", mandatoryFieldSelector.getAllMandatoryFields());
            response.put("totalMandatoryFields", mandatoryFieldSelector.getAllMandatoryFields().size());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Validate user selections and get corrected selections
     * POST /api/rtp-message/validate-selections
     */
    @PostMapping("/validate-selections")
    public ResponseEntity<Map<String, Object>> validateSelections(
            @RequestBody Map<String, Set<String>> request) {

        try {
            Set<String> userSelections = request.get("selectedFields");
            if (userSelections == null) {
                userSelections = Set.of();
            }

            // Validate and correct selections
            Set<String> correctedSelections = mandatoryFieldSelector.validateAndCorrectSelections(userSelections);

            Map<String, Object> response = new HashMap<>();
            response.put("originalSelections", userSelections);
            response.put("correctedSelections", correctedSelections);
            response.put("addedFields", correctedSelections.size() - userSelections.size());
            response.put("totalFields", correctedSelections.size());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Generate specific permutation
     * GET /api/rtp-message/permutation/{index}
     */
    @GetMapping("/permutation/{index}")
    public ResponseEntity<Map<String, Object>> getSpecificPermutation(@PathVariable int index) {
        try {
            Map<String, String> permutation = permutationGenerator.generateSpecificPermutation(index);

            Map<String, Object> response = new HashMap<>();
            response.put("permutationIndex", index);
            response.put("permutation", permutation);
            response.put("totalChoices", permutation.size());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Get system statistics
     * GET /api/rtp-message/statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getSystemStatistics() {
        try {
            Map<String, Object> response = new HashMap<>();

            // Combination statistics
            response.put("combinationStats", correctedGenerationService.getMaxCombinationStatistics());

            // Choice group statistics
            response.put("choiceGroupStats", permutationGenerator.getPermutationStatistics());

            // Mandatory field statistics
            Map<String, Object> mandatoryStats = new HashMap<>();
            mandatoryStats.put("totalMandatoryFields", mandatoryFieldSelector.getAllMandatoryFields().size());
            mandatoryStats.put("allMandatoryFields", mandatoryFieldSelector.getAllMandatoryFields());
            response.put("mandatoryFieldStats", mandatoryStats);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Export test case details to Excel
     */
    @PostMapping("/export-excel")
    public ResponseEntity<byte[]> exportTestCaseDetailsToExcel(@RequestBody CorrectedGenerationRequest request) {
        try {
            // Generate messages with corrected logic
            List<GeneratedMessage> messages = correctedGenerationService.generateMessages(
                    request.getSelectedFields(),
                    request.isGenerateMaxCombinations(),
                    request.getMaxMessages());

            // Export to Excel
            byte[] excelData = excelExportService.exportTestCaseDetailsToExcel(messages);

            // Set response headers for Excel download
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "test_case_details.xlsx");

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(excelData);

        } catch (Exception e) {
            log.error("Error exporting test case details to Excel: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body(null);
        }
    }

    /**
     * Get test case details for a specific message
     */
    @GetMapping("/test-case/{messageIndex}")
    public ResponseEntity<Map<String, Object>> getTestCaseDetails(@PathVariable int messageIndex) {
        try {
            // This would typically fetch from a stored message or regenerate
            // For now, we'll return a placeholder response
            Map<String, Object> response = new HashMap<>();
            response.put("testCaseId", "TC_" + String.format("%06d", messageIndex));
            response.put("messageIndex", messageIndex);
            response.put("description", "Test Case " + messageIndex + " - Unique tag combination");
            response.put("isUnique", true);
            response.put("generatedAt", java.time.LocalDateTime.now().toString());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error getting test case details: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body(null);
        }
    }

    /**
     * Test universal "Or" logic for all tags
     * POST /api/rtp-message/test-universal-or
     */
    @PostMapping("/test-universal-or")
    public ResponseEntity<Map<String, Object>> testUniversalOrLogic(@RequestBody Map<String, Object> request) {
        try {
            Set<String> selectedFields = new HashSet<>((List<String>) request.get("selectedFields"));
            int maxMessages = (Integer) request.getOrDefault("maxMessages", 4);

            log.info("Testing universal Or logic for fields: {} with max messages: {}", selectedFields, maxMessages);

            Map<String, Object> testResults = correctedGenerationService.testUniversalOrLogic(selectedFields,
                    maxMessages);

            return ResponseEntity.ok(testResults);
        } catch (Exception e) {
            log.error("Error testing universal Or logic: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }
}
