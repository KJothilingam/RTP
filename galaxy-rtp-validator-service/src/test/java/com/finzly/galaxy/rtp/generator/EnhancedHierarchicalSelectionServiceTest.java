package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.Tag;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.*;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Test class for EnhancedHierarchicalSelectionService.
 * Tests the hierarchical selection logic and OR combination generation.
 */
@RunWith(MockitoJUnitRunner.class)
public class EnhancedHierarchicalSelectionServiceTest {

    @Mock
    private TagRegistry tagRegistry;

    @Mock
    private FieldCategorizationService fieldCategorizationService;

    private EnhancedHierarchicalSelectionService service;

    @Before
    public void setUp() {
        service = new EnhancedHierarchicalSelectionService();
        // Use reflection to inject mocks
        try {
            java.lang.reflect.Field tagRegistryField = EnhancedHierarchicalSelectionService.class.getDeclaredField("tagRegistry");
            tagRegistryField.setAccessible(true);
            tagRegistryField.set(service, tagRegistry);

            java.lang.reflect.Field fieldCategorizationField = EnhancedHierarchicalSelectionService.class.getDeclaredField("fieldCategorizationService");
            fieldCategorizationField.setAccessible(true);
            fieldCategorizationField.set(service, fieldCategorizationService);
        } catch (Exception e) {
            throw new RuntimeException("Failed to inject dependencies", e);
        }
    }

    @Test
    public void testProcessFieldSelection_WithMandatoryChildren() {
        // Arrange
        Set<String> selectedTags = new HashSet<>(Arrays.asList("UltmtDbtr"));
        
        Tag parentTag = mock(Tag.class);
        Tag childTag = mock(Tag.class);
        
        when(tagRegistry.getTag("UltmtDbtr")).thenReturn(parentTag);
        when(tagRegistry.getTag("Nm")).thenReturn(childTag);
        when(parentTag.getChildTags()).thenReturn(Arrays.asList("Nm"));
        when(childTag.isMandatory()).thenReturn(true);
        when(childTag.getChildTags()).thenReturn(Collections.emptyList());

        // Act
        Set<String> result = service.processFieldSelection(selectedTags);

        // Assert
        assertTrue("Should contain original selection", result.contains("UltmtDbtr"));
        assertTrue("Should contain mandatory child", result.contains("Nm"));
        assertEquals("Should have 2 tags total", 2, result.size());
    }

    @Test
    public void testGenerateChoiceCombinations_WithORPossibilities() {
        // Arrange
        Set<String> selectedTags = new HashSet<>(Arrays.asList("Id"));
        
        Tag idTag = mock(Tag.class);
        Tag orgIdTag = mock(Tag.class);
        Tag prvtIdTag = mock(Tag.class);
        
        when(tagRegistry.getTag("Id")).thenReturn(idTag);
        when(tagRegistry.getTag("OrgId")).thenReturn(orgIdTag);
        when(tagRegistry.getTag("PrvtId")).thenReturn(prvtIdTag);
        
        when(idTag.getChildTags()).thenReturn(Arrays.asList("OrgId", "PrvtId"));
        when(orgIdTag.isMandatory()).thenReturn(false);
        when(prvtIdTag.isMandatory()).thenReturn(false);
        when(orgIdTag.getChildTags()).thenReturn(Collections.emptyList());
        when(prvtIdTag.getChildTags()).thenReturn(Collections.emptyList());

        // Act
        List<Set<String>> combinations = service.generateChoiceCombinations(selectedTags);

        // Assert
        assertTrue("Should have multiple combinations for OR possibilities", combinations.size() > 1);
        
        // Check that each combination has only one choice from each OR group
        for (Set<String> combination : combinations) {
            assertTrue("Each combination should contain the original selection", combination.contains("Id"));
            
            // Should have either OrgId or PrvtId, but not both
            boolean hasOrgId = combination.contains("OrgId");
            boolean hasPrvtId = combination.contains("PrvtId");
            assertTrue("Should have either OrgId or PrvtId, but not both", 
                      (hasOrgId && !hasPrvtId) || (!hasOrgId && hasPrvtId));
        }
    }

    @Test
    public void testValidateFieldSelection_WithMissingMandatoryFields() {
        // Arrange
        Set<String> selectedTags = new HashSet<>(Arrays.asList("MsgId")); // Missing other mandatory fields
        
        Tag mandatoryTag = mock(Tag.class);
        when(mandatoryTag.getTagName()).thenReturn("CreDtTm");
        when(mandatoryTag.isMandatory()).thenReturn(true);
        
        when(tagRegistry.getMandatoryTags()).thenReturn(Arrays.asList(mandatoryTag));
        when(tagRegistry.getTag(anyString())).thenReturn(mock(Tag.class));

        // Act
        Map<String, Object> result = service.validateFieldSelection(selectedTags);

        // Assert
        assertFalse("Should be invalid due to missing mandatory fields", (Boolean) result.get("valid"));
        @SuppressWarnings("unchecked")
        List<String> errors = (List<String>) result.get("errors");
        assertTrue("Should have errors", !errors.isEmpty());
        assertTrue("Should mention missing mandatory fields", 
                  errors.stream().anyMatch(error -> error.contains("Missing mandatory fields")));
    }

    @Test
    public void testCalculateMaxCombinations_WithMultipleChoiceGroups() {
        // Arrange
        Set<String> selectedTags = new HashSet<>(Arrays.asList("Id", "FinInstnId"));
        
        Tag idTag = mock(Tag.class);
        Tag finInstnIdTag = mock(Tag.class);
        
        when(tagRegistry.getTag("Id")).thenReturn(idTag);
        when(tagRegistry.getTag("FinInstnId")).thenReturn(finInstnIdTag);
        when(idTag.getChildTags()).thenReturn(Arrays.asList("OrgId", "PrvtId"));
        when(finInstnIdTag.getChildTags()).thenReturn(Arrays.asList("BICFI", "ClrSysMmbId"));
        when(idTag.isChoiceElement()).thenReturn(true);
        when(finInstnIdTag.isChoiceElement()).thenReturn(true);
        when(idTag.getChoiceGroupName()).thenReturn("IdChoice");
        when(finInstnIdTag.getChoiceGroupName()).thenReturn("FinInstnIdChoice");

        // Act
        int maxCombinations = service.calculateMaxCombinations(selectedTags);

        // Assert
        assertEquals("Should calculate 4 combinations (2 * 2)", 4, maxCombinations);
    }

    @Test
    public void testGetAutoSelectedFields() {
        // Arrange
        String selectedTag = "UltmtDbtr";
        
        Tag parentTag = mock(Tag.class);
        Tag childTag = mock(Tag.class);
        
        when(tagRegistry.getTag("UltmtDbtr")).thenReturn(parentTag);
        when(tagRegistry.getTag("Nm")).thenReturn(childTag);
        when(parentTag.getChildTags()).thenReturn(Arrays.asList("Nm"));
        when(childTag.isMandatory()).thenReturn(true);
        when(childTag.getChildTags()).thenReturn(Collections.emptyList());

        // Act
        Set<String> autoSelected = service.getAutoSelectedFields(selectedTag);

        // Assert
        assertTrue("Should auto-select mandatory child", autoSelected.contains("Nm"));
        assertFalse("Should not include the original selection", autoSelected.contains("UltmtDbtr"));
    }

    @Test
    public void testGetChoiceGroupInfo() {
        // Arrange
        Set<String> selectedTags = new HashSet<>(Arrays.asList("Id", "FinInstnId"));
        
        Tag idTag = mock(Tag.class);
        Tag finInstnIdTag = mock(Tag.class);
        
        when(tagRegistry.getTag("Id")).thenReturn(idTag);
        when(tagRegistry.getTag("FinInstnId")).thenReturn(finInstnIdTag);
        when(idTag.getChildTags()).thenReturn(Arrays.asList("OrgId", "PrvtId"));
        when(finInstnIdTag.getChildTags()).thenReturn(Arrays.asList("BICFI", "ClrSysMmbId"));
        when(idTag.isChoiceElement()).thenReturn(true);
        when(finInstnIdTag.isChoiceElement()).thenReturn(true);
        when(idTag.getChoiceGroupName()).thenReturn("IdChoice");
        when(finInstnIdTag.getChoiceGroupName()).thenReturn("FinInstnIdChoice");

        // Act
        Map<String, Object> info = service.getChoiceGroupInfo(selectedTags);

        // Assert
        assertTrue("Should have choice groups", (Boolean) info.get("hasChoices"));
        assertTrue("Should have max combinations > 1", (Integer) info.get("maxCombinations") > 1);
        assertNotNull("Should have choice groups map", info.get("choiceGroups"));
    }
}
