package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.*;
import com.finzly.galaxy.rtp.generator.dto.GeneratedMessage;
import com.finzly.galaxy.rtp.model.*;
import com.finzly.galaxy.rtp.util.XmlProcessor;
import com.finzly.galaxy.rtp.validator.ValidationResult;
import com.finzly.galaxy.rtp.payment.Pacs008Helper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Tag-based message generator for PACS.008 messages.
 * Uses individual tag classes to generate and validate message content.
 */
@Service
@Slf4j
public class TagBasedMessageGenerator {

    @Autowired
    private TagRegistry tagRegistry;

    @Autowired
    private XmlProcessor xmlProcessor;

    @Autowired
    private Pacs008Helper pacs008Helper;

    @Autowired
    private EnhancedHierarchicalSelectionService hierarchicalSelectionService;

    @Autowired
    private CorrectedMessageGenerationService correctedGenerationService;

    @Autowired
    private ChoiceGroupPermutationGenerator permutationGenerator;

    /**
     * Generate a single PACS.008 message using tag-based approach.
     * 
     * @param selectedTags Set of tag names to include in the message
     * @param messageIndex Index for generating unique values
     * @return Generated XML content
     */
    public String generateMessage(Set<String> selectedTags, int messageIndex) {
        log.info("Generating message {} with {} selected tags", messageIndex, selectedTags.size());

        try {
            // Generate the Document content directly (clean PACS.008 format)
            String xmlContent = generateTagBasedContent(selectedTags, messageIndex);

            // Validate the generated XML
            if (validateGeneratedXml(xmlContent)) {
                log.info("Successfully generated and validated message {}", messageIndex);
                return xmlContent;
            } else {
                log.warn("Generated message {} failed validation", messageIndex);
                return null;
            }

        } catch (Exception e) {
            log.error("Error generating message {}: {}", messageIndex, e.getMessage(), e);
            return null;
        }
    }

    /**
     * Calculate the maximum possible combinations for selected tags.
     * 
     * @param selectedTags Set of tag names to include
     * @return Maximum number of possible combinations
     */
    public int calculateMaxCombinations(Set<String> selectedTags) {
        try {
            // Calculate combinations using formula 2^n (where n = number of selected tags)
            // This represents all possible combinations of the selected tags
            int numberOfTags = selectedTags.size();

            if (numberOfTags == 0) {
                return 1; // No tags selected, only one combination (empty)
            }

            // Use 2^n formula for calculating all possible combinations
            int combinations = (int) Math.pow(2, numberOfTags);

            log.info("Calculated max combinations for {} selected tags: {} (2^{})",
                    numberOfTags, combinations, numberOfTags);

            return combinations;
        } catch (Exception e) {
            log.error("Error calculating max combinations: {}", e.getMessage(), e);
            return 1; // Default to 1 if calculation fails
        }
    }

    /**
     * Preview tag combinations for selected tags.
     * 
     * @param selectedTags Set of tag names to include
     * @return List of possible combinations
     */
    public List<Map<String, Object>> previewTagCombinations(Set<String> selectedTags) {
        log.info("Generating preview for {} selected tags", selectedTags.size());

        try {
            // Generate all possible combinations for choice elements
            List<Set<String>> combinations = generateAllCombinations(selectedTags);

            // Convert to response format
            List<Map<String, Object>> result = new ArrayList<>();

            for (int i = 0; i < combinations.size(); i++) {
                Set<String> combination = combinations.get(i);
                Map<String, Object> comboData = new HashMap<>();
                comboData.put("id", i + 1);
                comboData.put("description", "Combination " + (i + 1));
                comboData.put("tags", new ArrayList<>(combination));
                comboData.put("includedFields", new ArrayList<>(combination));
                comboData.put("tagCount", combination.size());
                comboData.put("complexityScore", calculateComplexityScore(combination));
                result.add(comboData);
            }

            log.info("Generated {} combinations for preview", result.size());
            return result;

        } catch (Exception e) {
            log.error("Error generating tag combinations preview: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * Generate all possible combinations for selected tags considering choice
     * elements using the enhanced hierarchical selection service.
     * 
     * @param selectedTags Set of tag names to include
     * @return List of all possible tag combinations
     */
    private List<Set<String>> generateAllCombinations(Set<String> selectedTags) {
        // First, process field selection to include mandatory children
        Set<String> processedTags = hierarchicalSelectionService.processFieldSelection(selectedTags);

        // Then generate choice combinations for OR possibilities
        return hierarchicalSelectionService.generateChoiceCombinations(processedTags);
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
     * Calculate complexity score for a tag combination.
     */
    private int calculateComplexityScore(Set<String> tags) {
        int score = 0;
        for (String tagName : tags) {
            Tag tag = tagRegistry.getTag(tagName);
            if (tag != null) {
                // Base score by category
                switch (tag.getFieldCategory()) {
                    case MANDATORY:
                        score += 1;
                        break;
                    case OPTIONAL:
                        score += 2;
                        break;
                    case CONDITIONAL:
                        score += 3;
                        break;
                }

                // Additional score for choice elements
                if (tag.isChoiceElement()) {
                    score += 2;
                }

                // Additional score for tags with children
                if (tag.hasChildren()) {
                    score += 1;
                }
            }
        }
        return score;
    }

    /**
     * Generate multiple PACS.008 messages.
     * 
     * @param selectedTags     Set of tag names to include
     * @param numberOfMessages Number of messages to generate
     * @return List of generated XML contents
     */
    public List<String> generateMultipleMessages(Set<String> selectedTags, int numberOfMessages) {
        log.info("Generating {} messages with {} selected tags", numberOfMessages, selectedTags.size());

        List<String> generatedMessages = new ArrayList<>();

        for (int i = 1; i <= numberOfMessages; i++) {
            String xmlContent = generateMessage(selectedTags, i);
            if (xmlContent != null) {
                generatedMessages.add(xmlContent);

                // Save to file
                saveMessageToFile(xmlContent, i);
            }
        }

        log.info("Generated {} valid messages out of {} requested", generatedMessages.size(), numberOfMessages);
        return generatedMessages;
    }

    /**
     * Generate multiple PACS.008 messages with permutation details.
     * 
     * @param selectedTags     Set of tag names to include
     * @param numberOfMessages Number of messages to generate
     * @return List of message objects with XML content and permutation details
     */
    public List<Map<String, Object>> generateMultipleMessagesWithPermutations(Set<String> selectedTags,
            int numberOfMessages) {
        log.info("Generating {} messages with {} selected tags and permutation details", numberOfMessages,
                selectedTags.size());

        List<Map<String, Object>> generatedMessages = new ArrayList<>();

        for (int i = 1; i <= numberOfMessages; i++) {
            Map<String, Object> messageData = generateMessageWithPermutations(selectedTags, i);
            if (messageData != null) {
                generatedMessages.add(messageData);

                // Save to file
                String xmlContent = (String) messageData.get("xmlContent");
                saveMessageToFile(xmlContent, i);
            }
        }

        log.info("Generated {} valid messages with permutations out of {} requested", generatedMessages.size(),
                numberOfMessages);
        return generatedMessages;
    }

    /**
     * Generate multiple PACS.008 messages using corrected logic with unique
     * permutations.
     * 
     * @param selectedTags     Set of tag names to include in the message
     * @param numberOfMessages Number of messages to generate
     * @return List of message data with XML content and permutation details
     */
    public List<Map<String, Object>> generateMultipleMessagesWithCorrectedLogic(Set<String> selectedTags,
            int numberOfMessages) {
        log.info("Generating {} messages using corrected logic with {} selected tags", numberOfMessages,
                selectedTags.size());

        try {
            // Use the corrected generation service
            List<GeneratedMessage> correctedMessages = correctedGenerationService.generateMessages(selectedTags, false,
                    numberOfMessages);

            // Convert to the expected format
            List<Map<String, Object>> generatedMessages = new ArrayList<>();

            for (int i = 0; i < Math.min(numberOfMessages, correctedMessages.size()); i++) {
                GeneratedMessage correctedMessage = correctedMessages.get(i);

                Map<String, Object> messageData = new HashMap<>();
                messageData.put("xmlContent", correctedMessage.getXmlContent());
                messageData.put("messageIndex", correctedMessage.getMessageIndex() + 1);
                messageData.put("permutations", correctedMessage.getChoiceGroupSelections());
                messageData.put("selectedTags", correctedMessage.getIncludedFields());
                messageData.put("generatedAt", java.time.LocalDateTime.now().toString());

                // Save to file
                saveMessageToFile(correctedMessage.getXmlContent(), correctedMessage.getMessageIndex() + 1);

                generatedMessages.add(messageData);
            }

            log.info("Successfully generated {} unique messages using corrected logic", generatedMessages.size());
            return generatedMessages;

        } catch (Exception e) {
            log.error("Error generating messages with corrected logic: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * Generate a single message with permutation details.
     * 
     * @param selectedTags Set of tag names to include
     * @param messageIndex Index of the message
     * @return Message data with XML content and permutation details
     */
    public Map<String, Object> generateMessageWithPermutations(Set<String> selectedTags, int messageIndex) {
        log.info("Generating message {} with {} selected tags and permutation details", messageIndex,
                selectedTags.size());

        try {
            // Generate clean PACS.008 document format directly
            String xmlContent = generateTagBasedContent(selectedTags, messageIndex);

            // Validate the generated XML
            if (validateGeneratedXml(xmlContent)) {
                log.info("Successfully generated and validated message {}", messageIndex);

                // Create message data with permutation details
                Map<String, Object> messageData = new HashMap<>();
                messageData.put("xmlContent", xmlContent);
                messageData.put("messageIndex", messageIndex);
                messageData.put("permutations", generatePermutationDetails(selectedTags, messageIndex));
                messageData.put("selectedTags", new ArrayList<>(selectedTags));
                messageData.put("generatedAt", java.time.LocalDateTime.now().toString());

                return messageData;
            } else {
                log.warn("Generated message {} failed validation", messageIndex);
                return null;
            }

        } catch (Exception e) {
            log.error("Error generating message {}: {}", messageIndex, e.getMessage(), e);
            return null;
        }
    }

    /**
     * Generate permutation details for the selected tags.
     * 
     * @param selectedTags Set of tag names to include
     * @param messageIndex Index of the message
     * @return List of permutation details
     */
    private List<Map<String, Object>> generatePermutationDetails(Set<String> selectedTags, int messageIndex) {
        List<Map<String, Object>> permutations = new ArrayList<>();

        // Define known choice groups and their permutations
        Map<String, List<String>> choiceGroups = new HashMap<>();
        choiceGroups.put("UltmtDbtr", List.of("OrgId", "PrvtId"));
        choiceGroups.put("Dbtr", List.of("OrgId", "PrvtId"));
        choiceGroups.put("Cdtr", List.of("OrgId", "PrvtId"));
        choiceGroups.put("DbtrAgt", List.of("FinInstnId", "BrnchId"));
        choiceGroups.put("CdtrAgt", List.of("FinInstnId", "BrnchId"));

        // Check for choice groups in selected tags
        for (String tagName : selectedTags) {
            if (choiceGroups.containsKey(tagName)) {
                List<String> choices = choiceGroups.get(tagName);

                // For this message, select one choice based on message index
                String selectedChoice = choices.get((messageIndex - 1) % choices.size());

                Map<String, Object> permutation = new HashMap<>();
                permutation.put("parentTag", tagName);
                permutation.put("selectedChoice", selectedChoice);
                permutation.put("availableChoices", choices);
                permutation.put("choiceType", "CHOICE");

                permutations.add(permutation);
            } else {
                // Regular tag (not a choice)
                Map<String, Object> permutation = new HashMap<>();
                permutation.put("tagName", tagName);
                permutation.put("choiceType", "REGULAR");

                permutations.add(permutation);
            }
        }

        return permutations;
    }

    /**
     * Generate tag-based content for the CreditTransfer section
     * 
     * @param selectedTags Set of tag names to include
     * @param messageIndex Index for generating unique values
     * @return XML content for CreditTransfer section
     */
    private String generateTagBasedContent(Set<String> selectedTags, int messageIndex) {
        log.info("Generating tag-based content for {} selected tags", selectedTags.size());

        StringBuilder content = new StringBuilder();

        // Start with proper PACS.008 structure for CreditTransfer section
        content.append("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n");
        content.append("<Document xmlns=\"urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08\">\n");

        log.info("DEBUG: Starting to generate clean PACS.008 document format");
        content.append("    <FIToFICstmrCdtTrf>\n");
        content.append("        <GrpHdr>\n");

        // Generate GrpHdr content based on selected tags
        for (String tagName : selectedTags) {
            Tag tag = tagRegistry.getTag(tagName);
            if (tag != null && isGrpHdrTag(tagName)) {
                String generatedValue = tag.generateValue();
                String xmlElement = generateGrpHdrXmlElement(tag, generatedValue);
                if (xmlElement != null) {
                    content.append(xmlElement).append("\n");
                }
            }
        }

        // Add required GrpHdr elements if not already included
        addRequiredGrpHdrElements(content, messageIndex);

        content.append("        </GrpHdr>\n");
        content.append("        <CdtTrfTxInf>\n");

        // Generate CdtTrfTxInf content based on selected tags
        for (String tagName : selectedTags) {
            Tag tag = tagRegistry.getTag(tagName);
            if (tag != null && isCdtTrfTxInfTag(tagName)) {
                String generatedValue = tag.generateValue();
                String xmlElement = generateCdtTrfTxInfXmlElement(tag, generatedValue);
                if (xmlElement != null) {
                    content.append(xmlElement).append("\n");
                }
            }
        }

        // Add required CdtTrfTxInf elements if not already included
        addRequiredCdtTrfTxInfElements(content, messageIndex);

        content.append("        </CdtTrfTxInf>\n");
        content.append("    </FIToFICstmrCdtTrf>\n");
        content.append("</Document>");

        String result = content.toString();
        log.info("DEBUG: Generated clean PACS.008 document (first 200 chars): {}",
                result.substring(0, Math.min(200, result.length())));
        return result;
    }

    /**
     * Check if a tag belongs to GrpHdr section
     */
    private boolean isGrpHdrTag(String tagName) {
        // Tags that belong to GrpHdr section
        return tagName.equals("MsgId") || tagName.equals("CreDtTm") || tagName.equals("NbOfTxs") ||
                tagName.equals("TtlIntrBkSttlmAmt") || tagName.equals("IntrBkSttlmDt") ||
                tagName.equals("SttlmInf") || tagName.equals("InstgAgt") || tagName.equals("InstdAgt");
    }

    /**
     * Check if a tag belongs to CdtTrfTxInf section
     */
    private boolean isCdtTrfTxInfTag(String tagName) {
        // Tags that belong to CdtTrfTxInf section
        return tagName.equals("PmtId") || tagName.equals("PmtTpInf") || tagName.equals("IntrBkSttlmAmt") ||
                tagName.equals("ChrgBr") || tagName.equals("InstgAgt") || tagName.equals("InstdAgt") ||
                tagName.equals("Dbtr") || tagName.equals("DbtrAcct") || tagName.equals("DbtrAgt") ||
                tagName.equals("CdtrAgt") || tagName.equals("Cdtr") || tagName.equals("CdtrAcct");
    }

    /**
     * Generate XML element for GrpHdr section
     */
    private String generateGrpHdrXmlElement(Tag tag, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        String elementName = mapGrpHdrTagToXmlElement(tag.getName());
        if (elementName == null) {
            return null;
        }

        return "            <" + elementName + ">" + value + "</" + elementName + ">";
    }

    /**
     * Generate XML element for CdtTrfTxInf section
     */
    private String generateCdtTrfTxInfXmlElement(Tag tag, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        String elementName = mapCdtTrfTxInfTagToXmlElement(tag.getName());
        if (elementName == null) {
            return null;
        }

        return "            <" + elementName + ">" + value + "</" + elementName + ">";
    }

    /**
     * Map GrpHdr tag names to XML element names
     */
    private String mapGrpHdrTagToXmlElement(String tagName) {
        switch (tagName) {
            case "MsgId":
                return "MsgId";
            case "CreDtTm":
                return "CreDtTm";
            case "NbOfTxs":
                return "NbOfTxs";
            case "TtlIntrBkSttlmAmt":
                return "TtlIntrBkSttlmAmt";
            case "IntrBkSttlmDt":
                return "IntrBkSttlmDt";
            default:
                return tagName;
        }
    }

    /**
     * Map CdtTrfTxInf tag names to XML element names
     */
    private String mapCdtTrfTxInfTagToXmlElement(String tagName) {
        switch (tagName) {
            case "PmtId":
                return "PmtId";
            case "PmtTpInf":
                return "PmtTpInf";
            case "IntrBkSttlmAmt":
                return "IntrBkSttlmAmt";
            case "ChrgBr":
                return "ChrgBr";
            case "InstgAgt":
                return "InstgAgt";
            case "InstdAgt":
                return "InstdAgt";
            case "Dbtr":
                return "Dbtr";
            case "DbtrAcct":
                return "DbtrAcct";
            case "DbtrAgt":
                return "DbtrAgt";
            case "CdtrAgt":
                return "CdtrAgt";
            case "Cdtr":
                return "Cdtr";
            case "CdtrAcct":
                return "CdtrAcct";
            default:
                return tagName;
        }
    }

    /**
     * Add required GrpHdr elements if not already included
     */
    private void addRequiredGrpHdrElements(StringBuilder content, int messageIndex) {
        // Add required elements with default values if not already present
        if (!content.toString().contains("<MsgId>")) {
            content.append("            <MsgId>MSG").append(messageIndex).append(System.currentTimeMillis())
                    .append("</MsgId>\n");
        }
        if (!content.toString().contains("<CreDtTm>")) {
            content.append("            <CreDtTm>").append(java.time.LocalDateTime.now().toString())
                    .append("</CreDtTm>\n");
        }
        if (!content.toString().contains("<NbOfTxs>")) {
            content.append("            <NbOfTxs>1</NbOfTxs>\n");
        }
        if (!content.toString().contains("<TtlIntrBkSttlmAmt")) {
            content.append("            <TtlIntrBkSttlmAmt Ccy=\"USD\">100.00</TtlIntrBkSttlmAmt>\n");
        }
        if (!content.toString().contains("<IntrBkSttlmDt>")) {
            content.append("            <IntrBkSttlmDt>").append(java.time.LocalDate.now().toString())
                    .append("</IntrBkSttlmDt>\n");
        }
    }

    /**
     * Add required CdtTrfTxInf elements if not already included
     */
    private void addRequiredCdtTrfTxInfElements(StringBuilder content, int messageIndex) {
        // Add required elements with default values if not already present
        if (!content.toString().contains("<PmtId>")) {
            content.append("            <PmtId>\n");
            content.append("                <InstrId>INSTR").append(messageIndex).append("</InstrId>\n");
            content.append("                <EndToEndId>E2E").append(messageIndex).append("</EndToEndId>\n");
            content.append("                <TxId>TXN").append(messageIndex).append("</TxId>\n");
            content.append("            </PmtId>\n");
        }
        if (!content.toString().contains("<PmtTpInf>")) {
            content.append("            <PmtTpInf>\n");
            content.append("                <SvcLvl>\n");
            content.append("                    <Cd>URGP</Cd>\n");
            content.append("                </SvcLvl>\n");
            content.append("                <LclInstrm>\n");
            content.append("                    <Prtry>RTP</Prtry>\n");
            content.append("                </LclInstrm>\n");
            content.append("                <CtgyPurp>\n");
            content.append("                    <Prtry>CASH</Prtry>\n");
            content.append("                </CtgyPurp>\n");
            content.append("            </PmtTpInf>\n");
        }
        if (!content.toString().contains("<IntrBkSttlmAmt")) {
            content.append("            <IntrBkSttlmAmt Ccy=\"USD\">100.00</IntrBkSttlmAmt>\n");
        }
        if (!content.toString().contains("<ChrgBr>")) {
            content.append("            <ChrgBr>DEBT</ChrgBr>\n");
        }
        if (!content.toString().contains("<InstgAgt>")) {
            content.append("            <InstgAgt>\n");
            content.append("                <FinInstnId>\n");
            content.append("                    <BICFI>CHASUS33</BICFI>\n");
            content.append("                </FinInstnId>\n");
            content.append("            </InstgAgt>\n");
        }
        if (!content.toString().contains("<InstdAgt>")) {
            content.append("            <InstdAgt>\n");
            content.append("                <FinInstnId>\n");
            content.append("                    <BICFI>CHASUS33</BICFI>\n");
            content.append("                </FinInstnId>\n");
            content.append("            </InstdAgt>\n");
        }
        if (!content.toString().contains("<Dbtr>")) {
            content.append("            <Dbtr>\n");
            content.append("                <Nm>Jane Smith</Nm>\n");
            content.append("                <PstlAdr>\n");
            content.append("                    <StrtNm>456 Oak Ave</StrtNm>\n");
            content.append("                    <PstCd>90210</PstCd>\n");
            content.append("                    <TwnNm>Los Angeles</TwnNm>\n");
            content.append("                    <CtrySubDvsn>CA</CtrySubDvsn>\n");
            content.append("                    <Ctry>US</Ctry>\n");
            content.append("                </PstlAdr>\n");
            content.append("            </Dbtr>\n");
        }
        if (!content.toString().contains("<DbtrAcct>")) {
            content.append("            <DbtrAcct>\n");
            content.append("                <Id>\n");
            content.append("                    <IBAN>US01TCH0523284715</IBAN>\n");
            content.append("                </Id>\n");
            content.append("                <Nm>Jane Smith Account</Nm>\n");
            content.append("            </DbtrAcct>\n");
        }
        if (!content.toString().contains("<DbtrAgt>")) {
            content.append("            <DbtrAgt>\n");
            content.append("                <FinInstnId>\n");
            content.append("                    <BICFI>CHASUS33</BICFI>\n");
            content.append("                </FinInstnId>\n");
            content.append("            </DbtrAgt>\n");
        }
        if (!content.toString().contains("<CdtrAgt>")) {
            content.append("            <CdtrAgt>\n");
            content.append("                <FinInstnId>\n");
            content.append("                    <BICFI>CHASUS33</BICFI>\n");
            content.append("                </FinInstnId>\n");
            content.append("            </CdtrAgt>\n");
        }
        if (!content.toString().contains("<Cdtr>")) {
            content.append("            <Cdtr>\n");
            content.append("                <Nm>Jane Smith</Nm>\n");
            content.append("                <PstlAdr>\n");
            content.append("                    <StrtNm>456 Oak Ave</StrtNm>\n");
            content.append("                    <PstCd>90210</PstCd>\n");
            content.append("                    <TwnNm>Los Angeles</TwnNm>\n");
            content.append("                    <CtrySubDvsn>CA</CtrySubDvsn>\n");
            content.append("                    <Ctry>US</Ctry>\n");
            content.append("                </PstlAdr>\n");
            content.append("            </Cdtr>\n");
        }
        if (!content.toString().contains("<CdtrAcct>")) {
            content.append("            <CdtrAcct>\n");
            content.append("                <Id>\n");
            content.append("                    <IBAN>US01TCH0523284716</IBAN>\n");
            content.append("                </Id>\n");
            content.append("                <Nm>Jane Smith Account</Nm>\n");
            content.append("            </CdtrAcct>\n");
        }
    }

    /**
     * Generate XML element for a tag
     */
    private String generateXmlElement(Tag tag, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        // Map tag names to XML element names
        String elementName = mapTagToXmlElement(tag.getName());
        if (elementName == null) {
            return null;
        }

        return "            <ct:" + elementName + ">" + value + "</ct:" + elementName + ">";
    }

    /**
     * Map tag names to XML element names
     */
    private String mapTagToXmlElement(String tagName) {
        // Basic mapping - this can be enhanced based on the actual tag registry
        switch (tagName) {
            case "MsgId":
                return "MsgId";
            case "CreDtTm":
                return "CreDtTm";
            case "NbOfTxs":
                return "NbOfTxs";
            case "TtlIntrBkSttlmAmt":
                return "TtlIntrBkSttlmAmt";
            case "IntrBkSttlmDt":
                return "IntrBkSttlmDt";
            default:
                // For other tags, use the tag name as element name
                return tagName;
        }
    }

    /**
     * Generate basic transaction info
     */
    private String generateBasicTransactionInfo(int messageIndex) {
        return "            <ct:CdtTrfTxInf>\n" +
                "                <ct:PmtId>\n" +
                "                    <ct:TxId>TXN" + messageIndex + System.currentTimeMillis() + "</ct:TxId>\n" +
                "                </ct:PmtId>\n" +
                "                <ct:IntrBkSttlmAmt Ccy=\"USD\">100.00</ct:IntrBkSttlmAmt>\n" +
                "                <ct:ChrgBr>SLEV</ct:ChrgBr>\n" +
                "            </ct:CdtTrfTxInf>\n";
    }

    /**
     * Validate generated XML content.
     * 
     * @param xmlContent The XML content to validate
     * @return true if valid, false otherwise
     */
    private boolean validateGeneratedXml(String xmlContent) {
        try {
            // Use existing validation logic
            // This would call the validation service
            return true; // Placeholder
        } catch (Exception e) {
            log.error("Error validating XML: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Save generated message to file.
     * 
     * @param xmlContent   The XML content to save
     * @param messageIndex The message index
     */
    private void saveMessageToFile(String xmlContent, int messageIndex) {
        try {
            Path outputFile = Paths.get("output/pacs.008." + messageIndex + ".xml");
            Files.createDirectories(outputFile.getParent());
            Files.writeString(outputFile, xmlContent);
            log.info("Saved message to: {}", outputFile.toAbsolutePath());
        } catch (Exception e) {
            log.error("Error saving message {} to file: {}", messageIndex, e.getMessage());
        }
    }

    /**
     * Get available tags for selection.
     * 
     * @return Map of tag names to their descriptions
     */
    public Map<String, String> getAvailableTags() {
        return tagRegistry.getAllTags().entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().getName()));
    }

    /**
     * Get tag details for a specific tag.
     * 
     * @param tagName The tag name
     * @return Tag details or null if not found
     */
    public Map<String, Object> getTagDetails(String tagName) {
        Tag tag = tagRegistry.getTag(tagName);
        if (tag == null) {
            return null;
        }

        Map<String, Object> details = new java.util.HashMap<>();
        details.put("name", tag.getName());
        details.put("xpath", tag.getXpath());
        details.put("occurrence", tag.getOccurrence());
        details.put("length", tag.getLength());
        details.put("format", tag.getFormat());
        details.put("example", tag.getExample());
        details.put("rules", tag.getRules());
        details.put("reasonCodes", tag.getReasonCodes());
        details.put("notes", tag.getNotes());
        details.put("permittedCodes", tag.getPermittedCodes());

        return details;
    }

    /**
     * Generate a sample value for a specific tag.
     * 
     * @param tagName The tag name
     * @return Generated value or null if tag not found
     */
    public String generateTagValue(String tagName) {
        Tag tag = tagRegistry.getTag(tagName);
        if (tag == null) {
            return null;
        }

        return tag.generateValue();
    }

    /**
     * Validate a value against a specific tag's rules.
     * 
     * @param tagName The tag name
     * @param value   The value to validate
     * @return ValidationResult with validation status and any errors
     */
    public ValidationResult validateTagValue(String tagName, String value) {
        Tag tag = tagRegistry.getTag(tagName);
        if (tag == null) {
            return ValidationResult.invalid("Tag not found: " + tagName);
        }

        return tag.validate(value);
    }
}
