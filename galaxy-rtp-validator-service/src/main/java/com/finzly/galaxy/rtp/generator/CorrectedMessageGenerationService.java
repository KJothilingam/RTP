package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Corrected Message Generation Service implementing the three rules:
 * Rule 1: Auto-select mandatory fields
 * Rule 2: Generate choice group permutations
 * Rule 3: Calculate max combinations
 */
@Service
@Slf4j
public class CorrectedMessageGenerationService {

    @Autowired
    private MandatoryFieldAutoSelector mandatoryFieldSelector;

    @Autowired
    private ChoiceGroupPermutationGenerator permutationGenerator;

    @Autowired
    private MessageCombinationCalculator combinationCalculator;

    /**
     * Generate messages using corrected logic
     */
    public List<GeneratedMessage> generateMessages(Set<String> userSelectedFields, boolean generateMaxCombinations,
            int maxMessages) {
        long startTime = System.currentTimeMillis();

        // Rule 1: Auto-select mandatory fields
        Set<String> requiredFields = mandatoryFieldSelector.selectMandatoryFields(userSelectedFields);

        // Rule 2: Generate choice group permutations
        List<Map<String, String>> permutations;
        if (generateMaxCombinations) {
            permutations = permutationGenerator.generateChoiceGroupPermutations();
        } else {
            // Generate limited permutations for testing
            permutations = generateLimitedPermutations(requiredFields, maxMessages);
        }

        // Generate messages for each permutation with unique tag combinations
        List<GeneratedMessage> messages = new ArrayList<>();
        Set<String> usedTagCombinations = new HashSet<>();
        Set<String> usedStructuralSignatures = new HashSet<>();

        for (int i = 0; i < permutations.size(); i++) {
            Map<String, String> permutation = permutations.get(i);

            // Create unique tag combination signature
            String tagCombinationSignature = createTagCombinationSignature(requiredFields, permutation);

            // Create structural signature (excluding unique IDs)
            String structuralSignature = createStructuralSignature(requiredFields, permutation);

            // Ensure uniqueness - skip if combination already used
            if (usedTagCombinations.contains(tagCombinationSignature) ||
                    usedStructuralSignatures.contains(structuralSignature)) {
                log.debug("Skipping duplicate combination - Tag: {}, Structural: {}",
                        tagCombinationSignature, structuralSignature);
                continue;
            }

            usedTagCombinations.add(tagCombinationSignature);
            usedStructuralSignatures.add(structuralSignature);

            GeneratedMessage message = generateMessageWithPermutation(requiredFields, permutation, i);
            if (message != null) {
                // Add detailed test case information
                message.setTestCaseDetails(createTestCaseDetails(requiredFields, permutation, i));
                message.setTagCombinationSignature(tagCombinationSignature);
                message.setStructuralSignature(structuralSignature);
                messages.add(message);
            }
        }

        long processingTime = System.currentTimeMillis() - startTime;

        // Add processing time to each message
        messages.forEach(msg -> {
            Map<String, Object> metadata = new HashMap<>();
            metadata.put("processingTimeMs", processingTime);
            metadata.put("totalPermutations", permutations.size());
            msg.setMetadata(metadata);
        });

        return messages;
    }

    /**
     * Generate limited permutations for testing with structural uniqueness
     */
    private List<Map<String, String>> generateLimitedPermutations(Set<String> requiredFields, int limit) {
        List<Map<String, String>> limitedPermutations = new ArrayList<>();
        Set<String> usedStructuralSignatures = new HashSet<>();
        Set<String> usedTagCombinations = new HashSet<>();

        // Get ALL choice groups that should be permuted based on the three rules
        Set<String> relevantChoiceGroups = getAllRelevantChoiceGroups(requiredFields);
        log.info("Relevant choice groups for fields {}: {}", requiredFields, relevantChoiceGroups);

        // Generate permutations for all relevant choice groups
        List<Map<String, String>> relevantPermutations = generateRelevantPermutations(relevantChoiceGroups, limit);

        for (Map<String, String> permutation : relevantPermutations) {
            // Create structural signature to ensure uniqueness
            String structuralSignature = createStructuralSignature(requiredFields, permutation);
            String tagCombinationSignature = createTagCombinationSignature(requiredFields, permutation);

            // Only add if both structurally and tag-wise unique
            if (!usedStructuralSignatures.contains(structuralSignature) &&
                    !usedTagCombinations.contains(tagCombinationSignature)) {
                usedStructuralSignatures.add(structuralSignature);
                usedTagCombinations.add(tagCombinationSignature);
                limitedPermutations.add(permutation);

                log.debug("Added unique permutation {}: structural={}, tag={}",
                        limitedPermutations.size(), structuralSignature, tagCombinationSignature);
            }
        }

        log.info("Generated {} unique permutations for relevant choice groups (requested: {})",
                limitedPermutations.size(), limit);

        return limitedPermutations;
    }

    /**
     * Get ALL choice groups that should be permuted based on the three rules
     * Rule 1: Mandatory Field Auto-Selection - include all mandatory descendants
     * Rule 2: Choice Group Permutations - include all choice groups for selected
     * fields
     * Rule 3: Optional Field Combinations - include optional field combinations
     */
    private Set<String> getAllRelevantChoiceGroups(Set<String> requiredFields) {
        Set<String> allRelevantChoiceGroups = new HashSet<>();

        // Get all available choice groups directly
        Set<String> allChoiceGroups = new HashSet<>();
        // Add all known choice groups
        allChoiceGroups.addAll(List.of(
                "PrvsInstgAgt1FinInstnId", "PrvsInstgAgt1AcctId",
                "PrvsInstgAgt2FinInstnId", "PrvsInstgAgt2AcctId",
                "PrvsInstgAgt3FinInstnId", "PrvsInstgAgt3AcctId",
                "IntrmyAgt1FinInstnId", "IntrmyAgt1AcctId",
                "IntrmyAgt2FinInstnId", "IntrmyAgt2AcctId",
                "IntrmyAgt3FinInstnId", "IntrmyAgt3AcctId",
                "DbtrAgtFinInstnId", "DbtrAgtAcctId",
                "CdtrAgtFinInstnId", "CdtrAgtAcctId",
                "DbtrId", "CdtrId", "UltmtDbtrId", "UltmtCdtrId",
                "DbtrAcctId", "CdtrAcctId", "Purp"));

        log.info("All available choice groups: {}", allChoiceGroups);

        // For each required field, find ALL related choice groups
        for (String field : requiredFields) {
            log.info("Processing field: {}", field);

            // Find choice groups that contain this field name or are related to it
            for (String choiceGroup : allChoiceGroups) {
                boolean isRelevant = false;

                // Direct field match
                if (choiceGroup.contains(field)) {
                    isRelevant = true;
                }

                // Agent field patterns
                if (field.startsWith("PrvsInstgAgt") && choiceGroup.startsWith("PrvsInstgAgt")) {
                    isRelevant = true;
                }
                if (field.startsWith("IntrmyAgt") && choiceGroup.startsWith("IntrmyAgt")) {
                    isRelevant = true;
                }
                if (field.equals("DbtrAgt") && choiceGroup.startsWith("DbtrAgt")) {
                    isRelevant = true;
                }
                if (field.equals("CdtrAgt") && choiceGroup.startsWith("CdtrAgt")) {
                    isRelevant = true;
                }

                // Party field patterns
                if ((field.equals("Dbtr") || field.equals("Cdtr") || field.equals("UltmtDbtr")
                        || field.equals("UltmtCdtr"))
                        && choiceGroup.contains("Id") && !choiceGroup.contains("FinInstnId")
                        && !choiceGroup.contains("AcctId")) {
                    isRelevant = true;
                }

                // Account field patterns
                if ((field.equals("DbtrAcct") || field.equals("CdtrAcct")) && choiceGroup.contains("AcctId")) {
                    isRelevant = true;
                }

                // Purpose field
                if (field.equals("Purp") && choiceGroup.equals("Purp")) {
                    isRelevant = true;
                }

                if (isRelevant) {
                    allRelevantChoiceGroups.add(choiceGroup);
                    log.debug("Added relevant choice group: {} for field: {}", choiceGroup, field);
                }
            }
        }

        log.info("Found {} relevant choice groups for fields {}: {}",
                allRelevantChoiceGroups.size(), requiredFields, allRelevantChoiceGroups);

        return allRelevantChoiceGroups;
    }

    /**
     * Get choice groups that are relevant to the selected fields
     */
    private Set<String> getRelevantChoiceGroups(Set<String> requiredFields) {
        Set<String> relevantChoiceGroups = new HashSet<>();

        for (String field : requiredFields) {
            // Check for agent fields and their choice groups
            if (field.startsWith("PrvsInstgAgt") || field.startsWith("IntrmyAgt") ||
                    field.equals("DbtrAgt") || field.equals("CdtrAgt")) {

                // Add FinInstnId choice group
                if (field.startsWith("PrvsInstgAgt")) {
                    String agentNum = field.substring("PrvsInstgAgt".length());
                    relevantChoiceGroups.add("PrvsInstgAgt" + agentNum + "FinInstnId");
                    relevantChoiceGroups.add("PrvsInstgAgt" + agentNum + "AcctId");
                } else if (field.startsWith("IntrmyAgt")) {
                    String agentNum = field.substring("IntrmyAgt".length());
                    relevantChoiceGroups.add("IntrmyAgt" + agentNum + "FinInstnId");
                    relevantChoiceGroups.add("IntrmyAgt" + agentNum + "AcctId");
                } else if (field.equals("DbtrAgt")) {
                    relevantChoiceGroups.add("DbtrAgtFinInstnId");
                    relevantChoiceGroups.add("DbtrAgtAcctId");
                } else if (field.equals("CdtrAgt")) {
                    relevantChoiceGroups.add("CdtrAgtFinInstnId");
                    relevantChoiceGroups.add("CdtrAgtAcctId");
                }
            }

            // Check for party fields and their choice groups
            if (field.equals("Dbtr") || field.equals("Cdtr") || field.equals("UltmtDbtr")
                    || field.equals("UltmtCdtr")) {
                if (field.equals("Dbtr")) {
                    relevantChoiceGroups.add("DbtrId");
                } else if (field.equals("Cdtr")) {
                    relevantChoiceGroups.add("CdtrId");
                } else if (field.equals("UltmtDbtr")) {
                    relevantChoiceGroups.add("UltmtDbtrId");
                } else if (field.equals("UltmtCdtr")) {
                    relevantChoiceGroups.add("UltmtCdtrId");
                }
            }

            // Check for account fields
            if (field.equals("DbtrAcct")) {
                relevantChoiceGroups.add("DbtrAcctId");
            } else if (field.equals("CdtrAcct")) {
                relevantChoiceGroups.add("CdtrAcctId");
            }

            // Check for purpose field
            if (field.equals("Purp")) {
                relevantChoiceGroups.add("Purp");
            }
        }

        return relevantChoiceGroups;
    }

    /**
     * Generate permutations for relevant choice groups only
     * This implements Rule 2: Choice Group Permutations
     * Generates all possible combinations of choice group options
     */
    private List<Map<String, String>> generateRelevantPermutations(Set<String> relevantChoiceGroups, int limit) {
        List<Map<String, String>> permutations = new ArrayList<>();

        if (relevantChoiceGroups.isEmpty()) {
            log.warn("No relevant choice groups found, returning empty permutations");
            return permutations;
        }

        List<String> choiceGroupNames = new ArrayList<>(relevantChoiceGroups);
        int totalCombinations = (int) Math.pow(2, choiceGroupNames.size());
        int maxCombinations = Math.min(limit, totalCombinations);

        log.info("Generating permutations for {} choice groups: {} (total combinations: {}, max: {})",
                choiceGroupNames.size(), choiceGroupNames, totalCombinations, maxCombinations);

        for (int i = 0; i < maxCombinations; i++) {
            Map<String, String> permutation = new HashMap<>();

            for (int j = 0; j < choiceGroupNames.size(); j++) {
                String choiceGroupName = choiceGroupNames.get(j);
                List<String> options = permutationGenerator.getChoiceGroupOptions(choiceGroupName);

                if (options != null && !options.isEmpty()) {
                    // Use binary representation to select option
                    int optionIndex = (i >> j) & 1;
                    if (optionIndex < options.size()) {
                        permutation.put(choiceGroupName, options.get(optionIndex));
                        log.debug("Choice group {}: selected option {} (index {})",
                                choiceGroupName, options.get(optionIndex), optionIndex);
                    }
                } else {
                    log.warn("No options found for choice group: {}", choiceGroupName);
                }
            }

            permutations.add(permutation);
            log.debug("Generated permutation {}: {}", i + 1, permutation);
        }

        log.info("Final permutations generated: {}", permutations.size());
        for (int i = 0; i < Math.min(permutations.size(), 3); i++) {
            log.info("Sample permutation {}: {}", i + 1, permutations.get(i));
        }

        log.info("Generated {} permutations for {} choice groups", permutations.size(), choiceGroupNames.size());
        return permutations;
    }

    /**
     * Generate a single message with specific permutation
     */
    private GeneratedMessage generateMessageWithPermutation(Set<String> requiredFields, Map<String, String> permutation,
            int messageIndex) {
        // Build XML content based on required fields and permutation
        String xmlContent = buildXmlContent(requiredFields, permutation);

        // Create metadata
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("permutationIndex", messageIndex);
        metadata.put("totalFields", requiredFields.size());
        metadata.put("choiceGroupSelections", permutation.size());

        GeneratedMessage message = new GeneratedMessage(messageIndex, xmlContent, permutation, requiredFields);
        message.setMetadata(metadata);

        return message;
    }

    /**
     * Build XML content based on fields and permutation
     */
    private String buildXmlContent(Set<String> requiredFields, Map<String, String> permutation) {
        StringBuilder xml = new StringBuilder();

        // XML Header
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<Document xmlns=\"urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08\">\n");

        // Group Header
        xml.append(buildGroupHeader(requiredFields));

        // Credit Transfer Information
        xml.append(buildCreditTransferInfo(requiredFields, permutation));

        // Close Document
        xml.append("</Document>\n");

        return xml.toString();
    }

    /**
     * Build Group Header section
     */
    private String buildGroupHeader(Set<String> requiredFields) {
        StringBuilder xml = new StringBuilder();

        xml.append("  <FITOFICstmrCdtTrf>\n");
        xml.append("    <GrpHdr>\n");
        xml.append("      <MsgId>MSG").append(System.currentTimeMillis()).append("</MsgId>\n");
        xml.append("      <CreDtTm>").append(new Date().toString()).append("</CreDtTm>\n");
        xml.append("      <NbOfTxs>1</NbOfTxs>\n");
        xml.append("      <SttlmInf>\n");
        xml.append("        <SttlmMtd>INDA</SttlmMtd>\n");
        xml.append("      </SttlmInf>\n");
        xml.append("    </GrpHdr>\n");

        return xml.toString();
    }

    /**
     * Build Credit Transfer Information section
     */
    private String buildCreditTransferInfo(Set<String> requiredFields, Map<String, String> permutation) {
        StringBuilder xml = new StringBuilder();

        xml.append("    <CdtTrfTxInf>\n");
        xml.append("      <PmtId>\n");
        xml.append("        <TxId>TXN").append(System.currentTimeMillis()).append("</TxId>\n");
        xml.append("      </PmtId>\n");
        xml.append("      <IntrBkSttlmAmt Ccy=\"USD\">100.00</IntrBkSttlmAmt>\n");

        // Generate agents based on permutation
        generateAgents(xml, requiredFields, permutation);

        // Generate parties
        generateParties(xml, requiredFields, permutation);

        // Generate purpose
        generatePurpose(xml, requiredFields, permutation);

        xml.append("    </CdtTrfTxInf>\n");
        xml.append("  </FITOFICstmrCdtTrf>\n");

        return xml.toString();
    }

    /**
     * Generate agent sections based on permutation
     */
    private void generateAgents(StringBuilder xml, Set<String> requiredFields, Map<String, String> permutation) {
        // Previous Instructing Agents
        for (int i = 1; i <= 3; i++) {
            if (requiredFields.contains("PrvsInstgAgt" + i)) {
                generatePreviousInstructingAgent(xml, i, permutation);
            }
        }

        // Intermediary Agents
        for (int i = 1; i <= 3; i++) {
            if (requiredFields.contains("IntrmyAgt" + i)) {
                generateIntermediaryAgent(xml, i, permutation);
            }
        }

        // Debtor Agent
        if (requiredFields.contains("DbtrAgt")) {
            generateDebtorAgent(xml, permutation);
        }

        // Creditor Agent
        if (requiredFields.contains("CdtrAgt")) {
            generateCreditorAgent(xml, permutation);
        }
    }

    /**
     * Generate Previous Instructing Agent
     */
    private void generatePreviousInstructingAgent(StringBuilder xml, int agentNumber, Map<String, String> permutation) {
        String agentName = "PrvsInstgAgt" + agentNumber;
        xml.append("      <").append(agentName).append(">\n");

        // Financial Institution ID
        String finInstnIdChoice = permutation.get(agentName + "FinInstnId");
        if ("BICFI".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <BICFI>TESTBIC").append(agentNumber).append("</BICFI>\n");
            xml.append("        </FinInstnId>\n");
        } else if ("ClrSysMmbId".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <ClrSysMmbId>\n");
            xml.append("            <MmbId>MEMBER").append(agentNumber).append("</MmbId>\n");
            xml.append("          </ClrSysMmbId>\n");
            xml.append("        </FinInstnId>\n");
        }

        // Account ID
        String acctIdChoice = permutation.get(agentName + "AcctId");
        if ("IBAN".equals(acctIdChoice)) {
            xml.append("        <AcctId>\n");
            xml.append("          <IBAN>US").append(agentNumber).append("12345678901234567890</IBAN>\n");
            xml.append("        </AcctId>\n");
        } else if ("Othr".equals(acctIdChoice)) {
            xml.append("        <AcctId>\n");
            xml.append("          <Othr>\n");
            xml.append("            <Id>ACCT").append(agentNumber).append("</Id>\n");
            xml.append("          </Othr>\n");
            xml.append("        </AcctId>\n");
        }

        xml.append("      </").append(agentName).append(">\n");
    }

    /**
     * Generate Intermediary Agent
     */
    private void generateIntermediaryAgent(StringBuilder xml, int agentNumber, Map<String, String> permutation) {
        String agentName = "IntrmyAgt" + agentNumber;
        xml.append("      <").append(agentName).append(">\n");

        // Similar structure to Previous Instructing Agent
        String finInstnIdChoice = permutation.get(agentName + "FinInstnId");
        if ("BICFI".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <BICFI>INTBIC").append(agentNumber).append("</BICFI>\n");
            xml.append("        </FinInstnId>\n");
        } else if ("ClrSysMmbId".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <ClrSysMmbId>\n");
            xml.append("            <MmbId>INTMEMBER").append(agentNumber).append("</MmbId>\n");
            xml.append("          </ClrSysMmbId>\n");
            xml.append("        </FinInstnId>\n");
        }

        xml.append("      </").append(agentName).append(">\n");
    }

    /**
     * Generate Debtor Agent
     */
    private void generateDebtorAgent(StringBuilder xml, Map<String, String> permutation) {
        xml.append("      <DbtrAgt>\n");

        String finInstnIdChoice = permutation.get("DbtrAgtFinInstnId");
        if ("BICFI".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <BICFI>DBTRBIC</BICFI>\n");
            xml.append("        </FinInstnId>\n");
        } else if ("ClrSysMmbId".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <ClrSysMmbId>\n");
            xml.append("            <MmbId>DBTRMEMBER</MmbId>\n");
            xml.append("          </ClrSysMmbId>\n");
            xml.append("        </FinInstnId>\n");
        }

        // Add Account ID based on permutation
        String acctIdChoice = permutation.get("DbtrAgtAcctId");
        if ("IBAN".equals(acctIdChoice)) {
            xml.append("        <AcctId>\n");
            xml.append("          <IBAN>US01DBTR12345678901234567890</IBAN>\n");
            xml.append("        </AcctId>\n");
        } else if ("Othr".equals(acctIdChoice)) {
            xml.append("        <AcctId>\n");
            xml.append("          <Othr>\n");
            xml.append("            <Id>DBTRACCT</Id>\n");
            xml.append("          </Othr>\n");
            xml.append("        </AcctId>\n");
        }

        xml.append("      </DbtrAgt>\n");
    }

    /**
     * Generate Creditor Agent
     */
    private void generateCreditorAgent(StringBuilder xml, Map<String, String> permutation) {
        xml.append("      <CdtrAgt>\n");

        String finInstnIdChoice = permutation.get("CdtrAgtFinInstnId");
        if ("BICFI".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <BICFI>CDTRBIC</BICFI>\n");
            xml.append("        </FinInstnId>\n");
        } else if ("ClrSysMmbId".equals(finInstnIdChoice)) {
            xml.append("        <FinInstnId>\n");
            xml.append("          <ClrSysMmbId>\n");
            xml.append("            <MmbId>CDTRMEMBER</MmbId>\n");
            xml.append("          </ClrSysMmbId>\n");
            xml.append("        </FinInstnId>\n");
        }

        // Add Account ID based on permutation
        String acctIdChoice = permutation.get("CdtrAgtAcctId");
        if ("IBAN".equals(acctIdChoice)) {
            xml.append("        <AcctId>\n");
            xml.append("          <IBAN>US01CDTR12345678901234567890</IBAN>\n");
            xml.append("        </AcctId>\n");
        } else if ("Othr".equals(acctIdChoice)) {
            xml.append("        <AcctId>\n");
            xml.append("          <Othr>\n");
            xml.append("            <Id>CDTRACCT</Id>\n");
            xml.append("          </Othr>\n");
            xml.append("        </AcctId>\n");
        }

        xml.append("      </CdtrAgt>\n");
    }

    /**
     * Generate parties (Debtor, Creditor, etc.)
     */
    private void generateParties(StringBuilder xml, Set<String> requiredFields, Map<String, String> permutation) {
        // Debtor
        if (requiredFields.contains("Dbtr")) {
            xml.append("      <Dbtr>\n");

            String dbtrIdChoice = permutation.get("DbtrId");
            if ("OrgId".equals(dbtrIdChoice)) {
                xml.append("        <Id>\n");
                xml.append("          <OrgId>\n");
                xml.append("            <LEI>DEUTDEFF</LEI>\n");
                xml.append("          </OrgId>\n");
                xml.append("        </Id>\n");
            } else if ("PrvtId".equals(dbtrIdChoice)) {
                xml.append("        <Id>\n");
                xml.append("          <PrvtId>\n");
                xml.append("            <DtAndPlcOfBirth>\n");
                xml.append("              <BirthDt>1990-01-01</BirthDt>\n");
                xml.append("              <CityOfBirth>New York</CityOfBirth>\n");
                xml.append("              <CtryOfBirth>US</CtryOfBirth>\n");
                xml.append("            </DtAndPlcOfBirth>\n");
                xml.append("          </PrvtId>\n");
                xml.append("        </Id>\n");
            }

            xml.append("        <Nm>Debtor Name</Nm>\n");
            xml.append("      </Dbtr>\n");
        }

        // Creditor
        if (requiredFields.contains("Cdtr")) {
            xml.append("      <Cdtr>\n");

            String cdtrIdChoice = permutation.get("CdtrId");
            if ("OrgId".equals(cdtrIdChoice)) {
                xml.append("        <Id>\n");
                xml.append("          <OrgId>\n");
                xml.append("            <LEI>DEUTDEFF</LEI>\n");
                xml.append("          </OrgId>\n");
                xml.append("        </Id>\n");
            } else if ("PrvtId".equals(cdtrIdChoice)) {
                xml.append("        <Id>\n");
                xml.append("          <PrvtId>\n");
                xml.append("            <DtAndPlcOfBirth>\n");
                xml.append("              <BirthDt>1990-01-01</BirthDt>\n");
                xml.append("              <CityOfBirth>New York</CityOfBirth>\n");
                xml.append("              <CtryOfBirth>US</CtryOfBirth>\n");
                xml.append("            </DtAndPlcOfBirth>\n");
                xml.append("          </PrvtId>\n");
                xml.append("        </Id>\n");
            }

            xml.append("        <Nm>Creditor Name</Nm>\n");
            xml.append("      </Cdtr>\n");
        }
    }

    /**
     * Generate purpose section
     */
    private void generatePurpose(StringBuilder xml, Set<String> requiredFields, Map<String, String> permutation) {
        if (requiredFields.contains("Purp")) {
            xml.append("      <Purp>\n");
            String purposeChoice = permutation.get("Purp");
            if ("Cd".equals(purposeChoice)) {
                xml.append("        <Cd>SUPP</Cd>\n");
            } else if ("Prtry".equals(purposeChoice)) {
                xml.append("        <Prtry>Custom Purpose</Prtry>\n");
            }
            xml.append("      </Purp>\n");
        }
    }

    /**
     * Get max combination statistics
     */
    public Map<String, Object> getMaxCombinationStatistics() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("theoreticalMax", combinationCalculator.calculateMaxCombinations());
        stats.put("choiceGroupMax", combinationCalculator.calculateChoiceGroupCombinations());
        stats.put("practicalMax", combinationCalculator.getPracticalMaxCombinations());
        stats.put("formula", combinationCalculator.getFormula());
        stats.put("choiceGroupBreakdown", combinationCalculator.getChoiceGroupBreakdown());
        stats.put("permutationStats", permutationGenerator.getPermutationStatistics());

        return stats;
    }

    /**
     * Create unique tag combination signature
     */
    private String createTagCombinationSignature(Set<String> requiredFields, Map<String, String> permutation) {
        StringBuilder signature = new StringBuilder();

        // Sort fields for consistent signature
        List<String> sortedFields = new ArrayList<>(requiredFields);
        Collections.sort(sortedFields);

        for (String field : sortedFields) {
            signature.append(field).append(":");
            String choice = permutation.get(field);
            if (choice != null) {
                signature.append(choice);
            }
            signature.append("|");
        }

        return signature.toString();
    }

    /**
     * Create structural signature (excluding unique IDs like MsgId, TxId)
     * This ensures messages have different structural content, not just different
     * IDs
     */
    private String createStructuralSignature(Set<String> requiredFields, Map<String, String> permutation) {
        StringBuilder signature = new StringBuilder();

        // Sort fields for consistent signature
        List<String> sortedFields = new ArrayList<>(requiredFields);
        Collections.sort(sortedFields);

        for (String field : sortedFields) {
            // Skip unique ID fields that don't affect structure
            if (field.contains("MsgId") || field.contains("TxId") || field.contains("CreDtTm")) {
                continue;
            }

            signature.append(field).append(":");
            String choice = permutation.get(field);
            if (choice != null) {
                signature.append(choice);
            }
            signature.append("|");
        }

        return signature.toString();
    }

    /**
     * Create detailed test case information
     */
    private Map<String, Object> createTestCaseDetails(Set<String> requiredFields, Map<String, String> permutation,
            int messageIndex) {
        Map<String, Object> testCaseDetails = new HashMap<>();

        testCaseDetails.put("testCaseId", "TC_" + String.format("%06d", messageIndex + 1));
        testCaseDetails.put("messageIndex", messageIndex + 1);
        testCaseDetails.put("generatedAt", java.time.LocalDateTime.now().toString());

        // Tag structure analysis
        Map<String, Object> tagStructure = new HashMap<>();
        tagStructure.put("totalFields", requiredFields.size());
        tagStructure.put("includedFields", new ArrayList<>(requiredFields));

        // Choice group analysis
        Map<String, Object> choiceGroupAnalysis = new HashMap<>();
        for (Map.Entry<String, String> entry : permutation.entrySet()) {
            choiceGroupAnalysis.put(entry.getKey(), entry.getValue());
        }
        tagStructure.put("choiceGroupSelections", choiceGroupAnalysis);

        // Uniqueness indicators
        Map<String, Object> uniqueness = new HashMap<>();
        uniqueness.put("isUnique", true);
        uniqueness.put("tagCombinationSignature", createTagCombinationSignature(requiredFields, permutation));
        uniqueness.put("structuralSignature", createStructuralSignature(requiredFields, permutation));
        uniqueness.put("permutationHash", permutation.hashCode());

        testCaseDetails.put("tagStructure", tagStructure);
        testCaseDetails.put("uniqueness", uniqueness);

        // Test case description
        testCaseDetails.put("description", "Test Case " + (messageIndex + 1) + " - Unique tag combination with " +
                requiredFields.size() + " fields and " + permutation.size() + " choice group selections");

        return testCaseDetails;
    }

    /**
     * Test method to verify universal "Or" logic for all tags
     * This method can be called to test the three rules implementation
     */
    public Map<String, Object> testUniversalOrLogic(Set<String> selectedFields, int maxMessages) {
        Map<String, Object> testResults = new HashMap<>();

        try {
            log.info("Testing universal Or logic for fields: {}", selectedFields);

            // Rule 1: Mandatory Field Auto-Selection
            Set<String> requiredFields = mandatoryFieldSelector.selectMandatoryFields(selectedFields);
            log.info("Rule 1 - Required fields after auto-selection: {}", requiredFields);

            // Rule 2: Get all relevant choice groups
            Set<String> relevantChoiceGroups = getAllRelevantChoiceGroups(requiredFields);
            log.info("Rule 2 - Relevant choice groups: {}", relevantChoiceGroups);

            // Rule 3: Generate permutations
            List<Map<String, String>> permutations = generateRelevantPermutations(relevantChoiceGroups, maxMessages);
            log.info("Rule 3 - Generated {} permutations", permutations.size());

            // Generate test messages
            List<GeneratedMessage> messages = new ArrayList<>();
            for (int i = 0; i < Math.min(permutations.size(), maxMessages); i++) {
                Map<String, String> permutation = permutations.get(i);
                GeneratedMessage message = generateMessageWithPermutation(requiredFields, permutation, i);
                if (message != null) {
                    messages.add(message);
                }
            }

            // Build test results
            testResults.put("selectedFields", selectedFields);
            testResults.put("requiredFields", requiredFields);
            testResults.put("relevantChoiceGroups", relevantChoiceGroups);
            testResults.put("totalPermutations", permutations.size());
            testResults.put("generatedMessages", messages.size());
            testResults.put("messages", messages);
            testResults.put("success", true);

            log.info("Universal Or logic test completed successfully. Generated {} messages with {} choice groups",
                    messages.size(), relevantChoiceGroups.size());

        } catch (Exception e) {
            log.error("Error testing universal Or logic: {}", e.getMessage(), e);
            testResults.put("success", false);
            testResults.put("error", e.getMessage());
        }

        return testResults;
    }
}
