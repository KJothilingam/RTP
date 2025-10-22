# Enhanced Hierarchical Selection System

## Overview

The Enhanced Hierarchical Selection System implements the requirements described in the PACS.008 schema images:

1. **When parent field is selected, mandatory subtree should be selected as well**
2. **If there are OR possibilities, both combinations should be generated**

This system ensures that XML message generation follows the hierarchical structure and choice constraints defined in the ISO 20022 PACS.008 schema.

## Key Features

### 1. Mandatory Subtree Selection

When a parent field is selected, the system automatically includes all its mandatory children based on the schema structure:

```
Example: If "UltmtDbtr" is selected
├── UltmtDbtr (parent)
    ├── Nm (mandatory child) ← Auto-selected
    ├── PstlAdr (optional child)
        ├── StrtNm (mandatory if PstlAdr is selected) ← Auto-selected
        ├── PstCd (mandatory if PstlAdr is selected) ← Auto-selected
        └── TwnNm (mandatory if PstlAdr is selected) ← Auto-selected
```

### 2. OR Combination Generation

The system generates all possible combinations for OR/CHOICE elements:

```
Example: Id field with OR possibilities
├── Id (parent)
    ├── {Or OrgId Or} (choice 1)
    └── {Or PrvtId Or} (choice 2)

Generated combinations:
- Combination 1: Id + OrgId
- Combination 2: Id + PrvtId
```

## Implementation Details

### Core Components

1. **EnhancedHierarchicalSelectionService**: Main service handling hierarchical selection logic
2. **TagBasedMessageGenerator**: Updated to use enhanced hierarchical selection
3. **TagBasedGeneratorController**: REST endpoints for hierarchical selection

### Key Methods

#### `processFieldSelection(Set<String> selectedTags)`
- Processes initial tag selection
- Automatically includes mandatory children
- Returns complete set of tags including auto-selected ones

#### `generateChoiceCombinations(Set<String> selectedTags)`
- Generates all possible combinations for OR/CHOICE elements
- Creates separate combinations for each OR possibility
- Returns list of all valid tag combinations

#### `validateFieldSelection(Set<String> selectedTags)`
- Validates field selection against business rules
- Checks for missing mandatory fields
- Validates choice group constraints

### Choice Groups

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

## Usage Examples

### Example 1: Basic Hierarchical Selection

```java
// User selects: ["UltmtDbtr"]
Set<String> selectedTags = new HashSet<>(Arrays.asList("UltmtDbtr"));

// System processes and returns: ["UltmtDbtr", "Nm"]
Set<String> processedTags = hierarchicalSelectionService.processFieldSelection(selectedTags);
```

### Example 2: OR Combination Generation

```java
// User selects: ["Id"]
Set<String> selectedTags = new HashSet<>(Arrays.asList("Id"));

// System generates combinations:
// Combination 1: ["Id", "OrgId"]
// Combination 2: ["Id", "PrvtId"]
List<Set<String>> combinations = hierarchicalSelectionService.generateChoiceCombinations(selectedTags);
```

### Example 3: Complex Selection with Multiple Choice Groups

```java
// User selects: ["Id", "FinInstnId"]
Set<String> selectedTags = new HashSet<>(Arrays.asList("Id", "FinInstnId"));

// System generates 4 combinations:
// 1. ["Id", "OrgId", "FinInstnId", "BICFI"]
// 2. ["Id", "OrgId", "FinInstnId", "ClrSysMmbId"]
// 3. ["Id", "PrvtId", "FinInstnId", "BICFI"]
// 4. ["Id", "PrvtId", "FinInstnId", "ClrSysMmbId"]
List<Set<String>> combinations = hierarchicalSelectionService.generateChoiceCombinations(selectedTags);
```

## API Endpoints

### Process Field Selection
```
POST /rtp-message/rtp/tag-based/process-selection
Content-Type: application/json

{
  "selectedTags": ["UltmtDbtr", "Id"]
}

Response:
{
  "success": true,
  "originalSelection": ["UltmtDbtr", "Id"],
  "processedSelection": ["UltmtDbtr", "Nm", "Id", "OrgId"],
  "autoSelected": ["Nm", "OrgId"],
  "validation": {
    "valid": true,
    "errors": [],
    "warnings": []
  },
  "generatedAt": "2024-01-15T10:30:00"
}
```

### Generate Choice Combinations
```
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
  "maxCombinations": 4,
  "generatedAt": "2024-01-15T10:30:00"
}
```

## Schema Compliance

The system ensures compliance with the PACS.008 schema structure:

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

The system includes comprehensive tests:

- **Unit Tests**: Test individual methods and logic
- **Integration Tests**: Test end-to-end functionality
- **Schema Compliance Tests**: Verify adherence to PACS.008 schema

### Running Tests

```bash
mvn test -Dtest=EnhancedHierarchicalSelectionServiceTest
```

## Configuration

The system can be configured through the following properties:

```properties
# Enable enhanced hierarchical selection
galaxy.rtp.validator.hierarchical-selection.enabled=true

# Maximum combinations to generate
galaxy.rtp.validator.max-combinations=1000

# Enable choice group validation
galaxy.rtp.validator.choice-group-validation.enabled=true
```

## Performance Considerations

- **Combination Generation**: The system limits the maximum number of combinations to prevent performance issues
- **Caching**: Tag registry and choice group information is cached for better performance
- **Lazy Loading**: Child tags are loaded only when needed

## Troubleshooting

### Common Issues

1. **Missing Mandatory Fields**: Check that all required parent fields are selected
2. **Invalid Choice Groups**: Ensure only one element per choice group is selected
3. **Performance Issues**: Reduce the number of selected tags or enable combination limits

### Debug Logging

Enable debug logging to troubleshoot issues:

```properties
logging.level.com.finzly.galaxy.rtp.generator.EnhancedHierarchicalSelectionService=DEBUG
```

## Future Enhancements

1. **Dynamic Choice Groups**: Support for runtime choice group definition
2. **Advanced Validation**: More sophisticated business rule validation
3. **Performance Optimization**: Improved algorithms for large combination sets
4. **UI Integration**: Enhanced user interface for tag selection

## Conclusion

The Enhanced Hierarchical Selection System provides a robust solution for handling the complex hierarchical structure and choice constraints of the PACS.008 schema. It ensures that generated XML messages are compliant with the ISO 20022 standard while providing flexibility for testing various scenarios through comprehensive combination generation.
