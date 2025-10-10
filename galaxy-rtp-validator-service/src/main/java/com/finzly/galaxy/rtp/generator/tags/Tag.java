package com.finzly.galaxy.rtp.generator.tags;

import com.finzly.galaxy.rtp.validator.ValidationResult;
import com.finzly.galaxy.rtp.generator.FieldCategorizationService;
import java.util.List;
import java.util.Map;

/**
 * Abstract base class for all PACS.008 message tags.
 * Encapsulates common properties and behavior for XML tag generation and validation.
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
    }

    // Getters
    public String getTagName() { return tagName; }
    public String getName() { return name; }
    public String getXpath() { return xpath; }
    public String getIsoDescription() { return isoDescription; }
    public String getProductUsage() { return productUsage; }
    public String getXmlTag() { return xmlTag; }
    public String getOccurrence() { return occurrence; }
    public String getFormat() { return format; }
    public Integer getLength() { return length; }
    public String getRegex() { return regex; }
    public List<String> getRules() { return rules; }
    public Map<String, String> getReasonCodes() { return reasonCodes; }
    public List<String> getNotes() { return notes; }
    public String getExample() { return example; }
    public Map<String, String> getPermittedCodes() { return permittedCodes; }
    public String getContextualInfo() { return contextualInfo; }
    public String getFurtherInfoReference() { return furtherInfoReference; }
    public FieldCategorizationService.FieldCategory getFieldCategory() { return fieldCategory; }

    /**
     * Abstract method to generate a valid value for this tag.
     * @return Generated string value
     */
    public abstract String generateValue();

    /**
     * Abstract method to validate a given value against tag rules.
     * @param value The value to validate
     * @return ValidationResult with validation status and any errors
     */
    public abstract ValidationResult validate(String value);

    /**
     * Generate XML representation of this tag with generated value.
     * @return XML string
     */
    public String generateXml() {
        return generateXml(generateValue());
    }

    /**
     * Generate XML representation of this tag with specific value.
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
     * @return true if mandatory
     */
    public boolean isMandatory() {
        return FieldCategorizationService.FieldCategory.MANDATORY.equals(fieldCategory);
    }
    
    /**
     * Check if this field is optional
     * @return true if optional
     */
    public boolean isOptional() {
        return FieldCategorizationService.FieldCategory.OPTIONAL.equals(fieldCategory);
    }
    
    /**
     * Check if this field is conditional
     * @return true if conditional
     */
    public boolean isConditional() {
        return FieldCategorizationService.FieldCategory.CONDITIONAL.equals(fieldCategory);
    }
    
    /**
     * Set the field category for this tag
     * @param category The field category
     */
    public void setFieldCategory(FieldCategorizationService.FieldCategory category) {
        this.fieldCategory = category;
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
