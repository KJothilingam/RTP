package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.tags.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple test class to validate field categorization implementation.
 * Tests the FieldCategorizationService directly without Spring context.
 */
public class FieldCategorizationSimpleTest {
    
    @Test
    public void testFieldCategorizationService() {
        FieldCategorizationService service = new FieldCategorizationService();
        service.configFileName = "field-categorization-config.yaml";
        service.loadFieldCategorization();
        
        // Test the service directly
        Map<String, Integer> serviceStats = service.getFieldCategoryStatistics();
        
        System.out.println("Field Categorization Service Statistics:");
        System.out.println("Mandatory: " + serviceStats.get("MANDATORY"));
        System.out.println("Optional: " + serviceStats.get("OPTIONAL"));
        System.out.println("Conditional: " + serviceStats.get("CONDITIONAL"));
        
        // Test specific field categorizations
        assertTrue(service.isMandatory("MsgId"), "MsgId should be mandatory");
        assertTrue(service.isOptional("UETR"), "UETR should be optional");
        assertTrue(service.isConditional("DbtrId"), "DbtrId should be conditional");
        
        // Test field category retrieval
        assertEquals(FieldCategorizationService.FieldCategory.MANDATORY, 
                    service.getFieldCategory("MsgId"));
        assertEquals(FieldCategorizationService.FieldCategory.OPTIONAL, 
                    service.getFieldCategory("UETR"));
        assertEquals(FieldCategorizationService.FieldCategory.CONDITIONAL, 
                    service.getFieldCategory("DbtrId"));
        
        // Test that we have reasonable field counts
        assertTrue(serviceStats.get("MANDATORY") > 0, "Should have some mandatory fields");
        assertTrue(serviceStats.get("OPTIONAL") > 0, "Should have some optional fields");
        assertTrue(serviceStats.get("CONDITIONAL") > 0, "Should have some conditional fields");
        
        System.out.println("Field categorization service test passed!");
    }
    
    @Test
    public void testFieldCategorizationMapping() {
        FieldCategorizationService service = new FieldCategorizationService();
        service.configFileName = "field-categorization-config.yaml";
        service.loadFieldCategorization();
        
        // Test key mandatory fields
        assertTrue(service.isMandatory("MsgId"), "MsgId should be mandatory");
        assertTrue(service.isMandatory("CreDtTm"), "CreDtTm should be mandatory");
        assertTrue(service.isMandatory("NbOfTxs"), "NbOfTxs should be mandatory");
        assertTrue(service.isMandatory("TtlIntrBkSttlmAmt"), "TtlIntrBkSttlmAmt should be mandatory");
        assertTrue(service.isMandatory("Ccy"), "Ccy should be mandatory");
        assertTrue(service.isMandatory("IntrBkSttlmDt"), "IntrBkSttlmDt should be mandatory");
        assertTrue(service.isMandatory("SttlmInf"), "SttlmInf should be mandatory");
        assertTrue(service.isMandatory("SttlmMtd"), "SttlmMtd should be mandatory");
        assertTrue(service.isMandatory("ClrSys"), "ClrSys should be mandatory");
        assertTrue(service.isMandatory("Cd"), "Cd should be mandatory");
        assertTrue(service.isMandatory("CdtTrfTxInf"), "CdtTrfTxInf should be mandatory");
        assertTrue(service.isMandatory("PmtId"), "PmtId should be mandatory");
        assertTrue(service.isMandatory("InstrId"), "InstrId should be mandatory");
        assertTrue(service.isMandatory("EndToEndId"), "EndToEndId should be mandatory");
        assertTrue(service.isMandatory("TxId"), "TxId should be mandatory");
        assertTrue(service.isMandatory("PmtTpInf"), "PmtTpInf should be mandatory");
        assertTrue(service.isMandatory("SvcLvl"), "SvcLvl should be mandatory");
        assertTrue(service.isMandatory("SvcLvlCd"), "SvcLvlCd should be mandatory");
        assertTrue(service.isMandatory("LclInstrm"), "LclInstrm should be mandatory");
        assertTrue(service.isMandatory("LclInstrmPrtry"), "LclInstrmPrtry should be mandatory");
        assertTrue(service.isMandatory("CtgyPurp"), "CtgyPurp should be mandatory");
        assertTrue(service.isMandatory("CtgyPurpPrtry"), "CtgyPurpPrtry should be mandatory");
        assertTrue(service.isMandatory("IntrBkSttlmAmt"), "IntrBkSttlmAmt should be mandatory");
        assertTrue(service.isMandatory("IntrBkSttlmAmtCcy"), "IntrBkSttlmAmtCcy should be mandatory");
        assertTrue(service.isMandatory("ChrgBr"), "ChrgBr should be mandatory");
        
        // Test key optional fields
        assertTrue(service.isOptional("UETR"), "UETR should be optional");
        assertTrue(service.isOptional("ClrSysRef"), "ClrSysRef should be optional");
        assertTrue(service.isOptional("PrvsInstgAgt1"), "PrvsInstgAgt1 should be optional");
        assertTrue(service.isOptional("PrvsInstgAgt2"), "PrvsInstgAgt2 should be optional");
        assertTrue(service.isOptional("PrvsInstgAgt3"), "PrvsInstgAgt3 should be optional");
        assertTrue(service.isOptional("IntrmyAgt2"), "IntrmyAgt2 should be optional");
        assertTrue(service.isOptional("IntrmyAgt3"), "IntrmyAgt3 should be optional");
        assertTrue(service.isOptional("InstdAgt"), "InstdAgt should be optional");
        assertTrue(service.isOptional("InstgAgt"), "InstgAgt should be optional");
        assertTrue(service.isOptional("InitgPty"), "InitgPty should be optional");
        assertTrue(service.isOptional("InstrForCdtrAgt"), "InstrForCdtrAgt should be optional");
        assertTrue(service.isOptional("RmtInf"), "RmtInf should be optional");
        assertTrue(service.isOptional("Ustrd"), "Ustrd should be optional");
        assertTrue(service.isMandatory("Strd"), "Strd should be mandatory");
        assertTrue(service.isOptional("RfrdDocInf"), "RfrdDocInf should be optional");
        assertTrue(service.isOptional("RltdRmtInf"), "RltdRmtInf should be optional");
        assertTrue(service.isMandatory("Purp"), "Purp should be mandatory");
        assertTrue(service.isConditional("Invcr"), "Invcr should be conditional");
        assertTrue(service.isConditional("Invcee"), "Invcee should be conditional");
        assertTrue(service.isOptional("DscntApldAmt"), "DscntApldAmt should be optional");
        
        // Test key conditional fields
        assertTrue(service.isConditional("InitgPtyId"), "InitgPtyId should be conditional");
        assertTrue(service.isConditional("DbtrId"), "DbtrId should be conditional");
        assertTrue(service.isMandatory("DbtrIdOrgId"), "DbtrIdOrgId should be mandatory");
        assertTrue(service.isMandatory("DbtrIdPrvtId"), "DbtrIdPrvtId should be mandatory");
        assertTrue(service.isConditional("DbtrPstlAdr"), "DbtrPstlAdr should be conditional");
        assertTrue(service.isMandatory("DbtrAcct"), "DbtrAcct should be mandatory");
        assertTrue(service.isConditional("CdtrId"), "CdtrId should be conditional");
        assertTrue(service.isMandatory("CdtrIdOrgId"), "CdtrIdOrgId should be mandatory");
        assertTrue(service.isMandatory("CdtrIdPrvtId"), "CdtrIdPrvtId should be mandatory");
        assertTrue(service.isOptional("CdtrPstlAdr"), "CdtrPstlAdr should be optional");
        assertTrue(service.isConditional("CdtrAcctPrxy"), "CdtrAcctPrxy should be conditional");
        assertTrue(service.isConditional("UltmtDbtr"), "UltmtDbtr should be conditional");
        assertTrue(service.isConditional("UltmtDbtrId"), "UltmtDbtrId should be conditional");
        assertTrue(service.isMandatory("UltmtDbtrNm"), "UltmtDbtrNm should be mandatory");
        assertTrue(service.isConditional("UltmtDbtrPstlAdr"), "UltmtDbtrPstlAdr should be conditional");
        assertTrue(service.isConditional("UltmtCdtr"), "UltmtCdtr should be conditional");
        assertTrue(service.isConditional("UltmtCdtrId"), "UltmtCdtrId should be conditional");
        assertTrue(service.isConditional("UltmtCdtrNm"), "UltmtCdtrNm should be conditional");
        assertTrue(service.isConditional("UltmtCdtrPstlAdr"), "UltmtCdtrPstlAdr should be conditional");
        
        System.out.println("Field categorization mapping test passed!");
    }
    
    @Test
    public void testFieldCategoryEnum() {
        // Test the enum values
        assertEquals("M", FieldCategorizationService.FieldCategory.MANDATORY.getCode());
        assertEquals("O", FieldCategorizationService.FieldCategory.OPTIONAL.getCode());
        assertEquals("C", FieldCategorizationService.FieldCategory.CONDITIONAL.getCode());
        
        assertEquals("Mandatory", FieldCategorizationService.FieldCategory.MANDATORY.getDescription());
        assertEquals("Optional", FieldCategorizationService.FieldCategory.OPTIONAL.getDescription());
        assertEquals("Conditional", FieldCategorizationService.FieldCategory.CONDITIONAL.getDescription());
        
        System.out.println("Field category enum test passed!");
    }
}
