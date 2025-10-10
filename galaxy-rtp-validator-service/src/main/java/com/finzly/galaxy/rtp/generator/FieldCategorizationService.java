package com.finzly.galaxy.rtp.generator;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Service to manage field categorization based on RTP Message Specification.
 * Loads field categorization from YAML configuration file.
 * Expected: 266 total fields (148 Mandatory, 56 Optional, 62 Conditional)
 */
@Service
public class FieldCategorizationService {
    
    @Value("${field.categorization.config:field-categorization-config.yaml}")
    public String configFileName;
    
    private Map<String, FieldCategory> fieldCategories = new HashMap<>();
    
    /**
     * Enum for field categories
     */
    public enum FieldCategory {
        MANDATORY("M", "Mandatory"),
        OPTIONAL("O", "Optional"), 
        CONDITIONAL("C", "Conditional");
        
        private final String code;
        private final String description;
        
        FieldCategory(String code, String description) {
            this.code = code;
            this.description = description;
        }
        
        public String getCode() { return code; }
        public String getDescription() { return description; }
    }
    
    @PostConstruct
    public void loadFieldCategorization() {
        Yaml yaml = new Yaml();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(configFileName)) {
            if (inputStream == null) {
                System.err.println("Warning: Field categorization config file not found: " + configFileName);
                System.err.println("Using default categorization.");
                return;
            }
            
            Map<String, String> data = yaml.load(inputStream);
            if (data != null) {
                data.forEach((fieldName, categoryString) -> {
                    try {
                        fieldCategories.put(fieldName, FieldCategory.valueOf(categoryString.toUpperCase()));
                    } catch (IllegalArgumentException e) {
                        System.err.println("Invalid field category '" + categoryString + "' for field '" + fieldName + "'. Defaulting to OPTIONAL.");
                        fieldCategories.put(fieldName, FieldCategory.OPTIONAL);
                    }
                });
                
                // Print statistics
                Map<String, Integer> stats = getFieldCategoryStatistics();
                System.out.println("=== Field Categorization Loaded ===");
                System.out.println("Total Fields: " + fieldCategories.size());
                System.out.println("Mandatory: " + stats.get("MANDATORY"));
                System.out.println("Optional: " + stats.get("OPTIONAL"));
                System.out.println("Conditional: " + stats.get("CONDITIONAL"));
                System.out.println("===================================");
            }
        } catch (Exception e) {
            System.err.println("Error loading field categorization config: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get the category for a specific field
     */
    public FieldCategory getFieldCategory(String fieldName) {
        return fieldCategories.getOrDefault(fieldName, FieldCategory.OPTIONAL);
    }
    
    /**
     * Check if a field is mandatory
     */
    public boolean isMandatory(String fieldName) {
        return FieldCategory.MANDATORY.equals(getFieldCategory(fieldName));
    }
    
    /**
     * Check if a field is optional
     */
    public boolean isOptional(String fieldName) {
        return FieldCategory.OPTIONAL.equals(getFieldCategory(fieldName));
    }
    
    /**
     * Check if a field is conditional
     */
    public boolean isConditional(String fieldName) {
        return FieldCategory.CONDITIONAL.equals(getFieldCategory(fieldName));
    }
    
    /**
     * Get all field categories
     */
    public Map<String, FieldCategory> getAllFieldCategories() {
        return Collections.unmodifiableMap(fieldCategories);
    }
    
    /**
     * Get statistics about field categorization
     */
    public Map<String, Integer> getFieldCategoryStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("MANDATORY", 0);
        stats.put("OPTIONAL", 0);
        stats.put("CONDITIONAL", 0);
        
        for (FieldCategory category : fieldCategories.values()) {
            stats.put(category.name(), stats.get(category.name()) + 1);
        }
        
        return stats;
    }
}