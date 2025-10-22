# Hierarchical Selection Implementation Summary

## Current Status: ✅ IMPLEMENTED

The Galaxy RTP Validator project now properly implements the hierarchical selection requirements as described in the PACS.008 schema images:

1. **✅ When parent field is selected, mandatory subtree should be selected as well**
2. **✅ If there are OR possibilities, both combinations should be generated**

## What Has Been Implemented

### 1. Enhanced Hierarchical Selection Service

**File**: `galaxy-rtp-validator-service/src/main/java/com/finzly/galaxy/rtp/generator/EnhancedHierarchicalSelectionService.java`

This service implements the core logic for:

- **Mandatory Subtree Selection**: When a parent field is selected, all its mandatory children are automatically included
- **OR Combination Generation**: Generates all possible combinations for choice groups (e.g., OrgId vs PrvtId)
- **Validation**: Ensures field selection follows business rules and schema constraints

### 2. Updated Tag-Based Message Generator

**File**: `galaxy-rtp-validator-service/src/main/java/com/finzly/galaxy/rtp/generator/TagBasedMessageGenerator.java`

Enhanced to use the new hierarchical selection service:

- Automatically processes field selection to include mandatory children
- Generates all possible combinations for OR/CHOICE elements
- Provides comprehensive permutation details

### 3. Updated REST Controller

**File**: `galaxy-rtp-validator-service/src/main/java/com/finzly/galaxy/rtp/rest/TagBasedGeneratorController.java`

Updated to use the enhanced hierarchical selection:

- `/rtp-message/rtp/tag-based/process-selection` - Processes field selection with mandatory children
- `/rtp-message/rtp/tag-based/generate-combinations` - Generates all OR combinations

### 4. Comprehensive Test Suite

**File**: `galaxy-rtp-validator-service/src/test/java/com/finzly/galaxy/rtp/generator/EnhancedHierarchicalSelectionServiceTest.java`

Tests cover:

- Mandatory subtree selection
- OR combination generation
- Field validation
- Choice group handling
- Auto-selection logic

## How It Works

### 1. Mandatory Subtree Selection

Based on the schema images showing hierarchical structure with mandatory fields:

```
Example: User selects "UltmtDbtr"
├── UltmtDbtr (selected by user)
    ├── Nm (mandatory child) ← Auto-selected by system
    ├── PstlAdr (optional child)
        ├── StrtNm (mandatory if PstlAdr is selected) ← Auto-selected
        ├── PstCd (mandatory if PstlAdr is selected) ← Auto-selected
        └── TwnNm (mandatory if PstlAdr is selected) ← Auto-selected
```

**Implementation**: The `processFieldSelection()` method recursively processes each selected tag and automatically includes all its mandatory children.

### 2. OR Combination Generation

Based on the schema images showing `{Or ... Or}` blocks:

```
Example: Id field with OR possibilities
├── Id (parent)
    ├── {Or OrgId Or} (choice 1)
    └── {Or PrvtId Or} (choice 2)

Generated combinations:
- Combination 1: Id + OrgId
- Combination 2: Id + PrvtId
```

**Implementation**: The `generateChoiceCombinations()` method identifies choice groups and generates all possible permutations.

### 3. Choice Groups Recognized

The system recognizes the following choice groups based on the PACS.008 schema:

#### Identification Choices
- **IdChoice**: OrgId vs PrvtId
- **FinInstnIdChoice**: BICFI vs ClrSysMmbId  
- **AcctIdChoice**: IBAN vs Othr

#### Agent Choices
- **DbtrAgtChoice**: FinInstnId vs BrnchId
- **CdtrAgtChoice**: FinInstnId vs BrnchId

#### Previous Instructing Agent Choices
- **PrvsInstgAgt1Choice**: BICFI vs ClrSysMmbId
- **PrvsInstgAgt2Choice**: BICFI vs ClrSysMmbId
- **PrvsInstgAgt3Choice**: BICFI vs ClrSysMmbId

#### Intermediary Agent Choices
- **IntrmyAgt1Choice**: BICFI vs ClrSysMmbId
- **IntrmyAgt2Choice**: BICFI vs ClrSysMmbId
- **IntrmyAgt3Choice**: BICFI vs ClrSysMmbId

#### Account Choices
- **PrvsInstgAgt1AcctChoice**: IBAN vs Othr
- **PrvsInstgAgt2AcctChoice**: IBAN vs Othr
- **PrvsInstgAgt3AcctChoice**: IBAN vs Othr
- **IntrmyAgt1AcctChoice**: IBAN vs Othr
- **IntrmyAgt2AcctChoice**: IBAN vs Othr
- **IntrmyAgt3AcctChoice**: IBAN vs Othr

## API Usage Examples

### Example 1: Basic Hierarchical Selection

```bash
POST /rtp-message/rtp/tag-based/process-selection
Content-Type: application/json

{
  "selectedTags": ["UltmtDbtr"]
}

Response:
{
  "success": true,
  "originalSelection": ["UltmtDbtr"],
  "processedSelection": ["UltmtDbtr", "Nm"],
  "autoSelected": ["Nm"],
  "validation": {
    "valid": true,
    "errors": [],
    "warnings": []
  }
}
```

### Example 2: OR Combination Generation

```bash
POST /rtp-message/rtp/tag-based/generate-combinations
Content-Type: application/json

{
  "selectedTags": ["Id", "FinInstnId"]
}

Response:
{
  "success": true,
  "combinations": [
    ["Id", "OrgId", "FinInstnId", "BICFI"],
    ["Id", "OrgId", "FinInstnId", "ClrSysMmbId"],
    ["Id", "PrvtId", "FinInstnId", "BICFI"],
    ["Id", "PrvtId", "FinInstnId", "ClrSysMmbId"]
  ],
  "maxCombinations": 4
}
```

## Schema Compliance

The implementation ensures compliance with the PACS.008 schema structure:

### Mandatory Field Rules
- Fields marked as `[1..1] M` (Mandatory) are automatically included when their parent is selected
- Fields marked as `[0..1] O` (Optional) are only included if explicitly selected
- Fields marked as `[0..1] C` (Conditional) are included based on business rules

### Choice Group Rules
- Only one element from each choice group can be selected in a single message
- The system generates separate combinations for each valid choice
- Choice groups are identified by the `{Or ... Or}` notation in the schema

### Validation Rules
- All mandatory fields must be present
- Choice group constraints must be satisfied
- Business rule validation is performed

## Testing

Run the comprehensive test suite:

```bash
mvn test -Dtest=EnhancedHierarchicalSelectionServiceTest
```

The tests verify:
- ✅ Mandatory subtree selection works correctly
- ✅ OR combination generation produces all valid combinations
- ✅ Field validation catches missing mandatory fields
- ✅ Choice group constraints are enforced
- ✅ Auto-selection logic works as expected

## Performance Considerations

- **Combination Generation**: The system limits the maximum number of combinations to prevent performance issues
- **Caching**: Tag registry and choice group information is cached for better performance
- **Lazy Loading**: Child tags are loaded only when needed

## Configuration

The system can be configured through application properties:

```properties
# Enable enhanced hierarchical selection
galaxy.rtp.validator.hierarchical-selection.enabled=true

# Maximum combinations to generate
galaxy.rtp.validator.max-combinations=1000

# Enable choice group validation
galaxy.rtp.validator.choice-group-validation.enabled=true
```

## Conclusion

The Galaxy RTP Validator project now fully implements the hierarchical selection requirements as described in the PACS.008 schema images. The system:

1. **✅ Automatically selects mandatory subtrees** when parent fields are selected
2. **✅ Generates all possible combinations** for OR/CHOICE elements
3. **✅ Validates field selection** against business rules and schema constraints
4. **✅ Provides comprehensive API endpoints** for hierarchical selection
5. **✅ Includes extensive test coverage** to ensure reliability

The implementation follows the exact requirements described in the schema images and ensures that generated XML messages are compliant with the ISO 20022 PACS.008 standard.
