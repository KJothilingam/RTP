package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.*;
import com.finzly.galaxy.rtp.generator.FieldCategorizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Registry for managing all PACS.008 message tags.
 * Provides centralized access to tag instances and their metadata.
 */
@Component
public class TagRegistry {

    private Map<String, Tag> tags = new HashMap<>();

    @Autowired
    private FieldCategorizationService fieldCategorizationService;

    @PostConstruct
    public void initializeTags() {
        // Initialize all tag instances
        registerTag(new MsgIdTag());
        registerTag(new CreDtTmTag());
        registerTag(new NbOfTxsTag());
        registerTag(new TtlIntrBkSttlmAmtTag());
        registerTag(new CcyTag());
        registerTag(new IntrBkSttlmDtTag());
        registerTag(new SttlmInfTag());
        registerTag(new SttlmMtdTag());
        registerTag(new ClrSysTag());
        registerTag(new CdTag());
        registerTag(new CdtTrfTxInfTag());
        registerTag(new PmtIdTag());
        registerTag(new InstrIdTag());
        registerTag(new EndToEndIdTag());
        registerTag(new TxIdTag());
        registerTag(new UETRTag());
        registerTag(new ClrSysRefTag());
        registerTag(new PmtTpInfTag());
        registerTag(new SvcLvlTag());
        registerTag(new SvcLvlCdTag());
        registerTag(new LclInstrmTag());
        registerTag(new LclInstrmPrtryTag());
        registerTag(new CtgyPurpTag());
        registerTag(new CtgyPurpPrtryTag());
        registerTag(new IntrBkSttlmAmtTag());
        registerTag(new IntrBkSttlmAmtCcyTag());
        registerTag(new ChrgBrTag());
        registerTag(new PrvsInstgAgt1Tag());
        registerTag(new FinInstnIdTag());
        registerTag(new BICFITag());
        registerTag(new ClrSysMmbIdTag());
        registerTag(new MmbIdTag());
        registerTag(new PrvsInstgAgt1AcctTag());
        registerTag(new PrvsInstgAgt1AcctIdTag());
        registerTag(new IBANTag());
        registerTag(new OthrTag());
        registerTag(new OthrIdTag());
        registerTag(new PrvsInstgAgt2Tag());
        registerTag(new PrvsInstgAgt2FinInstnIdTag());
        registerTag(new PrvsInstgAgt2BICFITag());
        registerTag(new PrvsInstgAgt2ClrSysMmbIdTag());
        registerTag(new PrvsInstgAgt2MmbIdTag());
        registerTag(new PrvsInstgAgt2AcctTag());
        registerTag(new PrvsInstgAgt2AcctIdTag());
        registerTag(new PrvsInstgAgt2AcctIBANTag());
        registerTag(new PrvsInstgAgt2AcctOthrTag());
        registerTag(new PrvsInstgAgt2AcctOthrIdTag());
        registerTag(new PrvsInstgAgt3Tag());
        registerTag(new PrvsInstgAgt3FinInstnIdTag());
        registerTag(new PrvsInstgAgt3BICFITag());
        registerTag(new PrvsInstgAgt3ClrSysMmbIdTag());
        registerTag(new PrvsInstgAgt3MmbIdTag());
        registerTag(new PrvsInstgAgt3AcctTag());
        registerTag(new PrvsInstgAgt3AcctIdTag());
        registerTag(new PrvsInstgAgt3AcctIBANTag());
        registerTag(new PrvsInstgAgt3AcctOthrTag());
        registerTag(new PrvsInstgAgt3AcctOthrIdTag());
        registerTag(new InstgAgtTag());
        registerTag(new InstgAgtFinInstnIdTag());
        registerTag(new InstgAgtClrSysMmbIdTag());
        registerTag(new InstgAgtMmbIdTag());
        registerTag(new InstdAgtTag());
        registerTag(new InstdAgtFinInstnIdTag());
        registerTag(new InstdAgtClrSysMmbIdTag());
        registerTag(new InstdAgtMmbIdTag());
        registerTag(new IntrmyAgt1Tag());
        registerTag(new IntrmyAgt1FinInstnIdTag());
        registerTag(new IntrmyAgt1BICFITag());
        registerTag(new IntrmyAgt1ClrSysMmbIdTag());
        registerTag(new IntrmyAgt1MmbIdTag());
        registerTag(new IntrmyAgt1AcctTag());
        registerTag(new IntrmyAgt1AcctIdTag());
        registerTag(new IntrmyAgt1AcctIBANTag());
        registerTag(new IntrmyAgt1AcctOthrTag());
        registerTag(new IntrmyAgt1AcctOthrIdTag());
        registerTag(new IntrmyAgt2Tag());
        registerTag(new IntrmyAgt2FinInstnIdTag());
        registerTag(new IntrmyAgt2BICFITag());
        registerTag(new IntrmyAgt2ClrSysMmbIdTag());
        registerTag(new IntrmyAgt2MmbIdTag());
        registerTag(new IntrmyAgt2AcctTag());
        registerTag(new IntrmyAgt2AcctIdTag());
        registerTag(new IntrmyAgt2AcctIBANTag());
        registerTag(new IntrmyAgt2AcctOthrTag());
        registerTag(new IntrmyAgt2AcctOthrIdTag());
        registerTag(new IntrmyAgt3Tag());
        registerTag(new IntrmyAgt3FinInstnIdTag());
        registerTag(new IntrmyAgt3BICFITag());
        registerTag(new IntrmyAgt3ClrSysMmbIdTag());
        registerTag(new IntrmyAgt3MmbIdTag());
        registerTag(new IntrmyAgt3AcctTag());
        registerTag(new IntrmyAgt3AcctIdTag());
        registerTag(new IntrmyAgt3AcctIBANTag());
        registerTag(new IntrmyAgt3AcctOthrTag());
        registerTag(new IntrmyAgt3AcctOthrIdTag());
        registerTag(new UltmtDbtrTag());
        registerTag(new UltmtDbtrNmTag());
        registerTag(new UltmtDbtrPstlAdrTag());
        registerTag(new UltmtDbtrPstlAdrStrtNmTag());
        registerTag(new UltmtDbtrPstlAdrBldgNbTag());
        registerTag(new UltmtDbtrPstlAdrPstCdTag());
        registerTag(new UltmtDbtrPstlAdrTwnNmTag());
        registerTag(new UltmtDbtrPstlAdrCtrySubDvsnTag());
        registerTag(new UltmtDbtrPstlAdrCtryTag());
        registerTag(new UltmtDbtrPstlAdrAdrLineTag());
        registerTag(new UltmtDbtrIdTag());
        registerTag(new UltmtDbtrOrgIdTag());
        registerTag(new UltmtDbtrOrgIdAnyBICTag());
        registerTag(new UltmtDbtrOrgIdLEITag());
        registerTag(new UltmtDbtrOrgIdOthrTag());
        registerTag(new UltmtDbtrOrgIdOthrIdTag());
        registerTag(new UltmtDbtrOrgIdOthrSchmeNmTag());
        registerTag(new UltmtDbtrOrgIdOthrSchmeNmPrtryTag());
        registerTag(new UltmtDbtrPrvtIdTag());
        registerTag(new UltmtDbtrPrvtIdDtAndPlcOfBirthTag());
        registerTag(new UltmtDbtrPrvtIdDtAndPlcOfBirthBirthDtTag());
        registerTag(new UltmtDbtrPrvtIdDtAndPlcOfBirthCityOfBirthTag());
        registerTag(new UltmtDbtrPrvtIdDtAndPlcOfBirthCtryOfBirthTag());
        registerTag(new UltmtDbtrPrvtIdOthrTag());
        registerTag(new UltmtDbtrPrvtIdOthrIdTag());
        registerTag(new UltmtDbtrPrvtIdOthrSchmeNmTag());
        registerTag(new UltmtDbtrPrvtIdOthrSchmeNmPrtryTag());

        // Group 4: Debtor (Dbtr)
        registerTag(new DbtrTag());
        registerTag(new DbtrNmTag());
        registerTag(new DbtrPstlAdrTag());
        registerTag(new DbtrPstlAdrStrtNmTag());
        registerTag(new DbtrPstlAdrBldgNbTag());
        registerTag(new DbtrPstlAdrPstCdTag());
        registerTag(new DbtrPstlAdrTwnNmTag());
        registerTag(new DbtrPstlAdrCtrySubDvsnTag());
        registerTag(new DbtrPstlAdrCtryTag());
        registerTag(new DbtrPstlAdrAdrLineTag());
        registerTag(new DbtrIdTag());
        registerTag(new DbtrIdOrgIdTag());
        registerTag(new DbtrIdOrgIdLEITag());
        registerTag(new DbtrIdPrvtIdTag());
        registerTag(new DbtrIdPrvtIdDtAndPlcOfBirthTag());
        registerTag(new DbtrIdPrvtIdDtAndPlcOfBirthBirthDtTag());
        registerTag(new DbtrIdPrvtIdDtAndPlcOfBirthCityOfBirthTag());
        registerTag(new DbtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag());

        // Group 5: Debtor Account (DbtrAcct)
        registerTag(new DbtrAcctTag());
        registerTag(new DbtrAcctIdTag());
        registerTag(new DbtrAcctIdIBANTag());
        registerTag(new DbtrAcctIdOthrTag());
        registerTag(new DbtrAcctIdOthrIdTag());
        registerTag(new DbtrAcctNmTag());

        // Group 6: Debtor Agent (DbtrAgt)
        registerTag(new DbtrAgtTag());
        registerTag(new DbtrAgtFinInstnIdTag());
        registerTag(new DbtrAgtFinInstnIdBICFITag());
        registerTag(new DbtrAgtFinInstnIdClrSysMmbIdTag());
        registerTag(new DbtrAgtFinInstnIdClrSysMmbIdMmbIdTag());

        // Group 7: Debtor Agent Account (DbtrAgtAcct)
        registerTag(new DbtrAgtAcctTag());
        registerTag(new DbtrAgtAcctIdTag());
        registerTag(new DbtrAgtAcctIdIBANTag());
        registerTag(new DbtrAgtAcctIdOthrTag());
        registerTag(new DbtrAgtAcctIdOthrIdTag());

        // Group 8: Creditor Agent (CdtrAgt)
        registerTag(new CdtrAgtTag());
        registerTag(new CdtrAgtFinInstnIdTag());
        registerTag(new CdtrAgtFinInstnIdBICFITag());
        registerTag(new CdtrAgtFinInstnIdClrSysMmbIdTag());
        registerTag(new CdtrAgtFinInstnIdClrSysMmbIdMmbIdTag());

        // Group 9: Creditor Agent Account (CdtrAgtAcct)
        registerTag(new CdtrAgtAcctTag());
        registerTag(new CdtrAgtAcctIdTag());
        registerTag(new CdtrAgtAcctIdIBANTag());
        registerTag(new CdtrAgtAcctIdOthrTag());
        registerTag(new CdtrAgtAcctIdOthrIdTag());

        // Group 10: Creditor (Cdtr)
        registerTag(new CdtrTag());
        registerTag(new CdtrNmTag());
        registerTag(new CdtrPstlAdrTag());
        registerTag(new CdtrPstlAdrStrtNmTag());
        registerTag(new CdtrPstlAdrBldgNbTag());
        registerTag(new CdtrPstlAdrPstCdTag());
        registerTag(new CdtrPstlAdrTwnNmTag());
        registerTag(new CdtrPstlAdrCtrySubDvsnTag());
        registerTag(new CdtrPstlAdrCtryTag());
        registerTag(new CdtrPstlAdrAdrLineTag());
        registerTag(new CdtrIdTag());
        registerTag(new CdtrIdOrgIdTag());
        registerTag(new CdtrIdOrgIdLEITag());
        registerTag(new CdtrIdPrvtIdTag());
        registerTag(new CdtrIdPrvtIdDtAndPlcOfBirthTag());
        registerTag(new CdtrIdPrvtIdDtAndPlcOfBirthBirthDtTag());
        registerTag(new CdtrIdPrvtIdDtAndPlcOfBirthCityOfBirthTag());
        registerTag(new CdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag());

        // Group 11: Creditor Account (CdtrAcct)
        registerTag(new CdtrAcctTag());
        registerTag(new CdtrAcctIdTag());
        registerTag(new CdtrAcctIdIBANTag());
        registerTag(new CdtrAcctIdOthrTag());
        registerTag(new CdtrAcctIdOthrIdTag());
        registerTag(new CdtrAcctNmTag());
        registerTag(new CdtrAcctPrxyTag());
        registerTag(new CdtrAcctPrxyIdTag());

        // Group 12: Ultimate Creditor (UltmtCdtr)
        registerTag(new UltmtCdtrTag());
        registerTag(new UltmtCdtrNmTag());
        registerTag(new UltmtCdtrPstlAdrTag());
        registerTag(new UltmtCdtrPstlAdrStrtNmTag());
        registerTag(new UltmtCdtrPstlAdrBldgNbTag());
        registerTag(new UltmtCdtrPstlAdrPstCdTag());
        registerTag(new UltmtCdtrPstlAdrTwnNmTag());
        registerTag(new UltmtCdtrPstlAdrCtrySubDvsnTag());
        registerTag(new UltmtCdtrPstlAdrCtryTag());
        registerTag(new UltmtCdtrPstlAdrAdrLineTag());
        registerTag(new UltmtCdtrIdTag());
        registerTag(new UltmtCdtrIdOrgIdTag());
        registerTag(new UltmtCdtrIdOrgIdAnyBICTag());
        registerTag(new UltmtCdtrIdOrgIdLEITag());
        registerTag(new UltmtCdtrIdOrgIdOthrTag());
        registerTag(new UltmtCdtrIdOrgIdOthrIdTag());
        registerTag(new UltmtCdtrIdOrgIdOthrSchmeNmTag());
        registerTag(new UltmtCdtrIdOrgIdOthrSchmeNmPrtryTag());
        registerTag(new UltmtCdtrIdPrvtIdTag());
        registerTag(new UltmtCdtrIdPrvtIdDtAndPlcOfBirthTag());
        registerTag(new UltmtCdtrIdPrvtIdDtAndPlcOfBirthBirthDtTag());
        registerTag(new UltmtCdtrIdPrvtIdDtAndPlcOfBirthCityOfBirthTag());
        registerTag(new UltmtCdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag());
        registerTag(new UltmtCdtrIdPrvtIdOthrTag());
        registerTag(new UltmtCdtrIdPrvtIdOthrIdTag());
        registerTag(new UltmtCdtrIdPrvtIdOthrSchmeNmTag());
        registerTag(new UltmtCdtrIdPrvtIdOthrSchmeNmPrtryTag());

        // Group 13: Instruction For Creditor Agent (InstrForCdtrAgt)
        registerTag(new InstrForCdtrAgtTag());
        registerTag(new InstrForCdtrAgtCdTag());
        registerTag(new InstrForCdtrAgtInstrInfTag());

        // Group 14: Purpose (Purp)
        registerTag(new PurpTag());
        registerTag(new PurpCdTag());
        registerTag(new PurpPrtryTag());

        // Group 15: Related Remittance Information (RltdRmtInf)
        registerTag(new RltdRmtInfTag());
        registerTag(new RltdRmtInfRmtIdTag());
        registerTag(new RltdRmtInfRmtLctnDtlsTag());
        registerTag(new RltdRmtInfRmtLctnDtlsMtdTag());
        registerTag(new RltdRmtInfRmtLctnDtlsElctrncAdrTag());

        // Group 16: Remittance Information (RmtInf)
        registerTag(new RmtInfTag());
        registerTag(new UstrdTag());
        registerTag(new StrdTag());
        registerTag(new UltmtDbtrTag());
        registerTag(new OrgIdTag());
        registerTag(new PrvtIdTag());
        registerTag(new RfrdDocInfTag());
        registerTag(new RfrdDocInfTpTag());
        registerTag(new RfrdDocInfTpCdOrPrtryTag());
        registerTag(new RfrdDocInfTpCdTag());
        registerTag(new RfrdDocInfTpPrtryTag());
        registerTag(new RfrdDocInfNbTag());
        registerTag(new RfrdDocInfRltdDtTag());
        registerTag(new RfrdDocAmtTag());
        registerTag(new DscntApldAmtTag());
        registerTag(new DscntApldAmtTpTag());
        registerTag(new DscntApldAmtTpPrtryTag());
        registerTag(new DscntApldAmtAmtTag());
        registerTag(new DscntApldAmtCcyTag());
        registerTag(new InvcrTag());
        registerTag(new InvcrIdTag());
        registerTag(new InvcrIdOrgIdTag());
        registerTag(new InvcrIdOrgIdOthrTag());
        registerTag(new InvcrIdOrgIdOthrIdTag());
        registerTag(new InvceeTag());
        registerTag(new InvceeIdTag());
        registerTag(new InvceeIdOrgIdTag());
        registerTag(new InvceeIdOrgIdOthrTag());
        registerTag(new InvceeIdOrgIdOthrIdTag());
    }

    /**
     * Register a tag in the registry.
     * 
     * @param tag The tag to register
     */
    public void registerTag(Tag tag) {
        // Set the field category based on the RTP specification
        FieldCategorizationService.FieldCategory category = fieldCategorizationService
                .getFieldCategory(tag.getTagName());
        tag.setFieldCategory(category);
        tags.put(tag.getTagName(), tag);
    }

    /**
     * Get a tag by its name.
     * 
     * @param tagName The tag name
     * @return The tag instance, or null if not found
     */
    public Tag getTag(String tagName) {
        return tags.get(tagName);
    }

    /**
     * Get all registered tags.
     * 
     * @return Map of tag names to tag instances
     */
    public Map<String, Tag> getAllTags() {
        return new HashMap<>(tags);
    }

    /**
     * Get all tag names.
     * 
     * @return Set of tag names
     */
    public Set<String> getAllTagNames() {
        return tags.keySet();
    }

    /**
     * Get tags by category (based on XPath patterns).
     * 
     * @param category The category (e.g., "GrpHdr", "SttlmInf")
     * @return List of tags in the category
     */
    public List<Tag> getTagsByCategory(String category) {
        return tags.values().stream()
                .filter(tag -> tag.getXpath() != null && tag.getXpath().contains(category))
                .collect(Collectors.toList());
    }

    /**
     * Get mandatory tags based on RTP specification.
     * 
     * @return List of mandatory tags
     */
    public List<Tag> getMandatoryTags() {
        return tags.values().stream()
                .filter(Tag::isMandatory)
                .collect(Collectors.toList());
    }

    /**
     * Get optional tags based on RTP specification.
     * 
     * @return List of optional tags
     */
    public List<Tag> getOptionalTags() {
        return tags.values().stream()
                .filter(Tag::isOptional)
                .collect(Collectors.toList());
    }

    /**
     * Get tags that have validation rules.
     * 
     * @return List of tags with rules
     */
    public List<Tag> getTagsWithRules() {
        return tags.values().stream()
                .filter(tag -> tag.getRules() != null && !tag.getRules().isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * Get tags that have permitted codes.
     * 
     * @return List of tags with permitted codes
     */
    public List<Tag> getTagsWithPermittedCodes() {
        return tags.values().stream()
                .filter(tag -> tag.getPermittedCodes() != null && !tag.getPermittedCodes().isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * Get the total number of registered tags.
     * 
     * @return Number of tags
     */
    public int getTagCount() {
        return tags.size();
    }

    /**
     * Check if a tag exists.
     * 
     * @param tagName The tag name
     * @return true if tag exists, false otherwise
     */
    public boolean hasTag(String tagName) {
        return tags.containsKey(tagName);
    }

    /**
     * Get tag metadata for display purposes.
     * 
     * @return Map of tag names to their basic metadata
     */
    public Map<String, Map<String, Object>> getTagMetadata() {
        Map<String, Map<String, Object>> metadata = new HashMap<>();

        for (Map.Entry<String, Tag> entry : tags.entrySet()) {
            Tag tag = entry.getValue();
            Map<String, Object> tagInfo = new HashMap<>();
            tagInfo.put("name", tag.getName());
            tagInfo.put("xpath", tag.getXpath());
            tagInfo.put("occurrence", tag.getOccurrence());
            tagInfo.put("length", tag.getLength());
            tagInfo.put("format", tag.getFormat());
            tagInfo.put("example", tag.getExample());
            tagInfo.put("rules", tag.getRules());
            tagInfo.put("reasonCodes", tag.getReasonCodes());
            tagInfo.put("notes", tag.getNotes());
            tagInfo.put("permittedCodes", tag.getPermittedCodes());

            metadata.put(entry.getKey(), tagInfo);
        }

        return metadata;
    }

    /**
     * Get all tag details for UI display.
     * 
     * @return List of tag details with all necessary information
     */
    public List<Map<String, Object>> getAllTagDetails() {
        return tags.values().stream()
                .map(tag -> {
                    Map<String, Object> tagInfo = new HashMap<>();
                    tagInfo.put("name", tag.getTagName());
                    tagInfo.put("description", tag.getIsoDescription());
                    tagInfo.put("type", getTagType(tag));
                    tagInfo.put("fieldCategory", tag.getFieldCategory().getDescription());
                    tagInfo.put("category", getTagCategory(tag));
                    tagInfo.put("dataType", getDataType(tag));
                    tagInfo.put("allowedValues", tag.getPermittedCodes());
                    tagInfo.put("xpath", tag.getXpath());
                    tagInfo.put("occurrence", tag.getOccurrence());
                    tagInfo.put("length", tag.getLength());
                    tagInfo.put("format", tag.getFormat());
                    tagInfo.put("example", tag.getExample());
                    tagInfo.put("rules", tag.getRules());
                    return tagInfo;
                })
                .collect(Collectors.toList());
    }

    /**
     * Get all available categories.
     * 
     * @return Set of unique categories
     */
    public Set<String> getCategories() {
        return tags.values().stream()
                .map(this::getTagCategory)
                .collect(Collectors.toSet());
    }

    /**
     * Get field categorization statistics.
     * 
     * @return Map with counts of mandatory, optional, and conditional fields
     */
    public Map<String, Integer> getFieldCategorizationStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("MANDATORY", getMandatoryTags().size());
        stats.put("OPTIONAL", getOptionalTags().size());
        stats.put("CONDITIONAL", getConditionalTags().size());
        stats.put("TOTAL", tags.size());
        return stats;
    }

    /**
     * Get conditional tags based on RTP specification.
     * 
     * @return List of conditional tags
     */
    public List<Tag> getConditionalTags() {
        return tags.values().stream()
                .filter(Tag::isConditional)
                .collect(Collectors.toList());
    }

    /**
     * Determine if a tag is conditional based on business rules.
     * 
     * @param tag The tag to analyze
     * @return true if the tag is conditional
     */
    private boolean isConditionalTag(Tag tag) {
        // First check specific field patterns that are conditional
        if (isSpecificConditionalField(tag)) {
            return true;
        }

        // Exclude the main OthrId tag from being marked as conditional
        if ("OthrId".equals(tag.getTagName()) &&
                "FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1Acct/Id/Othr/Id".equals(tag.getXpath())) {
            return false;
        }

        // Exclude the CtgyPurp tag from being marked as conditional
        if ("CtgyPurp".equals(tag.getTagName())) {
            return false;
        }

        // Exclude all account identification fields from being marked as conditional
        // based on text rules
        // These fields have [1..1] occurrence making them mandatory within their parent
        // context
        String tagName = tag.getTagName();
        if (tagName != null && (tagName.contains("AcctIBAN") || tagName.contains("AcctIdIBAN")
                || tagName.contains("AcctOthrId") || tagName.contains("AcctIdOthrId"))) {
            return false;
        }

        // Exclude the generic IBAN tag (but not the AcctIBAN variants) from being
        // marked as conditional based on text rules
        if ("IBAN".equals(tagName) && tag.getXpath() != null && tag.getXpath().contains("PrvsInstgAgt1Acct")) {
            return false;
        }

        // Exclude child fields of conditional parent fields from being marked as
        // conditional
        // based solely on text matching (they inherit their parent's conditionality)
        String xpath = tag.getXpath();
        if (xpath != null) {
            // If this is a child of IntrmyAgt1/2/3 or PrvsInstgAgt1/2/3, don't mark as
            // conditional
            // unless it's explicitly listed in isSpecificConditionalField
            if ((xpath.contains("/IntrmyAgt1/") || xpath.contains("/IntrmyAgt2/") || xpath.contains("/IntrmyAgt3/") ||
                    xpath.contains("/PrvsInstgAgt1/") || xpath.contains("/PrvsInstgAgt2/")
                    || xpath.contains("/PrvsInstgAgt3/")) &&
                    !xpath.endsWith("/IntrmyAgt1") && !xpath.endsWith("/IntrmyAgt2") && !xpath.endsWith("/IntrmyAgt3")
                    &&
                    !xpath.endsWith("/PrvsInstgAgt1") && !xpath.endsWith("/PrvsInstgAgt2")
                    && !xpath.endsWith("/PrvsInstgAgt3") &&
                    !xpath.endsWith("/IntrmyAgt1Acct") && !xpath.endsWith("/IntrmyAgt2Acct")
                    && !xpath.endsWith("/IntrmyAgt3Acct") &&
                    !xpath.endsWith("/PrvsInstgAgt1Acct") && !xpath.endsWith("/PrvsInstgAgt2Acct")
                    && !xpath.endsWith("/PrvsInstgAgt3Acct")) {
                return false;
            }
        }

        String description = tag.getIsoDescription();
        String rules = tag.getRules() != null ? String.join(" ", tag.getRules()) : "";
        String notes = tag.getNotes() != null ? String.join(" ", tag.getNotes()) : "";

        String fullText = (description + " " + rules + " " + notes).toLowerCase();

        // Check for conditional business rules
        return fullText.contains("only permitted when") ||
                fullText.contains("required when") ||
                fullText.contains("only when") ||
                fullText.contains("permitted when") ||
                fullText.contains("depends on") ||
                fullText.contains("conditional") ||
                fullText.contains("indirect domestic") ||
                fullText.contains("olo") ||
                fullText.contains("ixb") ||
                fullText.contains("intermediary") ||
                fullText.contains("zelle") ||
                fullText.contains("return (rtrn)") ||
                // Additional conditional patterns from RTP specification
                fullText.contains("only allowed when") ||
                fullText.contains("allowed when") ||
                fullText.contains("required if") ||
                fullText.contains("mandatory if") ||
                fullText.contains("based on") ||
                fullText.contains("depending on") ||
                fullText.contains("subject to");
    }

    /**
     * Check if a specific field is conditional based on field name and known
     * patterns.
     * 
     * @param tag The tag to analyze
     * @return true if the field is known to be conditional
     */
    private boolean isSpecificConditionalField(Tag tag) {
        String tagName = tag.getTagName();
        String xpath = tag.getXpath();

        // BICFI is conditional - only allowed when Local Instrument is "OLO" or "IXB"
        if ("BICFI".equals(tagName)) {
            return true;
        }

        // IBAN is conditional - only allowed when Local Instrument is "OLO" or "IXB"
        // But only for specific account identification contexts, not all IBAN fields
        if ("IBAN".equals(tagName) && xpath != null) {
            // The main IBAN tag should be conditional
            if (xpath.equals("FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1Acct/Id/IBAN")) {
                return true;
            }
            // Other IBAN tags in specific contexts are conditional
            // But exclude the main DbtrAgt and CdtrAgt IBAN fields which are mandatory
            if (xpath.contains("PrvsInstgAgt") || xpath.contains("IntrmyAgt")) {
                return true;
            }
        }

        // ClrSysMmbId is conditional based on clearing system type
        if ("ClrSysMmbId".equals(tagName)) {
            return true;
        }

        // Othr identification fields are conditional based on identification scheme
        // Only when they are alternative identification methods in specific contexts
        if ("Othr".equals(tagName) && xpath != null &&
                (xpath.contains("FinInstnId") || xpath.contains("OrgId") || xpath.contains("PrvtId") ||
                        xpath.contains("PrvsInstgAgt") || xpath.contains("IntrmyAgt") ||
                        xpath.contains("DbtrAgt") || xpath.contains("CdtrAgt"))) {
            return true;
        }

        // OthrId is conditional - only allowed when Local Instrument is "OLO",
        // "INDIRECT DOMESTIC", or "IXB"
        // But only for specific account identification contexts, not all OthrId fields
        // Exclude the main OthrId tag which should be MANDATORY
        if ("OthrId".equals(tagName) && xpath != null) {
            // The main OthrId tag should be mandatory, not conditional
            if (xpath.equals("FITOFICstmrCdtTrf/CdtTrfTxInf/PrvsInstgAgt1Acct/Id/Othr/Id")) {
                return false;
            }
            // Other OthrId tags in specific contexts are conditional
            if (xpath.contains("PrvsInstgAgt") || xpath.contains("IntrmyAgt") ||
                    xpath.contains("DbtrAgt") || xpath.contains("CdtrAgt")) {
                return true;
            }
        }

        // Previous Instructing Agent fields are optional (not conditional at the parent
        // level)
        // The child fields (FinInstnId, BICFI, etc.) are conditional based on business
        // rules
        // if (tagName.equals("PrvsInstgAgt1") || tagName.equals("PrvsInstgAgt2") ||
        // tagName.equals("PrvsInstgAgt3")) {
        // return true;
        // }

        // Previous Instructing Agent account fields are optional (not conditional at
        // the parent level)
        // The child fields (Id, IBAN, Othr) are conditional based on business rules
        // if (tagName.equals("PrvsInstgAgt1Acct") ||
        // tagName.equals("PrvsInstgAgt2Acct") || tagName.equals("PrvsInstgAgt3Acct")) {
        // return true;
        // }

        // Intermediary Agent fields are conditional - only the main agent fields
        if (tagName.equals("IntrmyAgt1") || tagName.equals("IntrmyAgt2") || tagName.equals("IntrmyAgt3")) {
            return true;
        }

        // Intermediary Agent account fields are conditional - only the main account
        // fields
        if (tagName.equals("IntrmyAgt1Acct") || tagName.equals("IntrmyAgt2Acct") || tagName.equals("IntrmyAgt3Acct")) {
            return true;
        }

        // Ultimate Debtor/Creditor fields are optional (not conditional at the parent
        // level)
        // The child fields (Id, Nm) are conditional based on business rules
        // if (tagName.equals("UltmtDbtr") || tagName.equals("UltmtCdtr")) {
        // return true;
        // }

        // Ultimate Debtor/Creditor ID fields are conditional based on business rules
        if (tagName.equals("UltmtDbtrId") || tagName.equals("UltmtCdtrId")) {
            return true;
        }

        // Ultimate Debtor/Creditor Name fields are conditional based on business rules
        if (tagName.equals("UltmtDbtrNm") || tagName.equals("UltmtCdtrNm")) {
            return true;
        }

        return false;
    }

    /**
     * Determine tag type based on RTP specification categorization.
     * 
     * @param tag The tag to analyze
     * @return Tag type (MANDATORY, OPTIONAL, CONDITIONAL)
     */
    private String getTagType(Tag tag) {
        FieldCategorizationService.FieldCategory category = tag.getFieldCategory();
        if (category == null) {
            return "OPTIONAL";
        }

        switch (category) {
            case MANDATORY:
                return "MANDATORY";
            case OPTIONAL:
                return "OPTIONAL";
            case CONDITIONAL:
                return "CONDITIONAL";
            default:
                return "OPTIONAL";
        }
    }

    /**
     * Determine tag category based on XPath.
     * 
     * @param tag The tag to analyze
     * @return Category name
     */
    private String getTagCategory(Tag tag) {
        String xpath = tag.getXpath();
        if (xpath == null) {
            return "Other";
        }

        if (xpath.contains("GrpHdr")) {
            return "Group Header";
        } else if (xpath.contains("SttlmInf")) {
            return "Settlement Information";
        } else if (xpath.contains("CdtTrfTxInf")) {
            return "Credit Transfer Transaction";
        } else if (xpath.contains("Dbtr")) {
            return "Debtor";
        } else if (xpath.contains("Cdtr")) {
            return "Creditor";
        } else if (xpath.contains("UltmtDbtr")) {
            return "Ultimate Debtor";
        } else if (xpath.contains("UltmtCdtr")) {
            return "Ultimate Creditor";
        } else if (xpath.contains("RmtInf")) {
            return "Remittance Information";
        } else if (xpath.contains("PmtTpInf")) {
            return "Payment Type Information";
        } else {
            return "Other";
        }
    }

    /**
     * Determine data type based on tag format and length.
     * 
     * @param tag The tag to analyze
     * @return Data type string
     */
    private String getDataType(Tag tag) {
        String format = tag.getFormat();
        if (format == null) {
            return "String";
        }

        if (format.contains("Date")) {
            return "Date";
        } else if (format.contains("Time")) {
            return "DateTime";
        } else if (format.contains("Amount")) {
            return "Decimal";
        } else if (format.contains("Number")) {
            return "Integer";
        } else if (format.contains("Code")) {
            return "Code";
        } else {
            return "String";
        }
    }
}
