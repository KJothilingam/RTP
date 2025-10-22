package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;
import com.finzly.galaxy.rtp.generator.FieldCategorizationService;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

/**
 * Abstract base class for all PACS.008 message tags.
 * Encapsulates common properties and behavior for XML tag generation and
 * validation.
 */
public abstract class Tag {
    protected String tagName;
    protected String name;
    protected String xpath;
    protected String isoDescription;
    protected String productUsage;
    protected String xmlTag;
    protected String occurrence;
    protected String format;
    protected Integer length;
    protected String regex;
    protected List<String> rules;
    protected Map<String, String> reasonCodes;
    protected List<String> notes;
    protected String example;
    protected Map<String, String> permittedCodes;
    protected String contextualInfo;
    protected String furtherInfoReference;
    protected FieldCategorizationService.FieldCategory fieldCategory;

    // Enhanced properties for hierarchical relationships
    protected String parentTag;
    protected List<String> childTags;
    protected List<String> choiceGroup; // For CHOICE elements like {Or OrgId Or} PrvtId
    protected boolean isChoiceElement;
    protected String choiceGroupName;

    public Tag(String tagName, String name, String xpath, String isoDescription, String productUsage,
            String xmlTag, String occurrence, String format, Integer length, String regex,
            List<String> rules, Map<String, String> reasonCodes, List<String> notes,
            String example, Map<String, String> permittedCodes, String contextualInfo, String furtherInfoReference) {
        this.tagName = tagName;
        this.name = name;
        this.xpath = xpath;
        this.isoDescription = isoDescription;
        this.productUsage = productUsage;
        this.xmlTag = xmlTag;
        this.occurrence = occurrence;
        this.format = format;
        this.length = length;
        this.regex = regex;
        this.rules = rules;
        this.reasonCodes = reasonCodes;
        this.notes = notes;
        this.example = example;
        this.permittedCodes = permittedCodes;
        this.contextualInfo = contextualInfo;
        this.furtherInfoReference = furtherInfoReference;
        this.fieldCategory = FieldCategorizationService.FieldCategory.OPTIONAL; // Default, will be overridden

        // Initialize enhanced properties
        this.childTags = new ArrayList<>();
        this.choiceGroup = new ArrayList<>();
        this.isChoiceElement = false;
        this.choiceGroupName = null;
        this.parentTag = extractParentFromXpath(xpath);
    }

    // Getters
    public String getTagName() {
        return tagName;
    }

    public String getName() {
        return name;
    }

    public String getXpath() {
        return xpath;
    }

    public String getIsoDescription() {
        return isoDescription;
    }

    public String getProductUsage() {
        return productUsage;
    }

    public String getXmlTag() {
        return xmlTag;
    }

    public String getOccurrence() {
        return occurrence;
    }

    public String getFormat() {
        return format;
    }

    public Integer getLength() {
        return length;
    }

    public String getRegex() {
        return regex;
    }

    public List<String> getRules() {
        return rules;
    }

    public Map<String, String> getReasonCodes() {
        return reasonCodes;
    }

    public List<String> getNotes() {
        return notes;
    }

    public String getExample() {
        return example;
    }

    public Map<String, String> getPermittedCodes() {
        return permittedCodes;
    }

    public String getContextualInfo() {
        return contextualInfo;
    }

    public String getFurtherInfoReference() {
        return furtherInfoReference;
    }

    public FieldCategorizationService.FieldCategory getFieldCategory() {
        return fieldCategory;
    }

    // Enhanced getters for hierarchical relationships
    public String getParentTag() {
        return parentTag;
    }

    public List<String> getChildTags() {
        return childTags;
    }

    public List<String> getChoiceGroup() {
        return choiceGroup;
    }

    public boolean isChoiceElement() {
        return isChoiceElement;
    }

    public String getChoiceGroupName() {
        return choiceGroupName;
    }

    /**
     * Abstract method to generate a valid value for this tag.
     * 
     * @return Generated string value
     */
    public abstract String generateValue();

    /**
     * Abstract method to validate a given value against tag rules.
     * 
     * @param value The value to validate
     * @return ValidationResult with validation status and any errors
     */
    public abstract ValidationResult validate(String value);

    /**
     * Generate XML representation of this tag with generated value.
     * 
     * @return XML string
     */
    public String generateXml() {
        return generateXml(generateValue());
    }

    /**
     * Generate XML representation of this tag with specific value.
     * 
     * @param value The value to use
     * @return XML string
     */
    public String generateXml(String value) {
        if (value == null) {
            value = generateValue();
        }
        return "<" + tagName + ">" + value + "</" + tagName + ">";
    }

    /**
     * Check if this field is mandatory
     * 
     * @return true if mandatory
     */
    public boolean isMandatory() {
        return FieldCategorizationService.FieldCategory.MANDATORY.equals(fieldCategory);
    }

    /**
     * Check if this field is optional
     * 
     * @return true if optional
     */
    public boolean isOptional() {
        return FieldCategorizationService.FieldCategory.OPTIONAL.equals(fieldCategory);
    }

    /**
     * Check if this field is conditional
     * 
     * @return true if conditional
     */
    public boolean isConditional() {
        return FieldCategorizationService.FieldCategory.CONDITIONAL.equals(fieldCategory);
    }

    /**
     * Set the field category for this tag
     * 
     * @param category The field category
     */
    public void setFieldCategory(FieldCategorizationService.FieldCategory category) {
        this.fieldCategory = category;
    }

    /**
     * Add a child tag to this tag
     * 
     * @param childTagName The child tag name
     */
    public void addChildTag(String childTagName) {
        if (!this.childTags.contains(childTagName)) {
            this.childTags.add(childTagName);
        }
    }

    /**
     * Set choice group for CHOICE elements
     * 
     * @param choiceGroupName The choice group name
     * @param choiceElements  The elements in this choice group
     */
    public void setChoiceGroup(String choiceGroupName, List<String> choiceElements) {
        this.choiceGroupName = choiceGroupName;
        this.choiceGroup = new ArrayList<>(choiceElements);
        this.isChoiceElement = true;
    }

    /**
     * Check if this tag has children
     * 
     * @return true if has children
     */
    public boolean hasChildren() {
        return !childTags.isEmpty();
    }

    /**
     * Get all mandatory child tags
     * 
     * @param tagRegistry The tag registry to look up child tags
     * @return List of mandatory child tag names
     */
    public List<String> getMandatoryChildren(Object tagRegistry) {
        List<String> mandatoryChildren = new ArrayList<>();
        for (String childTagName : childTags) {
            // This would need to be implemented with proper TagRegistry access
            // For now, we'll return empty list
        }
        return mandatoryChildren;
    }

    /**
     * Extract parent tag name from XPath
     * 
     * @param xpath The XPath string
     * @return Parent tag name or null
     */
    private String extractParentFromXpath(String xpath) {
        if (xpath == null || xpath.isEmpty()) {
            return null;
        }

        String[] parts = xpath.split("/");
        if (parts.length > 1) {
            return parts[parts.length - 2]; // Second to last part is parent
        }
        return null;
    }

    @Override
    public String toString() {
        return "Tag{" +
                "tagName='" + tagName + '\'' +
                ", name='" + name + '\'' +
                ", occurrence='" + occurrence + '\'' +
                ", length=" + length +
                '}';
    }
}
