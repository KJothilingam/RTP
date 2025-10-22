# Corrected Message Generation Implementation

## Overview

This implementation provides a corrected message generation system for PACS.008 RTP messages based on three fundamental rules:

1. **Rule 1**: Auto-select mandatory fields when parent fields are selected
2. **Rule 2**: Generate permutations for choice groups (Or fields)
3. **Rule 3**: Calculate maximum combinations using the mathematical formula

## Mathematical Formula

The total number of unique message combinations is calculated as:

```
N = Π(Choice Group Permutations) × Π(Optional Field Choices)
N = 2^24 × 2^50 = 2^74 (theoretical)
N = 2^24 = 16,777,216 (practical)
```

### Choice Groups Identified

- **Agent ID Groups (8)**: BICFI OR ClrSysMmbId for each agent
- **Account ID Groups (10)**: IBAN OR Othr for each account
- **Party ID Groups (4)**: OrgId OR PrvtId for each party
- **Purpose Groups (1)**: Cd OR Prtry
- **Document Type Groups (1)**: Cd OR Prtry

**Total Choice Groups**: 24
**Total Permutations**: 2^24 = 16,777,216

## Implementation Components

### 1. MessageCombinationCalculator
- Calculates theoretical maximum combinations (2^74)
- Calculates choice group combinations (2^24)
- Provides practical maximum for testing (16,777,216)
- Implements the mathematical formula

### 2. MandatoryFieldAutoSelector
- Implements Rule 1: Auto-selects mandatory fields
- Recursively includes all mandatory descendants
- Validates and corrects user selections
- Ensures compliance with mandatory field requirements

### 3. ChoiceGroupPermutationGenerator
- Implements Rule 2: Generates choice group permutations
- Creates 2^24 = 16,777,216 combinations
- Supports subset permutations for testing
- Categorizes choice groups by type

### 4. CorrectedMessageGenerationService
- Orchestrates the complete generation process
- Applies all three rules
- Generates XML content based on permutations
- Provides comprehensive statistics

### 5. CorrectedTagBasedGeneratorController
- REST API endpoints for corrected generation
- Exposes combination calculations
- Provides choice group information
- Supports validation and testing

## API Endpoints

### Generate Corrected Messages
```
POST /api/rtp-message/generate-corrected
```

**Request Body:**
```json
{
  "selectedFields": ["PrvsInstgAgt1", "DbtrAgt", "CdtrAgt"],
  "generateMaxCombinations": false,
  "maxMessages": 100,
  "includeChoiceGroupPermutations": true
}
```

**Response:**
```json
{
  "messages": [...],
  "totalGenerated": 100,
  "maxPossibleCombinations": 16777216,
  "formula": "N = 2^24 × 2^50 = 2^74 (theoretical) | N = 2^24 = 16,777,216 (practical)",
  "statistics": {...},
  "generationMethod": "Corrected Logic with Three Rules",
  "processingTimeMs": 150
}
```

### Get Maximum Combinations
```
GET /api/rtp-message/max-combinations
```

**Response:**
```json
{
  "theoreticalMaxCombinations": "18889465931478580854784",
  "choiceGroupMaxCombinations": "16777216",
  "practicalMaxCombinations": 16777216,
  "formula": "N = 2^24 × 2^50 = 2^74 (theoretical) | N = 2^24 = 16,777,216 (practical)",
  "breakdown": {...},
  "choiceGroupStatistics": {...}
}
```

### Get Choice Groups
```
GET /api/rtp-message/choice-groups
```

### Get Mandatory Fields
```
GET /api/rtp-message/mandatory-fields
```

### Validate Selections
```
POST /api/rtp-message/validate-selections
```

## Usage Examples

### 1. Generate Limited Messages
```java
Set<String> selectedFields = Set.of("PrvsInstgAgt1", "DbtrAgt");
List<GeneratedMessage> messages = correctedGenerationService.generateMessages(
    selectedFields, false);
```

### 2. Calculate Maximum Combinations
```java
BigInteger theoreticalMax = combinationCalculator.calculateMaxCombinations();
BigInteger choiceGroupMax = combinationCalculator.calculateChoiceGroupCombinations();
int practicalMax = combinationCalculator.getPracticalMaxCombinations();
```

### 3. Generate Choice Group Permutations
```java
List<Map<String, String>> permutations = permutationGenerator.generateChoiceGroupPermutations();
Map<String, String> specificPermutation = permutationGenerator.generateSpecificPermutation(0);
```

### 4. Auto-select Mandatory Fields
```java
Set<String> requiredFields = mandatoryFieldSelector.selectMandatoryFields(userSelections);
Set<String> correctedSelections = mandatoryFieldSelector.validateAndCorrectSelections(userSelections);
```

## Testing

The implementation includes comprehensive tests:

```java
@SpringBootTest
public class CorrectedMessageGenerationServiceTest {
    // Tests for all components
    // Verification of mathematical formulas
    // Validation of permutation generation
    // Testing of mandatory field selection
}
```

## Key Features

1. **Mathematical Accuracy**: Implements the exact formula for combination calculation
2. **Rule Compliance**: Follows all three rules for message generation
3. **Scalability**: Supports both limited and full permutation generation
4. **Validation**: Ensures mandatory field compliance
5. **Statistics**: Provides comprehensive generation statistics
6. **Testing**: Includes extensive test coverage
7. **API**: RESTful endpoints for all functionality

## Performance Considerations

- **Limited Generation**: Use `generateMaxCombinations: false` for testing
- **Full Generation**: Use `generateMaxCombinations: true` for complete permutations
- **Memory Management**: Large permutation sets require adequate memory
- **Processing Time**: Full generation may take significant time

## Error Handling

- Invalid field selections are automatically corrected
- Missing mandatory fields are auto-selected
- Choice group permutations are validated
- Comprehensive error responses with details

## Statistics Provided

- Total combinations (theoretical and practical)
- Choice group breakdown
- Permutation statistics
- Processing time metrics
- Field categorization
- Generation method details

This implementation provides a complete, mathematically accurate, and rule-compliant message generation system for PACS.008 RTP messages.
