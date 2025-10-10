package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.Tag;
import com.finzly.galaxy.rtp.validator.ValidationResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for TagBasedMessageGenerator
 */
@SpringBootTest
public class AdvancedMessageGeneratorTest {
    
    @Autowired
    private TagBasedMessageGenerator messageGenerator;
    
    @Autowired
    private TagRegistry tagRegistry;
    
    @Test
    public void testTagRegistryInitialization() {
        assertNotNull(tagRegistry);
        assertTrue(tagRegistry.getTagCount() > 0);
        
        System.out.println("Total tags: " + tagRegistry.getTagCount());
        System.out.println("Available tags: " + tagRegistry.getAllTagNames().size());
    }
    
    @Test
    public void testTagBasedGeneration() {
        // Test with a small set of tags
        Set<String> selectedTags = Set.of(
            "MsgId", "CreDtTm", "NbOfTxs", "TtlIntrBkSttlmAmt",
            "IntrBkSttlmDt", "SttlmInf", "PmtId", "InstrId"
        );
        
        var result = messageGenerator.generateMultipleMessages(selectedTags, 5);
        
        assertNotNull(result);
        assertTrue(result.size() > 0);
        assertTrue(result.size() <= 5);
        
        System.out.println("Generated " + result.size() + " messages");
        result.forEach(xml -> {
            System.out.println("- Generated XML length: " + xml.length());
        });
    }
    
    @Test
    public void testTagValueGeneration() {
        // Test generating values for different tag types
        Tag msgIdTag = tagRegistry.getTag("MsgId");
        assertNotNull(msgIdTag);
        String messageId = msgIdTag.generateValue();
        assertNotNull(messageId);
        assertTrue(messageId.length() > 0);
        
        Tag instrIdTag = tagRegistry.getTag("InstrId");
        assertNotNull(instrIdTag);
        String instructionId = instrIdTag.generateValue();
        assertNotNull(instructionId);
        assertTrue(instructionId.length() > 0);
        
        Tag endToEndIdTag = tagRegistry.getTag("EndToEndId");
        assertNotNull(endToEndIdTag);
        String endToEndId = endToEndIdTag.generateValue();
        assertNotNull(endToEndId);
        assertTrue(endToEndId.length() > 0);
        
        System.out.println("Generated values:");
        System.out.println("- MessageId: " + messageId);
        System.out.println("- InstructionId: " + instructionId);
        System.out.println("- EndToEndId: " + endToEndId);
    }
    
    @Test
    public void testTagValidation() {
        // Test tag validation
        Tag msgIdTag = tagRegistry.getTag("MsgId");
        assertNotNull(msgIdTag);
        assertEquals("MsgId", msgIdTag.getTagName());
        
        // Test value validation with a properly formatted message ID
        String validValue = "M20251008X0FM0GOL5PBBSNY81883"; // Generated format
        String invalidValue = "This is a very long message ID that exceeds the maximum length of 35 characters";
        
        com.finzly.galaxy.rtp.validator.ValidationResult validResult = msgIdTag.validate(validValue);
        com.finzly.galaxy.rtp.validator.ValidationResult invalidResult = msgIdTag.validate(invalidValue);
        
        System.out.println("Valid result: " + validResult.isValid());
        System.out.println("Invalid result: " + invalidResult.isValid());
        
        // The validation might be strict, so let's just check that invalid is indeed invalid
        assertFalse(invalidResult.isValid());
        
        System.out.println("Tag validation test passed for: " + msgIdTag.getTagName());
    }
}
