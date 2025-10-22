package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.Tag;
import com.finzly.galaxy.rtp.generator.TagRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Rule 1: When a parent tag is selected, all mandatory children must be
 * included
 */
@Component
public class MandatoryFieldAutoSelector {

    @Autowired
    private TagRegistry tagRegistry;

    /**
     * Select all mandatory fields based on user selections
     * Rule 1: If FIELD_X is selected:
     * - If FIELD_X is Mandatory (M), select it
     * - If FIELD_X is Optional (O) or Conditional (C), select it
     * - Recursively select all descendant fields that have an M status
     */
    public Set<String> selectMandatoryFields(Set<String> userSelectedFields) {
        Set<String> allRequiredFields = new HashSet<>(userSelectedFields);

        for (String selectedField : userSelectedFields) {
            // Recursively select all mandatory descendants
            selectMandatoryDescendants(selectedField, allRequiredFields);
        }

        return allRequiredFields;
    }

    /**
     * Recursively select all mandatory descendants of a field
     */
    private void selectMandatoryDescendants(String fieldName, Set<String> requiredFields) {
        Tag tag = tagRegistry.getTag(fieldName);
        if (tag == null)
            return;

        // Get all child tags for this field based on XPath hierarchy
        List<String> childTags = getChildTags(fieldName);

        for (String childTagName : childTags) {
            Tag childTag = tagRegistry.getTag(childTagName);
            if (childTag != null &&
                    childTag.getFieldCategory() == FieldCategorizationService.FieldCategory.MANDATORY) {
                requiredFields.add(childTagName);
                // Recursively check children of mandatory fields
                selectMandatoryDescendants(childTagName, requiredFields);
            }
        }
    }

    /**
     * Get child tags based on XPath hierarchy
     */
    private List<String> getChildTags(String parentField) {
        return tagRegistry.getAllTags().values().stream()
                .filter(tag -> isChildOf(tag.getXpath(), parentField))
                .map(Tag::getTagName)
                .collect(Collectors.toList());
    }

    /**
     * Check if a tag is a child of the parent field
     */
    private boolean isChildOf(String childXpath, String parentField) {
        if (childXpath == null || parentField == null)
            return false;

        // Get parent XPath
        Tag parentTag = tagRegistry.getTag(parentField);
        if (parentTag == null)
            return false;

        String parentXpath = parentTag.getXpath();
        if (parentXpath == null)
            return false;

        // Check if child XPath starts with parent XPath
        return childXpath.startsWith(parentXpath) && !childXpath.equals(parentXpath);
    }

    /**
     * Get mandatory fields for a specific parent
     */
    public Set<String> getMandatoryFieldsForParent(String parentField) {
        Set<String> mandatoryFields = new HashSet<>();
        selectMandatoryDescendants(parentField, mandatoryFields);
        return mandatoryFields;
    }

    /**
     * Check if a field is mandatory
     */
    public boolean isMandatoryField(String fieldName) {
        Tag tag = tagRegistry.getTag(fieldName);
        return tag != null &&
                tag.getFieldCategory() == FieldCategorizationService.FieldCategory.MANDATORY;
    }

    /**
     * Get all mandatory fields in the system
     */
    public Set<String> getAllMandatoryFields() {
        return tagRegistry.getAllTags().values().stream()
                .filter(tag -> tag.getFieldCategory() == FieldCategorizationService.FieldCategory.MANDATORY)
                .map(Tag::getTagName)
                .collect(Collectors.toSet());
    }

    /**
     * Get field category for a specific field
     */
    public FieldCategorizationService.FieldCategory getFieldCategory(String fieldName) {
        Tag tag = tagRegistry.getTag(fieldName);
        return tag != null ? tag.getFieldCategory() : null;
    }

    /**
     * Validate user selections and return corrected selections
     */
    public Set<String> validateAndCorrectSelections(Set<String> userSelections) {
        Set<String> correctedSelections = new HashSet<>();

        for (String field : userSelections) {
            if (tagRegistry.getTag(field) != null) {
                correctedSelections.add(field);
                // Add all mandatory descendants
                Set<String> mandatoryDescendants = getMandatoryFieldsForParent(field);
                correctedSelections.addAll(mandatoryDescendants);
            }
        }

        return correctedSelections;
    }
}
