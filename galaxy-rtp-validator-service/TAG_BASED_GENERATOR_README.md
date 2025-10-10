# Tag-Based PACS.008 Message Generator

## Overview

This document describes the new tag-based approach for generating PACS.008 messages in the Galaxy RTP Validator service. The new implementation replaces the previous combinatorial generator with a more structured, maintainable approach where each XML tag is represented by its own class.

## Architecture

### Base Classes

#### `Tag.java` (Abstract Base Class)
- **Purpose**: Abstract base class for all PACS.008 message tags
- **Key Features**:
  - Common properties (tagName, xpath, occurrence, format, length, etc.)
  - Abstract methods for value generation and validation
  - XML generation capabilities
  - Comprehensive metadata support

### Tag Implementations

#### 1. `MsgIdTag.java`
- **Purpose**: Message Identification with complex format validation
- **Format**: `MYYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn`
- **Key Features**:
  - Complex regex validation for date and participant ID
  - Unique message ID generation
  - Structural validation for first 20 characters
  - RTP-specific format compliance

#### 2. `CreDtTmTag.java`
- **Purpose**: Creation Date Time with ET timezone support
- **Format**: `YYYY-MM-DDThh:mm:ss`
- **Key Features**:
  - Eastern Time (ET) timezone handling
  - Within 1 calendar day validation
  - ISO datetime format compliance

#### 3. `NbOfTxsTag.java`
- **Purpose**: Number of Transactions (fixed value)
- **Value**: Always "1" for RTP
- **Key Features**:
  - Fixed value generation
  - RTP-specific constraint (only one transaction per message)

#### 4. `TtlIntrBkSttlmAmtTag.java`
- **Purpose**: Total Interbank Settlement Amount
- **Key Features**:
  - Decimal amount with 2 fractional digits
  - Maximum 18 total digits
  - Positive value validation
  - Currency support (USD)

#### 5. `CcyTag.java`
- **Purpose**: Currency code validation
- **Value**: Only "USD" supported by RTP
- **Key Features**:
  - 3-character ISO 4217 format
  - RTP-specific currency restriction
  - Uppercase validation

#### 6. `IntrBkSttlmDtTag.java`
- **Purpose**: Interbank Settlement Date
- **Format**: `YYYY-MM-DD`
- **Key Features**:
  - Reconciliation window date validation
  - Business day considerations
  - RTP system date override handling

#### 7. `SttlmInfTag.java`
- **Purpose**: Settlement Information container
- **Key Features**:
  - Container for settlement method and clearing system
  - XML structure generation
  - Child element management

#### 8. `SttlmMtdTag.java`
- **Purpose**: Settlement Method
- **Value**: "CLRG" (Clearing System)
- **Key Features**:
  - Fixed value for RTP
  - 4-character format validation

#### 9. `ClrSysTag.java`
- **Purpose**: Clearing System container
- **Key Features**:
  - Container for clearing system code
  - XML structure management

#### 10. `CdTag.java`
- **Purpose**: Clearing System Code
- **Value**: "TCH" (The Clearing House)
- **Key Features**:
  - Fixed value for RTP
  - 3-character format validation

### Management Classes

#### `TagRegistry.java`
- **Purpose**: Central registry for all tag instances
- **Key Features**:
  - Automatic tag registration
  - Tag lookup by name
  - Category-based filtering (mandatory, optional, etc.)
  - Metadata access
  - Tag statistics

#### `TagBasedMessageGenerator.java`
- **Purpose**: Main generator service using tag-based approach
- **Key Features**:
  - Single and multiple message generation
  - Tag selection and validation
  - XML content generation
  - File output management
  - Integration with existing validation

#### `TagBasedGeneratorController.java`
- **Purpose**: REST API for tag-based generation
- **Endpoints**:
  - `GET /rtp/tag-based/tags` - Get all available tags
  - `GET /rtp/tag-based/tags/{tagName}` - Get tag details
  - `GET /rtp/tag-based/tags/{tagName}/generate` - Generate tag value
  - `POST /rtp/tag-based/tags/{tagName}/validate` - Validate tag value
  - `POST /rtp/tag-based/generate` - Generate single message
  - `POST /rtp/tag-based/generate-multiple` - Generate multiple messages

## Key Benefits

### 1. **Maintainability**
- Each tag is self-contained with its own logic
- Easy to modify individual tag behavior
- Clear separation of concerns

### 2. **Extensibility**
- Simple to add new tags
- Easy to modify existing tag rules
- Flexible validation and generation logic

### 3. **Testability**
- Each tag can be unit tested independently
- Clear interfaces for testing
- Isolated validation logic

### 4. **Documentation**
- Each tag contains comprehensive metadata
- Self-documenting code structure
- Clear business rule implementation

### 5. **Flexibility**
- Tag selection for custom message generation
- Individual tag validation
- Granular control over message content

## Usage Examples

### Generate a Single Message
```bash
curl -X POST http://localhost:8080/rtp/tag-based/generate \
  -H "Content-Type: application/json" \
  -d '{
    "selectedTags": ["MsgId", "CreDtTm", "NbOfTxs", "TtlIntrBkSttlmAmt", "Ccy"],
    "messageIndex": 1
  }'
```

### Generate Multiple Messages
```bash
curl -X POST http://localhost:8080/rtp/tag-based/generate-multiple \
  -H "Content-Type: application/json" \
  -d '{
    "selectedTags": ["MsgId", "CreDtTm", "NbOfTxs", "TtlIntrBkSttlmAmt", "Ccy", "IntrBkSttlmDt"],
    "numberOfMessages": 5
  }'
```

### Get Available Tags
```bash
curl -X GET http://localhost:8080/rtp/tag-based/tags
```

### Generate Tag Value
```bash
curl -X GET http://localhost:8080/rtp/tag-based/tags/MsgId/generate
```

### Validate Tag Value
```bash
curl -X POST http://localhost:8080/rtp/tag-based/tags/MsgId/validate \
  -H "Content-Type: application/json" \
  -d '{"value": "M2024120112345678901BXYZ123456789"}'
```

## Migration from Previous Generator

The new tag-based generator is designed to be a drop-in replacement for the previous combinatorial generator. Key differences:

1. **Simplified Configuration**: No need for complex field combinations
2. **Better Performance**: Direct tag generation vs. combinatorial approach
3. **Enhanced Validation**: Individual tag validation with specific error codes
4. **Improved Maintainability**: Clear separation of tag logic

## Future Enhancements

1. **Additional Tags**: Easy to add more PACS.008 tags as needed
2. **Custom Validation Rules**: Tag-specific business rule implementation
3. **Dynamic Tag Loading**: Runtime tag registration
4. **Tag Dependencies**: Cross-tag validation and generation
5. **Template Support**: Predefined tag combinations for common scenarios

### Additional Transaction Tags

#### 11. `CdtTrfTxInfTag.java`
- **Purpose**: Credit Transfer Transaction Information (Container Tag)
- **Key Features**:
  - Container for all credit transfer transaction details
  - Mandatory occurrence `[1..1]`

#### 12. `PmtIdTag.java`
- **Purpose**: Payment Identification (Container Tag)
- **Key Features**:
  - Container for payment identification details
  - Contains instruction ID, end-to-end ID, and transaction ID
  - Mandatory occurrence `[1..1]`

#### 13. `InstrIdTag.java`
- **Purpose**: Instruction Identification with complex format validation
- **Format**: `YYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn`
- **Key Features**:
  - Complex format with date, participant ID, source, bank field, and serial number
  - Structural validation for first 20 characters
  - Unique instruction identification for RTP

#### 14. `EndToEndIdTag.java`
- **Purpose**: End To End Identification
- **Format**: Max35Text (up to 35 characters)
- **Key Features**:
  - Unique identification for transaction tracking
  - Supports NOREF value when no reference provided
  - Customer reference for reconciliation

#### 15. `TxIdTag.java`
- **Purpose**: Transaction Identification with complex format validation
- **Format**: `YYYYMMDDbbbbbbbbbbbBAAAnnnnnnnnnnn`
- **Key Features**:
  - Same format as Instruction ID
  - Used for transaction tracking and reconciliation
  - References first message in transaction event

#### 16. `UETRTag.java`
- **Purpose**: Universal End-to-End Transaction Reference
- **Format**: UUID (36 characters)
- **Key Features**:
  - Optional UUID for enhanced transaction tracking
  - Standard UUID format validation
  - Cross-system transaction identification

#### 17. `ClrSysRefTag.java`
- **Purpose**: Clearing System Reference
- **Format**: Max35Text (up to 35 characters)
- **Key Features**:
  - Optional reference assigned by clearing system
  - Supplied by RTP, not by Debtor FI
  - Alphanumeric format validation

### Payment Type Information Tags

#### 18. `PmtTpInfTag.java`
- **Purpose**: Payment Type Information (Container Tag)
- **Key Features**:
  - Container for payment type details
  - Contains service level, local instrument, and category purpose
  - Mandatory occurrence `[1..1]`

#### 19. `SvcLvlTag.java`
- **Purpose**: Service Level (Container Tag)
- **Key Features**:
  - Container for service level code information
  - Mandatory occurrence `[1..1]`

#### 20. `SvcLvlCdTag.java`
- **Purpose**: Service Level Code
- **Value**: Fixed to "SDVA"
- **Key Features**:
  - Always generates "SDVA" for RTP
  - Validates against the fixed value
  - Length: 4 characters

#### 21. `LclInstrmTag.java`
- **Purpose**: Local Instrument (Container Tag)
- **Key Features**:
  - Container for local instrument details
  - User community specific instrument
  - Mandatory occurrence `[1..1]`

#### 22. `LclInstrmPrtryTag.java`
- **Purpose**: Local Instrument Proprietary
- **Format**: Max35Text (up to 35 characters)
- **Key Features**:
  - Proprietary information related to local instrument
  - Alphanumeric format validation
  - Unique reference generation

#### 23. `CtgyPurpTag.java`
- **Purpose**: Category Purpose (Container Tag)
- **Key Features**:
  - Container for category purpose information
  - Identifies Debtor/Sender as business or consumer
  - Mandatory occurrence `[1..1]`

#### 24. `CtgyPurpPrtryTag.java`
- **Purpose**: Category Purpose Proprietary
- **Format**: Max35Text (up to 35 characters)
- **Key Features**:
  - Permitted values: "BUSINESS" or "CONSUMER"
  - Random selection between permitted values
  - Validates against permitted values only

### Transaction Amount and Charge Tags

#### 25. `IntrBkSttlmAmtTag.java`
- **Purpose**: Interbank Settlement Amount
- **Format**: Decimal with 2 fractional digits, total 18 digits
- **Key Features**:
  - Generates random amounts within reasonable range
  - Validates against Global Transaction Limit (SITL)
  - Validates against Payment Type Limit (STL)
  - Validates against Net Position and Prefunded Balance
  - Must equal Total Interbank Settlement Amount

#### 26. `IntrBkSttlmAmtCcyTag.java`
- **Purpose**: Currency within Interbank Settlement Amount
- **Value**: Fixed to "USD"
- **Key Features**:
  - Always generates "USD" for RTP
  - Validates ISO 4217 3-letter uppercase format
  - Length: 3 characters

#### 27. `ChrgBrTag.java`
- **Purpose**: Charge Bearer
- **Value**: Fixed to "SLEV"
- **Key Features**:
  - Always generates "SLEV" for RTP
  - Indicates service level agreement determines charges
  - No charging for RTP payments
  - Length: 4 characters

### Previous Instructing Agent Tags

#### 28. `PrvsInstgAgt1Tag.java`
- **Purpose**: Previous Instructing Agent 1 (Container Tag)
- **Key Features**:
  - Represents an intermediary financial institution
  - Optional occurrence `[0..1]`
  - Container for financial institution identification

#### 29. `FinInstnIdTag.java`
- **Purpose**: Financial Institution Identification (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `PrvsInstgAgt1`
  - Container for BICFI or other identification schemes

#### 30. `BICFITag.java`
- **Purpose**: Business Identifier Code for Financial Institutions
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 31. `ClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Optional occurrence `[0..1]`

#### 32. `MmbIdTag.java`
- **Purpose**: Member Identification
- **Format**: 9-digit numeric
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Conditional validation based on Local Instrument
  - Numeric format validation

#### 33. `PrvsInstgAgt1AcctTag.java`
- **Purpose**: Previous Instructing Agent 1 Account (Container Tag)
- **Key Features**:
  - Container for account identification details
  - Optional occurrence `[0..1]`
  - Supports both IBAN and Other identification schemes

#### 34. `PrvsInstgAgt1AcctIdTag.java`
- **Purpose**: Account Identification (Container Tag)
- **Key Features**:
  - Container for unique account identification
  - Mandatory occurrence `[1..1]` within account
  - Supports IBAN or Other identification

#### 35. `IBANTag.java`
- **Purpose**: International Bank Account Number
- **Format**: ISO 13616 compliant with country code, check digits, and BBAN
- **Key Features**:
  - Length: 34 characters maximum
  - Complex regex validation for country code, check digits, and BBAN
  - Conditional validation based on Local Instrument
  - ISO 13616 standard compliance

#### 36. `OthrTag.java`
- **Purpose**: Other Identification (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Mandatory occurrence `[1..1]` within account identification
  - Alternative to IBAN identification

#### 37. `OthrIdTag.java`
- **Purpose**: Other Identification Value
- **Format**: Alphanumeric up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Conditional validation based on Local Instrument
  - Alphanumeric format validation

### Previous Instructing Agent 2 Tags

#### 38. `PrvsInstgAgt2Tag.java`
- **Purpose**: Previous Instructing Agent 2 (Container Tag)
- **Key Features**:
  - Represents the second intermediary financial institution
  - Optional occurrence `[0..1]`
  - Container for financial institution identification

#### 39. `PrvsInstgAgt2FinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in PrvsInstgAgt2 (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `PrvsInstgAgt2`
  - Container for BICFI or other identification schemes

#### 40. `PrvsInstgAgt2BICFITag.java`
- **Purpose**: Business Identifier Code for Financial Institutions in PrvsInstgAgt2
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 41. `PrvsInstgAgt2ClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in PrvsInstgAgt2 (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Optional occurrence `[0..1]`

#### 42. `PrvsInstgAgt2MmbIdTag.java`
- **Purpose**: Member Identification in PrvsInstgAgt2
- **Format**: 9-digit numeric
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Conditional validation based on Local Instrument
  - Numeric format validation

#### 43. `PrvsInstgAgt2AcctTag.java`
- **Purpose**: Previous Instructing Agent 2 Account (Container Tag)
- **Key Features**:
  - Container for account identification details
  - Optional occurrence `[0..1]`
  - Supports both IBAN and Other identification schemes

#### 44. `PrvsInstgAgt2AcctIdTag.java`
- **Purpose**: Account Identification in PrvsInstgAgt2 (Container Tag)
- **Key Features**:
  - Container for unique account identification
  - Mandatory occurrence `[1..1]` within account
  - Supports IBAN or Other identification

#### 45. `PrvsInstgAgt2AcctIBANTag.java`
- **Purpose**: International Bank Account Number in PrvsInstgAgt2Acct
- **Format**: ISO 13616 compliant with country code, check digits, and BBAN
- **Key Features**:
  - Length: 34 characters maximum
  - Complex regex validation for country code, check digits, and BBAN
  - Conditional validation based on Local Instrument
  - ISO 13616 standard compliance

#### 46. `PrvsInstgAgt2AcctOthrTag.java`
- **Purpose**: Other Identification in PrvsInstgAgt2Acct (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Mandatory occurrence `[1..1]` within account identification
  - Alternative to IBAN identification

#### 47. `PrvsInstgAgt2AcctOthrIdTag.java`
- **Purpose**: Other Identification Value in PrvsInstgAgt2Acct
- **Format**: Alphanumeric up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Conditional validation based on Local Instrument
  - Alphanumeric format validation

### Previous Instructing Agent 3 Tags

#### 48. `PrvsInstgAgt3Tag.java`
- **Purpose**: Previous Instructing Agent 3 (Container Tag)
- **Key Features**:
  - Represents the third intermediary financial institution
  - Optional occurrence `[0..1]`
  - Container for financial institution identification

#### 49. `PrvsInstgAgt3FinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in PrvsInstgAgt3 (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `PrvsInstgAgt3`
  - Container for BICFI or other identification schemes

#### 50. `PrvsInstgAgt3BICFITag.java`
- **Purpose**: Business Identifier Code for Financial Institutions in PrvsInstgAgt3
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 51. `PrvsInstgAgt3ClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in PrvsInstgAgt3 (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Optional occurrence `[0..1]`

#### 52. `PrvsInstgAgt3MmbIdTag.java`
- **Purpose**: Member Identification in PrvsInstgAgt3
- **Format**: 9-digit numeric
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Conditional validation based on Local Instrument
  - Numeric format validation

#### 53. `PrvsInstgAgt3AcctTag.java`
- **Purpose**: Previous Instructing Agent 3 Account (Container Tag)
- **Key Features**:
  - Container for account identification details
  - Optional occurrence `[0..1]`
  - Supports both IBAN and Other identification schemes

#### 54. `PrvsInstgAgt3AcctIdTag.java`
- **Purpose**: Account Identification in PrvsInstgAgt3 (Container Tag)
- **Key Features**:
  - Container for unique account identification
  - Mandatory occurrence `[1..1]` within account
  - Supports IBAN or Other identification

#### 55. `PrvsInstgAgt3AcctIBANTag.java`
- **Purpose**: International Bank Account Number in PrvsInstgAgt3Acct
- **Format**: ISO 13616 compliant with country code, check digits, and BBAN
- **Key Features**:
  - Length: 34 characters maximum
  - Complex regex validation for country code, check digits, and BBAN
  - Conditional validation based on Local Instrument
  - ISO 13616 standard compliance

#### 56. `PrvsInstgAgt3AcctOthrTag.java`
- **Purpose**: Other Identification in PrvsInstgAgt3Acct (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Mandatory occurrence `[1..1]` within account identification
  - Alternative to IBAN identification

#### 57. `PrvsInstgAgt3AcctOthrIdTag.java`
- **Purpose**: Other Identification Value in PrvsInstgAgt3Acct
- **Format**: Alphanumeric up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Conditional validation based on Local Instrument
  - Alphanumeric format validation

### Instructing Agent Tags

#### 58. `InstgAgtTag.java`
- **Purpose**: Instructing Agent (Container Tag)
- **Key Features**:
  - Represents the instructing agent (Debtor FI)
  - Mandatory occurrence `[1..1]`
  - Container for financial institution identification

#### 59. `InstgAgtFinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in InstgAgt (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `InstgAgt`
  - Container for routing and transit number identification

#### 60. `InstgAgtClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in InstgAgt (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Mandatory occurrence `[1..1]`

#### 61. `InstgAgtMmbIdTag.java`
- **Purpose**: Member Identification in InstgAgt
- **Format**: 9-character alphanumeric routing and transit number
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Alphanumeric format validation
  - Complex validation rules for RTP system compliance

### Instructed Agent Tags

#### 62. `InstdAgtTag.java`
- **Purpose**: Instructed Agent (Container Tag)
- **Key Features**:
  - Represents the instructed agent (Creditor FI)
  - Mandatory occurrence `[1..1]`
  - Container for financial institution identification

#### 63. `InstdAgtFinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in InstdAgt (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `InstdAgt`
  - Container for routing and transit number identification

#### 64. `InstdAgtClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in InstdAgt (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Mandatory occurrence `[1..1]`

#### 65. `InstdAgtMmbIdTag.java`
- **Purpose**: Member Identification in InstdAgt
- **Format**: 9-character alphanumeric routing and transit number
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Alphanumeric format validation
  - Complex validation rules for RTP system compliance

### Intermediary Agent 1 Tags

#### 66. `IntrmyAgt1Tag.java`
- **Purpose**: Intermediary Agent 1 (Container Tag)
- **Key Features**:
  - Represents the first intermediary agent between debtor and creditor
  - Optional occurrence `[0..1]`
  - Container for financial institution identification

#### 67. `IntrmyAgt1FinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in IntrmyAgt1 (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `IntrmyAgt1`
  - Container for BICFI or other identification schemes

#### 68. `IntrmyAgt1BICFITag.java`
- **Purpose**: Business Identifier Code for Financial Institutions in IntrmyAgt1
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 69. `IntrmyAgt1ClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in IntrmyAgt1 (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Optional occurrence `[0..1]`

#### 70. `IntrmyAgt1MmbIdTag.java`
- **Purpose**: Member Identification in IntrmyAgt1
- **Format**: 9-digit numeric
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Conditional validation based on Local Instrument
  - Numeric format validation

#### 71. `IntrmyAgt1AcctTag.java`
- **Purpose**: Intermediary Agent 1 Account (Container Tag)
- **Key Features**:
  - Container for account identification details
  - Optional occurrence `[0..1]`
  - Supports both IBAN and Other identification schemes

#### 72. `IntrmyAgt1AcctIdTag.java`
- **Purpose**: Account Identification in IntrmyAgt1 (Container Tag)
- **Key Features**:
  - Container for unique account identification
  - Mandatory occurrence `[1..1]` within account
  - Supports IBAN or Other identification

#### 73. `IntrmyAgt1AcctIBANTag.java`
- **Purpose**: International Bank Account Number in IntrmyAgt1Acct
- **Format**: ISO 13616 compliant with country code, check digits, and BBAN
- **Key Features**:
  - Length: 34 characters maximum
  - Complex regex validation for country code, check digits, and BBAN
  - Conditional validation based on Local Instrument
  - ISO 13616 standard compliance

#### 74. `IntrmyAgt1AcctOthrTag.java`
- **Purpose**: Other Identification in IntrmyAgt1Acct (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Mandatory occurrence `[1..1]` within account identification
  - Alternative to IBAN identification

#### 75. `IntrmyAgt1AcctOthrIdTag.java`
- **Purpose**: Other Identification Value in IntrmyAgt1Acct
- **Format**: Alphanumeric up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Conditional validation based on Local Instrument
  - Alphanumeric format validation

### Intermediary Agent 2 Tags

#### 76. `IntrmyAgt2Tag.java`
- **Purpose**: Intermediary Agent 2 (Container Tag)
- **Key Features**:
  - Represents the second intermediary agent between debtor and creditor
  - Optional occurrence `[0..1]`
  - Container for financial institution identification

#### 77. `IntrmyAgt2FinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in IntrmyAgt2 (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `IntrmyAgt2`
  - Container for BICFI or other identification schemes

#### 78. `IntrmyAgt2BICFITag.java`
- **Purpose**: Business Identifier Code for Financial Institutions in IntrmyAgt2
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 79. `IntrmyAgt2ClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in IntrmyAgt2 (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Optional occurrence `[0..1]`

#### 80. `IntrmyAgt2MmbIdTag.java`
- **Purpose**: Member Identification in IntrmyAgt2
- **Format**: 9-digit numeric
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Conditional validation based on Local Instrument
  - Numeric format validation

#### 81. `IntrmyAgt2AcctTag.java`
- **Purpose**: Intermediary Agent 2 Account (Container Tag)
- **Key Features**:
  - Container for account identification details
  - Optional occurrence `[0..1]`
  - Supports both IBAN and Other identification schemes

#### 82. `IntrmyAgt2AcctIdTag.java`
- **Purpose**: Account Identification in IntrmyAgt2 (Container Tag)
- **Key Features**:
  - Container for unique account identification
  - Mandatory occurrence `[1..1]` within account
  - Supports IBAN or Other identification

#### 83. `IntrmyAgt2AcctIBANTag.java`
- **Purpose**: International Bank Account Number in IntrmyAgt2Acct
- **Format**: ISO 13616 compliant with country code, check digits, and BBAN
- **Key Features**:
  - Length: 34 characters maximum
  - Complex regex validation for country code, check digits, and BBAN
  - Conditional validation based on Local Instrument
  - ISO 13616 standard compliance

#### 84. `IntrmyAgt2AcctOthrTag.java`
- **Purpose**: Other Identification in IntrmyAgt2Acct (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Mandatory occurrence `[1..1]` within account identification
  - Alternative to IBAN identification

#### 85. `IntrmyAgt2AcctOthrIdTag.java`
- **Purpose**: Other Identification Value in IntrmyAgt2Acct
- **Format**: Alphanumeric up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Conditional validation based on Local Instrument
  - Alphanumeric format validation

### Intermediary Agent 3 Tags

#### 86. `IntrmyAgt3Tag.java`
- **Purpose**: Intermediary Agent 3 (Container Tag)
- **Key Features**:
  - Represents the third intermediary agent between debtor and creditor
  - Optional occurrence `[0..1]`
  - Container for financial institution identification

#### 87. `IntrmyAgt3FinInstnIdTag.java`
- **Purpose**: Financial Institution Identification in IntrmyAgt3 (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]` within `IntrmyAgt3`
  - Container for BICFI or other identification schemes

#### 88. `IntrmyAgt3BICFITag.java`
- **Purpose**: Business Identifier Code for Financial Institutions in IntrmyAgt3
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 89. `IntrmyAgt3ClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification in IntrmyAgt3 (Container Tag)
- **Key Features**:
  - Container for clearing system member information
  - Optional occurrence `[0..1]`

#### 90. `IntrmyAgt3MmbIdTag.java`
- **Purpose**: Member Identification in IntrmyAgt3
- **Format**: 9-digit numeric
- **Key Features**:
  - Routing and Transit number generation
  - Length: 9 characters
  - Conditional validation based on Local Instrument
  - Numeric format validation

#### 91. `IntrmyAgt3AcctTag.java`
- **Purpose**: Intermediary Agent 3 Account (Container Tag)
- **Key Features**:
  - Container for account identification details
  - Optional occurrence `[0..1]`
  - Supports both IBAN and Other identification schemes

#### 92. `IntrmyAgt3AcctIdTag.java`
- **Purpose**: Account Identification in IntrmyAgt3 (Container Tag)
- **Key Features**:
  - Container for unique account identification
  - Mandatory occurrence `[1..1]` within account
  - Supports IBAN or Other identification

#### 93. `IntrmyAgt3AcctIBANTag.java`
- **Purpose**: International Bank Account Number in IntrmyAgt3Acct
- **Format**: ISO 13616 compliant with country code, check digits, and BBAN
- **Key Features**:
  - Length: 34 characters maximum
  - Complex regex validation for country code, check digits, and BBAN
  - Conditional validation based on Local Instrument
  - ISO 13616 standard compliance

#### 94. `IntrmyAgt3AcctOthrTag.java`
- **Purpose**: Other Identification in IntrmyAgt3Acct (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Mandatory occurrence `[1..1]` within account identification
  - Alternative to IBAN identification

#### 95. `IntrmyAgt3AcctOthrIdTag.java`
- **Purpose**: Other Identification Value in IntrmyAgt3Acct
- **Format**: Alphanumeric up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Conditional validation based on Local Instrument
  - Alphanumeric format validation

### Ultimate Debtor Tags

#### 96. `UltmtDbtrTag.java`
- **Purpose**: Ultimate Debtor (Container Tag)
- **Key Features**:
  - Represents the ultimate party that owes an amount of money to the creditor
  - Optional occurrence `[0..1]`
  - Only permitted when Local Instrument is set to specific values
  - Container for name, postal address, and identification details

#### 97. `UltmtDbtrNmTag.java`
- **Purpose**: Name in UltmtDbtr
- **Format**: Text up to 140 characters
- **Key Features**:
  - Length: 140 characters maximum
  - Name by which a party is known and identified
  - Mandatory occurrence `[1..1]` within UltmtDbtr
  - Text format validation

#### 98. `UltmtDbtrPstlAdrTag.java`
- **Purpose**: Postal Address in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for structured address information
  - Optional occurrence `[0..1]`
  - Requires specific fields when present
  - Supports both structured and free format address lines

#### 99. `UltmtDbtrPstlAdrStrtNmTag.java`
- **Purpose**: Street Name in UltmtDbtr
- **Format**: Text up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Name of a street or thoroughfare
  - Mandatory occurrence `[1..1]` within postal address
  - Text format validation

#### 100. `UltmtDbtrPstlAdrBldgNbTag.java`
- **Purpose**: Building Number in UltmtDbtr
- **Format**: Numeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Number identifying the position of a building on a street
  - Optional occurrence `[0..1]` within postal address
  - Numeric format validation

#### 101. `UltmtDbtrPstlAdrPstCdTag.java`
- **Purpose**: Post Code in UltmtDbtr
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifier for postal address sorting
  - Mandatory occurrence `[1..1]` within postal address
  - Alphanumeric format validation

#### 102. `UltmtDbtrPstlAdrTwnNmTag.java`
- **Purpose**: Town Name in UltmtDbtr
- **Format**: Text up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of a built-up area with defined boundaries
  - Mandatory occurrence `[1..1]` within postal address
  - Text format validation

#### 103. `UltmtDbtrPstlAdrCtrySubDvsnTag.java`
- **Purpose**: Country Sub Division in UltmtDbtr
- **Format**: Text up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Identifies a subdivision of a country (state, region, county)
  - Mandatory occurrence `[1..1]` within postal address
  - Text format validation

#### 104. `UltmtDbtrPstlAdrCtryTag.java`
- **Purpose**: Country in UltmtDbtr
- **Format**: 2-character ISO 3166 Alpha-2 code
- **Key Features**:
  - Length: 2 characters
  - Nation with its own government
  - Mandatory occurrence `[1..1]` within postal address
  - ISO 3166 Alpha-2 code validation

#### 105. `UltmtDbtrPstlAdrAdrLineTag.java`
- **Purpose**: Address Line in UltmtDbtr
- **Format**: Text up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Free format address information
  - Optional occurrence `[0..1]` within postal address
  - Used as "Address Line 2"

#### 106. `UltmtDbtrIdTag.java`
- **Purpose**: Identification in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for unique and unambiguous identification of a party
  - Optional occurrence `[0..1]`
  - Supports both organisation and private identification
  - Choice between different identification schemes

#### 107. `UltmtDbtrOrgIdTag.java`
- **Purpose**: Organisation Identification in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for unique identification of an organisation
  - Mandatory occurrence `[1..1]` within identification
  - Supports BIC, LEI, and other identification schemes
  - Alternative to private identification

#### 108. `UltmtDbtrOrgIdAnyBICTag.java`
- **Purpose**: Any BIC in UltmtDbtr
- **Format**: Complex regex with 4+2+2+3 character structure
- **Key Features**:
  - ISO 9362 compliant BIC generation
  - Length: 11 characters (or 8)
  - Conditional validation based on Local Instrument
  - Complex regex validation for institution, country, location, and branch codes

#### 109. `UltmtDbtrOrgIdLEITag.java`
- **Purpose**: Legal Entity Identifier in UltmtDbtr
- **Format**: 18 alphanumeric + 2 numeric characters
- **Key Features**:
  - Length: 20 characters
  - Legal entity identification as alternate identification
  - Optional occurrence `[0..1]` within organisation identification
  - Complex regex validation for LEI format

#### 110. `UltmtDbtrOrgIdOthrTag.java`
- **Purpose**: Other in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for proprietary identification schemes
  - Optional occurrence `[0..5]` within organisation identification
  - Alternative to BIC and LEI identification
  - Supports multiple instances

#### 111. `UltmtDbtrOrgIdOthrIdTag.java`
- **Purpose**: Identification in Other in UltmtDbtr
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - Alphanumeric format validation

#### 112. `UltmtDbtrOrgIdOthrSchmeNmTag.java`
- **Purpose**: Scheme Name in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for name of the identification scheme
  - Optional occurrence `[0..1]` within other identification
  - Supports proprietary scheme names
  - Alternative to standard identification schemes

#### 113. `UltmtDbtrOrgIdOthrSchmeNmPrtryTag.java`
- **Purpose**: Proprietary in UltmtDbtr
- **Format**: Text up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme in free text form
  - Mandatory occurrence `[1..1]` within scheme name
  - Text format validation

#### 114. `UltmtDbtrPrvtIdTag.java`
- **Purpose**: Private Identification in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for unique identification of a person
  - Mandatory occurrence `[1..1]` within identification
  - Alternative to organisation identification
  - Supports date and place of birth, and other identification

#### 115. `UltmtDbtrPrvtIdDtAndPlcOfBirthTag.java`
- **Purpose**: Date And Place Of Birth in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for date and place of birth of a person
  - Optional occurrence `[0..1]` within private identification
  - Used for person identification verification
  - Supports birth date, city, and country of birth

#### 116. `UltmtDbtrPrvtIdDtAndPlcOfBirthBirthDtTag.java`
- **Purpose**: Birth Date in UltmtDbtr
- **Format**: YYYY-MM-DD format
- **Key Features**:
  - Length: 10 characters
  - Date on which a person is born
  - Mandatory occurrence `[1..1]` within date and place of birth
  - Date format validation with regex

#### 117. `UltmtDbtrPrvtIdDtAndPlcOfBirthCityOfBirthTag.java`
- **Purpose**: City Of Birth in UltmtDbtr
- **Format**: Text up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - City where a person was born
  - Mandatory occurrence `[1..1]` within date and place of birth
  - Text format validation

#### 118. `UltmtDbtrPrvtIdDtAndPlcOfBirthCtryOfBirthTag.java`
- **Purpose**: Country Of Birth in UltmtDbtr
- **Format**: 2-character ISO 3166 Alpha-2 code
- **Key Features**:
  - Length: 2 characters
  - Country where a person was born
  - Mandatory occurrence `[1..1]` within date and place of birth
  - ISO 3166 Alpha-2 code validation

#### 119. `UltmtDbtrPrvtIdOthrTag.java`
- **Purpose**: Other in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for unique identification of a person using identification scheme
  - Optional occurrence `[0..5]` within private identification
  - Supports multiple instances for consumer identification
  - Alternative to date and place of birth

#### 120. `UltmtDbtrPrvtIdOthrIdTag.java`
- **Purpose**: Identification in Other in UltmtDbtr
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Unique and unambiguous identification of a person
  - Mandatory occurrence `[1..1]` within other identification
  - Specific identifier for ultimate debtor within debtor's system

#### 121. `UltmtDbtrPrvtIdOthrSchmeNmTag.java`
- **Purpose**: Scheme Name in UltmtDbtr (Container Tag)
- **Key Features**:
  - Container for name of the identification scheme
  - Optional occurrence `[0..1]` within other identification
  - Supports proprietary scheme names for person identification
  - Alternative to standard identification schemes

#### 122. `UltmtDbtrPrvtIdOthrSchmeNmPrtryTag.java`
- **Purpose**: Proprietary in UltmtDbtr
- **Format**: Text up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme in free text form
  - Mandatory occurrence `[1..1]` within scheme name
  - Text format validation

### Initiating Party Tags

#### 123. `InitgPtyTag.java`
- **Purpose**: Initiating Party (Container Tag)
- **Key Features**:
  - Party that initiates the payment
  - Optional occurrence `[0..1]` but conditional
  - Required when Local Instrument = ZELLE
  - Container for name and identification details
  - Supports Zelle payment identification

#### 124. `InitgPtyNmTag.java`
- **Purpose**: Name in InitgPty
- **Format**: Text up to 140 characters
- **Key Features**:
  - Length: 140 characters maximum
  - Name by which a party is known and identified
  - Mandatory occurrence `[1..1]` within InitgPty
  - Sender Identification for Zelle usage
  - Text format validation

#### 125. `InitgPtyIdTag.java`
- **Purpose**: Identification in InitgPty (Container Tag)
- **Key Features**:
  - Container for unique and unambiguous identification of a party
  - Optional occurrence `[0..1]` within InitgPty
  - Supports organisation identification
  - Alternative to name identification

#### 126. `InitgPtyIdOrgIdTag.java`
- **Purpose**: Organisation Identification in InitgPty (Container Tag)
- **Key Features**:
  - Container for unique identification of an organisation
  - Mandatory occurrence `[1..1]` within identification
  - Supports other identification schemes
  - Alternative to private identification

#### 127. `InitgPtyIdOrgIdOthrTag.java`
- **Purpose**: Other Organisation Identification in InitgPty (Container Tag)
- **Key Features**:
  - Container for unique identification assigned by an institution
  - Occurrence `[1..5]` within organisation identification
  - Used for Zelle Payment ID and other specific use cases
  - Supports multiple occurrences for different identifiers

#### 128. `InitgPtyIdOrgIdOthrIdTag.java`
- **Purpose**: Identification for Other Organisation Identification in InitgPty
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - Used for Zelle related information (Payment ID, Sender Org ID, Payment Request ID)
  - Alphanumeric format validation
  - Special note: Refer to "Zelle Implementation Guide" for mapping guidance

#### 129. `InitgPtyIdOrgIdOthrSchmeNmTag.java`
- **Purpose**: Scheme Name in InitgPty (Container Tag)
- **Key Features**:
  - Container for name of the identification scheme
  - Optional occurrence `[0..1]` within other identification
  - Used for Zelle Product Type or Sender type identification
  - Supports multiple occurrences for use case specific codes

#### 130. `InitgPtyIdOrgIdOthrSchmeNmPrtryTag.java`
- **Purpose**: Proprietary Scheme Name in InitgPty
- **Format**: Text up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme in free text form
  - Mandatory occurrence `[1..1]` within scheme name
  - Used for Zelle Product Type and Sender Type
  - Text format validation
  - Special note: Refer to "Zelle Implementation Guide" for mapping guidance

### Debtor Tags

#### 131. `DbtrTag.java`
- **Purpose**: Debtor (Container Tag)
- **Key Features**:
  - Party that owes an amount of money to the (ultimate) creditor
  - Mandatory occurrence `[1..1]`
  - Container for debtor name, postal address, and identification
  - Supports both organisation and private identification schemes

#### 132. `DbtrNmTag.java`
- **Purpose**: Name for Debtor
- **Format**: Alphanumeric up to 140 characters
- **Key Features**:
  - Length: 140 characters maximum
  - Name by which a party is known and identified
  - Mandatory occurrence `[1..1]`
  - Special temporary rule for Zelle code until June 30, 2026
  - Alphanumeric format validation

#### 133. `DbtrPstlAdrTag.java`
- **Purpose**: Postal Address for Debtor (Container Tag)
- **Key Features**:
  - Information that locates and identifies a specific address
  - Optional occurrence `[0..1]` but conditional
  - Required fields when present: Street Name, Post Code, Town Name, Country Subdivision, and Country
  - Special rules for Local Instruments (OLO, INDIRECT DOMESTIC, IXB)

#### 134. `DbtrPstlAdrStrtNmTag.java`
- **Purpose**: Street Name for Debtor Postal Address
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Name of a street or thoroughfare
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 135. `DbtrPstlAdrBldgNbTag.java`
- **Purpose**: Building Number for Debtor Postal Address
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifies the position of a building on a street
  - Optional occurrence `[0..1]`
  - Alphanumeric format validation

#### 136. `DbtrPstlAdrPstCdTag.java`
- **Purpose**: Post Code for Debtor Postal Address
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifier for postal sorting
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 137. `DbtrPstlAdrTwnNmTag.java`
- **Purpose**: Town Name for Debtor Postal Address
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of a built-up area
  - Mandatory occurrence `[1..1]`
  - Alphabetic format validation

#### 138. `DbtrPstlAdrCtrySubDvsnTag.java`
- **Purpose**: Country Sub Division for Debtor Postal Address
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Identifies a subdivision of a country (e.g., state, region)
  - Mandatory occurrence `[1..1]` (inferred)
  - Alphabetic format validation (inferred)

#### 139. `DbtrPstlAdrCtryTag.java`
- **Purpose**: Country for Debtor Postal Address
- **Format**: Exactly 2 uppercase letters
- **Key Features**:
  - Length: 2 characters exactly
  - Country in which a person resides
  - Mandatory occurrence `[1..1]`
  - ISO country code format validation

#### 140. `DbtrPstlAdrAdrLineTag.java`
- **Purpose**: Address Line for Debtor Postal Address
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Additional address information
  - Optional occurrence `[0..1]`
  - Alphanumeric format validation

#### 141. `DbtrIdTag.java`
- **Purpose**: Identification for Debtor (Container Tag)
- **Key Features**:
  - Unique identification of an account, person or organisation
  - Optional occurrence `[0..1]`
  - Container for organisation or private identification
  - Alternative to name identification

#### 142. `DbtrIdOrgIdTag.java`
- **Purpose**: Organisation Identification for Debtor (Container Tag)
- **Key Features**:
  - Unique identification of an organisation
  - Mandatory occurrence `[1..1]` within identification
  - Container for LEI and other organisation identifiers
  - Alternative to private identification

#### 143. `DbtrIdOrgIdLEITag.java`
- **Purpose**: LEI for Debtor Organisation Identification
- **Format**: 18 alphanumeric + 2 digits (20 total)
- **Key Features**:
  - Length: 20 characters exactly
  - Legal Entity Identifier for financial transactions
  - Mandatory occurrence `[1..1]`
  - LEI format validation

#### 144. `DbtrIdPrvtIdTag.java`
- **Purpose**: Private Identification for Debtor (Container Tag)
- **Key Features**:
  - Unique identification of a person
  - Mandatory occurrence `[1..1]` within identification
  - Container for date and place of birth
  - Alternative to organisation identification

#### 145. `DbtrIdPrvtIdDtAndPlcOfBirthTag.java`
- **Purpose**: Date And Place Of Birth for Debtor Private Identification (Container Tag)
- **Key Features**:
  - Date and place of birth of a person
  - Mandatory occurrence `[1..1]` within private identification
  - Container for birth date, city, and country
  - Personal identification details

#### 146. `DbtrIdPrvtIdDtAndPlcOfBirthBirthDtTag.java`
- **Purpose**: Birth Date for Debtor Private Identification
- **Format**: YYYY-MM-DD format
- **Key Features**:
  - Length: 10 characters exactly
  - Date on which a person is born
  - Mandatory occurrence `[1..1]`
  - Date format validation

#### 147. `DbtrIdPrvtIdDtAndPlcOfBirthCityOfBirthTag.java`
- **Purpose**: City Of Birth for Debtor Private Identification
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - City where a person was born
  - Mandatory occurrence `[1..1]`
  - Alphabetic format validation

#### 148. `DbtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag.java`
- **Purpose**: Country Of Birth for Debtor Private Identification
- **Format**: Exactly 2 uppercase letters
- **Key Features**:
  - Length: 2 characters exactly
  - Country where a person was born
  - Mandatory occurrence `[1..1]`
  - ISO country code format validation

### Debtor Account Tags

#### 149. `DbtrAcctTag.java`
- **Purpose**: Debtor Account (Container Tag)
- **Key Features**:
  - Unambiguous identification of the account of the debtor
  - Mandatory occurrence `[1..1]`
  - Container for account identification and name
  - Supports both IBAN and other identification schemes

#### 150. `DbtrAcctIdTag.java`
- **Purpose**: Identification for Debtor Account (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification for the account
  - Mandatory occurrence `[1..1]`
  - Container for IBAN or other identification
  - Choice between different identification types

#### 151. `DbtrAcctIdIBANTag.java`
- **Purpose**: IBAN for Debtor Account
- **Format**: 2 letters + 2 digits + 1-30 alphanumeric (max 34 chars)
- **Key Features**:
  - Length: 34 characters maximum
  - International Bank Account Number format
  - Mandatory occurrence `[1..1]` if chosen
  - Only allowed when Local Instrument is "OLO" or "IXB"
  - IBAN format validation with country code and check digits

#### 152. `DbtrAcctIdOthrTag.java`
- **Purpose**: Other Identification for Debtor Account (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Mandatory occurrence `[1..1]` if chosen
  - Container for other identification types
  - Alternative to IBAN identification

#### 153. `DbtrAcctIdOthrIdTag.java`
- **Purpose**: Other ID for Debtor Account
- **Format**: Alphanumeric with spaces and hyphens up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - Cannot start/end with space or minus
  - No consecutive spaces or minuses allowed

#### 154. `DbtrAcctNmTag.java`
- **Purpose**: Name for Debtor Account
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Account name assigned by servicing institution
  - Optional occurrence `[0..1]`
  - Alphanumeric format validation

### Debtor Agent Tags

#### 155. `DbtrAgtTag.java`
- **Purpose**: Debtor Agent (Container Tag)
- **Key Features**:
  - Financial institution servicing an account for the debtor
  - Mandatory occurrence `[1..1]`
  - Container for financial institution identification
  - Supports BICFI and clearing system member identification

#### 156. `DbtrAgtFinInstnIdTag.java`
- **Purpose**: Financial Institution Identification for Debtor Agent (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]`
  - Container for BICFI or clearing system member identification
  - Includes routing and transit number information

#### 157. `DbtrAgtFinInstnIdBICFITag.java`
- **Purpose**: BICFI for Debtor Agent
- **Format**: 8 or 11 alphanumeric characters
- **Key Features**:
  - Length: 11 characters maximum
  - Business Identifier Code for Financial Institutions
  - Optional occurrence `[0..1]` if chosen
  - Only allowed when Local Instrument is "OLO" or "IXB"
  - BIC format validation (4+2+2+3 optional)

#### 158. `DbtrAgtFinInstnIdClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification for Debtor Agent (Container Tag)
- **Key Features**:
  - Information used to identify a member within a clearing system
  - Optional occurrence `[0..1]` if chosen
  - Container for member identification
  - Alternative to BICFI identification

#### 159. `DbtrAgtFinInstnIdClrSysMmbIdMmbIdTag.java`
- **Purpose**: Member Identification for Debtor Agent
- **Format**: Exactly 9 alphanumeric characters
- **Key Features**:
  - Length: 9 characters exactly
  - Routing and Transit Number for the Debtor FI
  - Mandatory occurrence `[1..1]` within clearing system member identification
  - Used for routing purposes in subsequent messages
  - Alphanumeric format validation

### Debtor Agent Account Tags

#### 160. `DbtrAgtAcctTag.java`
- **Purpose**: Debtor Agent Account (Container Tag)
- **Key Features**:
  - Unambiguous identification of the account of the debtor agent
  - Optional occurrence `[0..1]`
  - Container for account identification
  - Identification of the account at correspondent bank

#### 161. `DbtrAgtAcctIdTag.java`
- **Purpose**: Identification for Debtor Agent Account (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification for the account
  - Mandatory occurrence `[1..1]` within agent account
  - Container for IBAN or other identification
  - Choice between different identification types

#### 162. `DbtrAgtAcctIdIBANTag.java`
- **Purpose**: IBAN for Debtor Agent Account
- **Format**: 2 letters + 2 digits + 1-30 alphanumeric (max 34 chars)
- **Key Features**:
  - Length: 34 characters maximum
  - International Bank Account Number format
  - Mandatory occurrence `[1..1]` if chosen
  - Only allowed when Local Instrument is "OLO" or "IXB"
  - Required when Local Instrument is "OLO" or "IXB"

#### 163. `DbtrAgtAcctIdOthrTag.java`
- **Purpose**: Other Identification for Debtor Agent Account (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Mandatory occurrence `[1..1]` if chosen
  - Container for other identification types
  - Alternative to IBAN identification

#### 164. `DbtrAgtAcctIdOthrIdTag.java`
- **Purpose**: Other ID for Debtor Agent Account
- **Format**: Alphanumeric with spaces and hyphens up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - Only allowed when Local Instrument is "OLO", "INDIRECT DOMESTIC", or "IXB"
  - Required for specific Local Instrument values
  - Cannot start/end with space or minus
  - No consecutive spaces or minuses allowed

### Creditor Agent Tags

#### 165. `CdtrAgtTag.java`
- **Purpose**: Creditor Agent (Container Tag)
- **Key Features**:
  - Financial institution servicing an account for the creditor
  - Mandatory occurrence `[1..1]`
  - Container for financial institution identification
  - Supports BICFI and clearing system member identification

#### 166. `CdtrAgtFinInstnIdTag.java`
- **Purpose**: Financial Institution Identification for Creditor Agent (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a financial institution
  - Mandatory occurrence `[1..1]`
  - Container for BICFI or clearing system member identification
  - Includes routing and transit number information

#### 167. `CdtrAgtFinInstnIdBICFITag.java`
- **Purpose**: BICFI for Creditor Agent
- **Format**: 8 or 11 alphanumeric characters
- **Key Features**:
  - Length: 11 characters maximum
  - Business Identifier Code for Financial Institutions
  - Optional occurrence `[0..1]` if chosen
  - Only allowed when Local Instrument is "OLO" or "IXB"
  - BIC format validation (4+2+2+3 optional)

#### 168. `CdtrAgtFinInstnIdClrSysMmbIdTag.java`
- **Purpose**: Clearing System Member Identification for Creditor Agent (Container Tag)
- **Key Features**:
  - Information used to identify a member within a clearing system
  - Optional occurrence `[0..1]` if chosen
  - Container for member identification
  - Alternative to BICFI identification

#### 169. `CdtrAgtFinInstnIdClrSysMmbIdMmbIdTag.java`
- **Purpose**: Member Identification for Creditor Agent
- **Format**: Exactly 9 alphanumeric characters
- **Key Features**:
  - Length: 9 characters exactly
  - Routing and Transit Number for the Creditor FI
  - Mandatory occurrence `[1..1]` within clearing system member identification
  - Used for routing purposes in subsequent messages
  - Alphanumeric format validation

### Creditor Agent Account Tags

#### 170. `CdtrAgtAcctTag.java`
- **Purpose**: Creditor Agent Account (Container Tag)
- **Key Features**:
  - Unambiguous identification of the account of the creditor agent
  - Optional occurrence `[0..1]`
  - Container for account identification
  - Only used when Local Instrument is "OLO", "INDIRECT DOMESTIC", or "IXB"

#### 171. `CdtrAgtAcctIdTag.java`
- **Purpose**: Identification for Creditor Agent Account (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification for the account
  - Mandatory occurrence `[1..1]` within agent account
  - Container for IBAN or other identification
  - Choice between different identification types

#### 172. `CdtrAgtAcctIdIBANTag.java`
- **Purpose**: IBAN for Creditor Agent Account
- **Format**: 2 letters + 2 digits + 1-30 alphanumeric (max 34 chars)
- **Key Features**:
  - Length: 34 characters maximum
  - International Bank Account Number format
  - Mandatory occurrence `[1..1]` if chosen
  - Only allowed when Local Instrument is "OLO" or "IXB"
  - Required when Local Instrument is "OLO" or "IXB"

#### 173. `CdtrAgtAcctIdOthrTag.java`
- **Purpose**: Other Identification for Creditor Agent Account (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Mandatory occurrence `[1..1]` if chosen
  - Container for other identification types
  - Alternative to IBAN identification

#### 174. `CdtrAgtAcctIdOthrIdTag.java`
- **Purpose**: Other ID for Creditor Agent Account
- **Format**: Alphanumeric with spaces and hyphens up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - Only allowed when Local Instrument is "OLO", "INDIRECT DOMESTIC", or "IXB"
  - Required for specific Local Instrument values
  - Cannot start/end with space or minus
  - No consecutive spaces or minuses allowed

### Creditor Tags

#### 175. `CdtrTag.java`
- **Purpose**: Creditor (Container Tag)
- **Key Features**:
  - Party to which an amount of money is due
  - Mandatory occurrence `[1..1]`
  - Container for creditor name, postal address, and identification
  - Supports both organisation and private identification schemes

#### 176. `CdtrNmTag.java`
- **Purpose**: Name for Creditor
- **Format**: Alphanumeric up to 140 characters
- **Key Features**:
  - Length: 140 characters maximum
  - Name by which a party is known and identified
  - Mandatory occurrence `[1..1]`
  - Creditor Name identification
  - Alphanumeric format validation

#### 177. `CdtrPstlAdrTag.java`
- **Purpose**: Postal Address for Creditor (Container Tag)
- **Key Features**:
  - Information that locates and identifies a specific address
  - Optional occurrence `[0..1]` but conditional
  - Required fields when present: Street Name, Post Code, Town Name, Country Subdivision, and Country
  - Only structured address plus one address line available

#### 178. `CdtrPstlAdrStrtNmTag.java`
- **Purpose**: Street Name for Creditor Postal Address
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Name of a street or thoroughfare
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 179. `CdtrPstlAdrBldgNbTag.java`
- **Purpose**: Building Number for Creditor Postal Address
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifies the position of a building on a street
  - Optional occurrence `[0..1]`
  - Should be displayed ahead of Street Name
  - Not to be used as a second address line

#### 180. `CdtrPstlAdrPstCdTag.java`
- **Purpose**: Post Code for Creditor Postal Address
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifier for postal sorting
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 181. `CdtrPstlAdrTwnNmTag.java`
- **Purpose**: Town Name for Creditor Postal Address
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of a built-up area
  - Mandatory occurrence `[1..1]`
  - Alphabetic format validation

#### 182. `CdtrPstlAdrCtrySubDvsnTag.java`
- **Purpose**: Country Sub Division for Creditor Postal Address
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Identifies a subdivision of a country (e.g., state, region)
  - Mandatory occurrence `[1..1]`
  - Identifies the state (full name or abbreviation)

#### 183. `CdtrPstlAdrCtryTag.java`
- **Purpose**: Country for Creditor Postal Address
- **Format**: Exactly 2 uppercase letters
- **Key Features**:
  - Length: 2 characters exactly
  - Nation with its own government
  - Mandatory occurrence `[1..1]`
  - ISO 3166 Alpha-2 code validation

#### 184. `CdtrPstlAdrAdrLineTag.java`
- **Purpose**: Address Line for Creditor Postal Address
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Free format text address information
  - Optional occurrence `[0..1]`
  - Used as 'Address Line 2'
  - Should appear after Street Name and before Town Name

#### 185. `CdtrIdTag.java`
- **Purpose**: Identification for Creditor (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a party
  - Optional occurrence `[0..1]` but conditional
  - Container for organisation or private identification
  - Either Private Identification or Organisation Identification must be used

#### 186. `CdtrIdOrgIdTag.java`
- **Purpose**: Organisation Identification for Creditor (Container Tag)
- **Key Features**:
  - Unique and unambiguous way to identify an organisation
  - Mandatory occurrence `[1..1]` within identification
  - Container for LEI and other organisation identifiers
  - Alternative to private identification

#### 187. `CdtrIdOrgIdLEITag.java`
- **Purpose**: LEI for Creditor Organisation Identification
- **Format**: 18 alphanumeric + 2 digits (20 total)
- **Key Features**:
  - Length: 20 characters exactly
  - Legal Entity Identifier for non-consumer parties
  - Mandatory occurrence `[1..1]`
  - LEI format validation

#### 188. `CdtrIdPrvtIdTag.java`
- **Purpose**: Private Identification for Creditor (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a person
  - Mandatory occurrence `[1..1]` within identification
  - Container for date and place of birth
  - Alternative to organisation identification

#### 189. `CdtrIdPrvtIdDtAndPlcOfBirthTag.java`
- **Purpose**: Date And Place Of Birth for Creditor Private Identification (Container Tag)
- **Key Features**:
  - Date and place of birth of a person
  - Mandatory occurrence `[1..1]` within private identification
  - Container for birth date, city, and country
  - Personal identification details

#### 190. `CdtrIdPrvtIdDtAndPlcOfBirthBirthDtTag.java`
- **Purpose**: Birth Date for Creditor Private Identification
- **Format**: YYYY-MM-DD format
- **Key Features**:
  - Length: 10 characters exactly
  - Date on which a person is born
  - Mandatory occurrence `[1..1]`
  - Date format validation

#### 191. `CdtrIdPrvtIdDtAndPlcOfBirthCityOfBirthTag.java`
- **Purpose**: City Of Birth for Creditor Private Identification
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - City where a person was born
  - Mandatory occurrence `[1..1]`
  - Content not validated by system
  - Alphabetic format validation

#### 192. `CdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag.java`
- **Purpose**: Country Of Birth for Creditor Private Identification
- **Format**: Exactly 2 uppercase letters
- **Key Features**:
  - Length: 2 characters exactly
  - Country where a person was born
  - Mandatory occurrence `[1..1]`
  - ISO 3166 Alpha-2 code validation

### Creditor Account Tags

#### 193. `CdtrAcctTag.java`
- **Purpose**: Creditor Account (Container Tag)
- **Key Features**:
  - Unambiguous identification of the account of the creditor
  - Mandatory occurrence `[1..1]`
  - Container for account identification, name, and proxy
  - Account to which payment is to be credited

#### 194. `CdtrAcctIdTag.java`
- **Purpose**: Identification for Creditor Account (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification for the account
  - Mandatory occurrence `[1..1]` within creditor account
  - Container for IBAN or other identification
  - Choice between different identification types

#### 195. `CdtrAcctIdIBANTag.java`
- **Purpose**: IBAN for Creditor Account Identification
- **Format**: 2 letters + 2 digits + 1-30 alphanumeric (max 34 chars)
- **Key Features**:
  - Length: 34 characters maximum
  - International Bank Account Number format
  - Mandatory occurrence `[1..1]` if chosen
  - Only allowed when Local Instrument is "OLO" or "IXB"
  - Required when Local Instrument is "OLO" or "IXB"

#### 196. `CdtrAcctIdOthrTag.java`
- **Purpose**: Other Identification for Creditor Account (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Mandatory occurrence `[1..1]` if chosen
  - Container for other identification types
  - Alternative to IBAN identification

#### 197. `CdtrAcctIdOthrIdTag.java`
- **Purpose**: Other ID for Creditor Account Identification
- **Format**: Alphanumeric with spaces and hyphens up to 34 characters
- **Key Features**:
  - Length: 34 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - May be a token account number
  - Cannot start/end with space or minus
  - No consecutive spaces or minuses allowed
  - Used for Zelle Recipient Payment Profile ID

#### 198. `CdtrAcctNmTag.java`
- **Purpose**: Name for Creditor Account
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Name of the account as assigned by the servicing institution
  - Optional occurrence `[0..1]`
  - Different from account owner name
  - Name by which creditor is known to debtor

#### 199. `CdtrAcctPrxyTag.java`
- **Purpose**: Proxy for Creditor Account (Container Tag)
- **Key Features**:
  - Alternate assumed name for account identification
  - Optional occurrence `[0..1]`
  - Container for proxy identification
  - Used for Zelle alias transactions

#### 200. `CdtrAcctPrxyIdTag.java`
- **Purpose**: Proxy ID for Creditor Account
- **Format**: Alphanumeric with special characters up to 256 characters
- **Key Features**:
  - Length: 256 characters maximum
  - Account identification under another specified name
  - Mandatory occurrence `[1..1]` within proxy
  - May be mobile number, email address, etc.
  - Used to retrieve creditor's account credentials

### Ultimate Creditor Tags

#### 201. `UltmtCdtrTag.java`
- **Purpose**: Ultimate Creditor (Container Tag)
- **Key Features**:
  - Ultimate party to which an amount of money is due
  - Optional occurrence `[0..1]`
  - Only permitted when Local Instrument is "INDIRECT DOMESTIC", "OLO", "IXB", "INTERMEDIARY", or "ZELLE"
  - Container for name, postal address, and identification

#### 202. `UltmtCdtrNmTag.java`
- **Purpose**: Name for Ultimate Creditor
- **Format**: Alphanumeric up to 140 characters
- **Key Features**:
  - Length: 140 characters maximum
  - Name by which a party is known and identified
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 203. `UltmtCdtrPstlAdrTag.java`
- **Purpose**: Postal Address for Ultimate Creditor (Container Tag)
- **Key Features**:
  - Information that locates and identifies a specific address
  - Optional occurrence `[0..1]` but conditional
  - Required fields when present: Street Name, Post Code, Town Name, Country Subdivision, and Country
  - Only structured address plus one address line available

#### 204. `UltmtCdtrPstlAdrStrtNmTag.java`
- **Purpose**: Street Name for Ultimate Creditor Postal Address
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Name of a street or thoroughfare
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 205. `UltmtCdtrPstlAdrBldgNbTag.java`
- **Purpose**: Building Number for Ultimate Creditor Postal Address
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifies the position of a building on a street
  - Optional occurrence `[0..1]`
  - Should be displayed ahead of Street Name
  - Not to be used as a second address line

#### 206. `UltmtCdtrPstlAdrPstCdTag.java`
- **Purpose**: Post Code for Ultimate Creditor Postal Address
- **Format**: Alphanumeric up to 16 characters
- **Key Features**:
  - Length: 16 characters maximum
  - Identifier for postal sorting
  - Mandatory occurrence `[1..1]`
  - Alphanumeric format validation

#### 207. `UltmtCdtrPstlAdrTwnNmTag.java`
- **Purpose**: Town Name for Ultimate Creditor Postal Address
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of a built-up area
  - Mandatory occurrence `[1..1]`
  - Alphabetic format validation

#### 208. `UltmtCdtrPstlAdrCtrySubDvsnTag.java`
- **Purpose**: Country Sub Division for Ultimate Creditor Postal Address
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Identifies a subdivision of a country (e.g., state, region)
  - Mandatory occurrence `[1..1]`
  - Identifies the state (full name or abbreviation)

#### 209. `UltmtCdtrPstlAdrCtryTag.java`
- **Purpose**: Country for Ultimate Creditor Postal Address
- **Format**: Exactly 2 uppercase letters
- **Key Features**:
  - Length: 2 characters exactly
  - Nation with its own government
  - Mandatory occurrence `[1..1]`
  - ISO 3166 Alpha-2 code validation

#### 210. `UltmtCdtrPstlAdrAdrLineTag.java`
- **Purpose**: Address Line for Ultimate Creditor Postal Address
- **Format**: Alphanumeric up to 70 characters
- **Key Features**:
  - Length: 70 characters maximum
  - Free format text address information
  - Optional occurrence `[0..1]`
  - Used as 'Address Line 2'
  - Should appear after Street Name and before Town Name

#### 211. `UltmtCdtrIdTag.java`
- **Purpose**: Identification for Ultimate Creditor (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a party
  - Optional occurrence `[0..1]` but conditional
  - Container for organisation or private identification
  - Either Private Identification or Organisation Identification must be used

#### 212. `UltmtCdtrIdOrgIdTag.java`
- **Purpose**: Organisation Identification for Ultimate Creditor (Container Tag)
- **Key Features**:
  - Unique and unambiguous way to identify an organisation
  - Mandatory occurrence `[1..1]` within identification
  - Container for Any BIC, LEI, and other organisation identifiers
  - Alternative to private identification

#### 213. `UltmtCdtrIdOrgIdAnyBICTag.java`
- **Purpose**: Any BIC for Ultimate Creditor Organisation Identification
- **Format**: 8 or 11 alphanumeric characters
- **Key Features**:
  - Length: 11 characters maximum
  - Business identification code of the organisation
  - Optional occurrence `[0..1]`
  - BIC format validation (4+2+2+3 optional)

#### 214. `UltmtCdtrIdOrgIdLEITag.java`
- **Purpose**: LEI for Ultimate Creditor Organisation Identification
- **Format**: 18 alphanumeric + 2 digits (20 total)
- **Key Features**:
  - Length: 20 characters exactly
  - Legal Entity Identifier for non-consumer parties
  - Optional occurrence `[0..1]`
  - LEI format validation
  - Required if Other identification is not present

#### 215. `UltmtCdtrIdOrgIdOthrTag.java`
- **Purpose**: Other Identification for Ultimate Creditor Organisation Identification (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Optional occurrence `[0..5]` (up to 5 times)
  - Container for other identification types
  - Alternative to BIC and LEI identification

#### 216. `UltmtCdtrIdOrgIdOthrIdTag.java`
- **Purpose**: Other ID for Ultimate Creditor Organisation Identification
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Institution-assigned identification
  - Mandatory occurrence `[1..1]` within other identification
  - Alphanumeric format validation

#### 217. `UltmtCdtrIdOrgIdOthrSchmeNmTag.java`
- **Purpose**: Scheme Name for Ultimate Creditor Organisation Other Identification
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme
  - Optional occurrence `[0..1]`
  - Alphanumeric format validation

#### 218. `UltmtCdtrIdOrgIdOthrSchmeNmPrtryTag.java`
- **Purpose**: Proprietary for Ultimate Creditor Organisation Other Identification Scheme Name
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme in free text form
  - Mandatory occurrence `[1..1]` if chosen
  - Alphanumeric format validation

#### 219. `UltmtCdtrIdPrvtIdTag.java`
- **Purpose**: Private Identification for Ultimate Creditor (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a person
  - Mandatory occurrence `[1..1]` within identification
  - Container for date and place of birth details
  - Alternative to organisation identification

#### 220. `UltmtCdtrIdPrvtIdDtAndPlcOfBirthTag.java`
- **Purpose**: Date And Place Of Birth for Ultimate Creditor Private Identification (Container Tag)
- **Key Features**:
  - Date and place of birth of a person
  - Optional occurrence `[0..1]` within private identification
  - Container for birth date, city, and country of birth
  - Personal identification details

#### 221. `UltmtCdtrIdPrvtIdDtAndPlcOfBirthBirthDtTag.java`
- **Purpose**: Birth Date for Ultimate Creditor Private Identification Date And Place Of Birth
- **Format**: YYYY-MM-DD format
- **Key Features**:
  - Length: 10 characters exactly
  - Date on which a person is born
  - Mandatory occurrence `[1..1]`
  - Date format validation

#### 222. `UltmtCdtrIdPrvtIdDtAndPlcOfBirthCityOfBirthTag.java`
- **Purpose**: City Of Birth for Ultimate Creditor Private Identification Date And Place Of Birth
- **Format**: Alphabetic with spaces up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - City where a person was born
  - Mandatory occurrence `[1..1]`
  - Content not validated by system
  - Alphabetic format validation

#### 223. `UltmtCdtrIdPrvtIdDtAndPlcOfBirthCtryOfBirthTag.java`
- **Purpose**: Country Of Birth for Ultimate Creditor Private Identification Date And Place Of Birth
- **Format**: Exactly 2 uppercase letters
- **Key Features**:
  - Length: 2 characters exactly
  - Country where a person was born
  - Mandatory occurrence `[1..1]`
  - ISO 3166 Alpha-2 code validation

#### 224. `UltmtCdtrIdPrvtIdOthrTag.java`
- **Purpose**: Other Identification for Ultimate Creditor Private Identification (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Optional occurrence `[0..5]` (up to 5 times)
  - Container for other identification types
  - Alternative to date and place of birth

#### 225. `UltmtCdtrIdPrvtIdOthrIdTag.java`
- **Purpose**: Other ID for Ultimate Creditor Private Identification Other
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Specific identifier within creditor's system of record
  - Mandatory occurrence `[1..1]` within other identification
  - May be username, account name/ID, email address, etc.

#### 226. `UltmtCdtrIdPrvtIdOthrSchmeNmTag.java`
- **Purpose**: Scheme Name for Ultimate Creditor Private Identification Other
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme
  - Optional occurrence `[0..1]`
  - Alphanumeric format validation

#### 227. `UltmtCdtrIdPrvtIdOthrSchmeNmPrtryTag.java`
- **Purpose**: Proprietary for Ultimate Creditor Private Identification Other Scheme Name
- **Format**: Alphanumeric up to 35 characters
- **Key Features**:
  - Length: 35 characters maximum
  - Name of the identification scheme in free text form
  - Mandatory occurrence `[1..1]` if chosen
  - Alphanumeric format validation

### Instruction For Creditor Agent Tags

#### 228. `InstrForCdtrAgtTag.java`
- **Purpose**: Instruction For Creditor Agent (Container Tag)
- **Key Features**:
  - Further information related to the processing of the payment instruction
  - Provided by the initiating party and intended for the creditor agent
  - Optional occurrence `[0..5]`
  - Used to inform the Creditor FI about tokenized account information
  - Container for code and instruction information

#### 229. `InstrForCdtrAgtCdTag.java`
- **Purpose**: Code for Instruction For Creditor Agent
- **Format**: 4 character code
- **Key Features**:
  - Length: 4 characters exactly
  - Coded information related to the processing of the payment instruction
  - Mandatory occurrence `[1..1]`
  - Supports codes: PRTK, TKCM, TKSG, TKSP, TKVE, TKXP, TOKN, VLTK
  - Token-related instruction codes for creditor agent

#### 230. `InstrForCdtrAgtInstrInfTag.java`
- **Purpose**: Instruction Information for Instruction For Creditor Agent
- **Format**: Max 140 alphanumeric characters
- **Key Features**:
  - Length: 140 characters maximum
  - Further information complementing the coded instruction
  - Mandatory occurrence `[1..1]`
  - Supports token information, validation data, and control information
  - Different content based on the associated code

### Purpose Tags

#### 231. `PurpTag.java`
- **Purpose**: Purpose (Container Tag)
- **Key Features**:
  - Underlying reason for the payment transaction
  - Optional occurrence `[0..1]`
  - Used by end-customers to provide information about payment nature
  - Content element, not used for processing by agents
  - Container for code or proprietary purpose

#### 232. `PurpCdTag.java`
- **Purpose**: Code for Purpose
- **Format**: 4 character code
- **Key Features**:
  - Length: 4 characters exactly
  - Underlying reason for the payment transaction from external code list
  - Mandatory occurrence `[1..1]` if chosen
  - Supports standard purpose codes like ACCT, CASH, CORT, DIVI, etc.
  - Not verified by Financial Institutions

#### 233. `PurpPrtryTag.java`
- **Purpose**: Proprietary for Purpose
- **Format**: Max 35 alphanumeric characters
- **Key Features**:
  - Length: 35 characters maximum
  - Purpose in a proprietary form
  - Mandatory occurrence `[1..1]` if chosen
  - Alternative to standard purpose codes
  - Free text purpose description

### Related Remittance Information Tags

#### 234. `RltdRmtInfTag.java`
- **Purpose**: Related Remittance Information (Container Tag)
- **Key Features**:
  - Information related to handling of remittance information
  - Optional occurrence `[0..1]`
  - Used when remittance advice has been sent (remt.001)
  - Container for remittance identification and location details
  - Supports external location of remittance information

#### 235. `RltdRmtInfRmtIdTag.java`
- **Purpose**: Remittance Identification for Related Remittance Information
- **Format**: Max 35 alphanumeric characters
- **Key Features**:
  - Length: 35 characters maximum
  - Unique identification for remittance information
  - Optional occurrence `[0..1]`
  - Must be identical to reference in remt.001 message
  - Ensures reconciliation between remt.001 and pacs.008 messages

#### 236. `RltdRmtInfRmtLctnDtlsTag.java`
- **Purpose**: Remittance Location Details for Related Remittance Information (Container Tag)
- **Key Features**:
  - Set of elements for location and/or delivery of remittance information
  - Optional occurrence `[0..1]`
  - Container for method and electronic address
  - Supports different delivery methods for remittance information

#### 237. `RltdRmtInfRmtLctnDtlsMtdTag.java`
- **Purpose**: Method for Related Remittance Information Remittance Location Details
- **Format**: 4 character code
- **Key Features**:
  - Length: 4 characters exactly
  - Method used to deliver the remittance advice information
  - Mandatory occurrence `[1..1]`
  - Supports codes: EMAL (Email), URID (Uniform Resource Identifier)
  - Defines how remittance information is delivered

#### 238. `RltdRmtInfRmtLctnDtlsElctrncAdrTag.java`
- **Purpose**: Electronic Address for Related Remittance Information Remittance Location Details
- **Format**: Max 2048 characters
- **Key Features**:
  - Length: 2048 characters maximum
  - Electronic address to which remittance information is sent
  - Optional occurrence `[0..1]`
  - Supports email addresses and URIs
  - Used with TCH Document Exchange (code 'DX')

### Remittance Information Tags

#### 239. `RmtInfTag.java`
- **Purpose**: Remittance Information (Container Tag)
- **Key Features**:
  - Information supplied to enable matching of entries with items that the transfer is intended to settle
  - Optional occurrence `[0..1]`
  - Container for unstructured and structured remittance information
  - Supports commercial invoices in accounts receivable systems

#### 240. `UstrdTag.java`
- **Purpose**: Unstructured Remittance Information
- **Format**: Max 140 characters (alphanumeric with spaces and pipe)
- **Key Features**:
  - Length: 140 characters maximum
  - Information in unstructured form for matching/reconciliation
  - Optional occurrence `[0..1]`
  - Supports instant bank account validation with unique codes
  - Code must be populated first and separated by '|'
  - Temporary use of Debtor name field through June 30, 2026

#### 241. `StrdTag.java`
- **Purpose**: Structured Remittance Information (Container Tag)
- **Key Features**:
  - Information in structured form for matching/reconciliation
  - Optional occurrence `[0..1]`
  - Used to provide additional amounts for discounts in commercial use cases
  - Required when pacs.008 is generated as result of Request for Return of Funds
  - Container for referred document information, amounts, and party identification

#### 242. `RfrdDocInfTag.java`
- **Purpose**: Referred Document Information (Container Tag)
- **Key Features**:
  - Provides identification and content of referred document
  - Optional occurrence `[0..5]`
  - Used for additional payment information under specific conditions
  - Required for returning funds associated with previously completed Credit Transfer
  - Supports Bill Pay use cases with account numbers and invoice numbers

#### 243. `RfrdDocInfTpTag.java`
- **Purpose**: Type for Referred Document Information (Container Tag)
- **Key Features**:
  - Specifies the type of referred document
  - Optional occurrence `[0..1]`
  - Used for additional information throughout payment chain for Bill Pay use cases
  - Container for code or proprietary type details
  - May be used even when payment is not Bill Pay related

#### 244. `RfrdDocInfTpCdOrPrtryTag.java`
- **Purpose**: Code Or Proprietary for Referred Document Information Type (Container Tag)
- **Key Features**:
  - Provides type details of the referred document
  - Mandatory occurrence `[1..1]`
  - Container for either code or proprietary type specification
  - Supports both standard codes and proprietary identification

#### 245. `RfrdDocInfTpCdTag.java`
- **Purpose**: Code for Referred Document Information Type
- **Format**: Exactly 4 uppercase letters
- **Key Features**:
  - Length: 4 characters exactly
  - Document type in coded form
  - Mandatory occurrence `[1..1]` if chosen
  - Supports code 'CINV' for commercial invoice
  - When populated with 'CINV', invoice number is expected

#### 246. `RfrdDocInfTpPrtryTag.java`
- **Purpose**: Proprietary for Referred Document Information Type
- **Format**: Max 35 alphanumeric characters
- **Key Features**:
  - Length: 35 characters maximum
  - Proprietary identification of remittance document type
  - Mandatory occurrence `[1..1]` if chosen
  - Supports codes: CSCM (Account Number), RTRN (Return of Funds)
  - Used for additional payment information

#### 247. `RfrdDocInfNbTag.java`
- **Purpose**: Number for Referred Document Information
- **Format**: Max 35 alphanumeric characters
- **Key Features**:
  - Length: 35 characters maximum
  - Unique and unambiguous identification of referred document
  - Mandatory occurrence `[1..1]`
  - Content depends on type: Instruction ID, biller account number, or invoice number
  - Supports return of funds and Bill Pay use cases

#### 248. `RfrdDocInfRltdDtTag.java`
- **Purpose**: Related Date for Referred Document Information
- **Format**: YYYY-MM-DD format
- **Key Features**:
  - Length: 10 characters exactly
  - Date associated with the referred document
  - Optional occurrence `[0..1]`
  - Required only when Referred Document Information type is Return (RTRN)
  - Interbank Settlement Date of original Credit Transfer

#### 249. `RfrdDocAmtTag.java`
- **Purpose**: Referred Document Amount (Container Tag)
- **Key Features**:
  - Provides details on amounts of the referred document
  - Optional occurrence `[0..1]`
  - Used to show specific amounts referred from Creditor or Debtor
  - Container for discount applied amounts
  - Supports additional amount information

#### 250. `DscntApldAmtTag.java`
- **Purpose**: Discount Applied Amount (Container Tag)
- **Key Features**:
  - Amount of discount to be applied to amount due and payable to creditor
  - Optional occurrence `[0..2]`
  - Used to show additional amounts with proprietary type codes
  - If type code 'DSCT' is present, code 'FULL' must also be present
  - Container for type, amount, and currency information

#### 251. `DscntApldAmtTpTag.java`
- **Purpose**: Type for Discount Applied Amount
- **Format**: Exactly 4 uppercase letters
- **Key Features**:
  - Length: 4 characters exactly
  - Specifies the type of the amount
  - Mandatory occurrence `[1..1]`
  - Supports codes: DSCT (Discounted Amount), FULL (Full amount payable), ORIG (Originally Requested Amount)
  - DSCT and FULL must be present together

#### 252. `DscntApldAmtTpPrtryTag.java`
- **Purpose**: Proprietary for Discount Applied Amount Type
- **Format**: Max 4 alphanumeric characters
- **Key Features**:
  - Length: 4 characters maximum
  - Amount type in free-text form
  - Mandatory occurrence `[1..1]` if chosen
  - Alternative to standard type codes
  - Supports custom amount type specifications

#### 253. `DscntApldAmtAmtTag.java`
- **Purpose**: Amount for Discount Applied Amount
- **Format**: Numeric with up to 2 fractional digits
- **Key Features**:
  - Amount of money that has been typed
  - Mandatory occurrence `[1..1]`
  - Must comply with ISO 4217 for fractional digits
  - Decimal separator is a dot
  - Supports up to 18 total digits

#### 254. `DscntApldAmtCcyTag.java`
- **Purpose**: Currency for Discount Applied Amount
- **Format**: Exactly 3 uppercase letters
- **Key Features**:
  - Length: 3 characters exactly
  - ISO 4217 Alpha-3 currency code
  - Required occurrence `[required]`
  - Must be registered with ISO 4217 Maintenance Agency
  - Supports major currencies like USD, EUR, GBP, JPY, etc.

#### 255. `InvcrTag.java`
- **Purpose**: Invoicer (Container Tag)
- **Key Features**:
  - Identification of organisation issuing the invoice
  - Optional occurrence `[0..1]`
  - Used when different from creditor or ultimate creditor
  - Carries identifications or account numbers related to invoicer
  - Container for identification details

#### 256. `InvcrIdTag.java`
- **Purpose**: Identification for Invoicer (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a party
  - Mandatory occurrence `[1..1]`
  - Used for identification of ultimate receiver
  - Container for organisation identification
  - Supports conditional usage

#### 257. `InvcrIdOrgIdTag.java`
- **Purpose**: Organisation Identification for Invoicer (Container Tag)
- **Key Features**:
  - Unique and unambiguous way to identify an organisation
  - Mandatory occurrence `[1..1]`
  - Container for other identification schemes
  - Supports institutional identification

#### 258. `InvcrIdOrgIdOthrTag.java`
- **Purpose**: Other for Invoicer Organisation Identification (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Mandatory occurrence `[1..1]`
  - Container for institution-assigned identification
  - Supports custom identification schemes

#### 259. `InvcrIdOrgIdOthrIdTag.java`
- **Purpose**: Identification for Invoicer Organisation Other
- **Format**: Max 35 alphanumeric characters
- **Key Features**:
  - Length: 35 characters maximum
  - Identification assigned by an institution
  - Mandatory occurrence `[1..1]`
  - Used for Biller Identification/Merchant Identification in Bill Pay use cases
  - Supports additional payment information

#### 260. `InvceeTag.java`
- **Purpose**: Invoicee (Container Tag)
- **Key Features**:
  - Identification of party to whom invoice is issued
  - Optional occurrence `[0..1]`
  - Used when different from debtor or ultimate debtor
  - Carries identifications or account numbers related to invoicee
  - Container for identification details

#### 261. `InvceeIdTag.java`
- **Purpose**: Identification for Invoicee (Container Tag)
- **Key Features**:
  - Unique and unambiguous identification of a party
  - Mandatory occurrence `[1..1]`
  - Used for identification of ultimate receiver
  - Container for organisation identification
  - Supports conditional usage

#### 262. `InvceeIdOrgIdTag.java`
- **Purpose**: Organisation Identification for Invoicee (Container Tag)
- **Key Features**:
  - Unique and unambiguous way to identify an organisation
  - Mandatory occurrence `[1..1]`
  - Container for other identification schemes
  - Supports institutional identification

#### 263. `InvceeIdOrgIdOthrTag.java`
- **Purpose**: Other for Invoicee Organisation Identification (Container Tag)
- **Key Features**:
  - Unique identification using an identification scheme
  - Mandatory occurrence `[1..1]`
  - Container for institution-assigned identification
  - Supports custom identification schemes

#### 264. `InvceeIdOrgIdOthrIdTag.java`
- **Purpose**: Identification for Invoicee Organisation Other
- **Format**: Max 35 alphanumeric characters
- **Key Features**:
  - Length: 35 characters maximum
  - Identification assigned by an institution
  - Mandatory occurrence `[1..1]`
  - Used for additional payment information
  - Supports custom identification schemes

## Conclusion

The tag-based approach provides a more maintainable, extensible, and user-friendly way to generate PACS.008 messages. With **264 total tag classes** implemented, each tag is self-contained with its own validation and generation logic, making the system easier to understand, test, and modify. The Ultimate Debtor, Initiating Party, Debtor, Debtor Account, Debtor Agent, Debtor Agent Account, Creditor Agent, Creditor Agent Account, Creditor, Creditor Account, Ultimate Creditor, Instruction For Creditor Agent, Purpose, Related Remittance Information, and Remittance Information sections add comprehensive support for party identification, account management, financial institution identification, flexible identification options, payment instructions, purpose codes, remittance information, document references, discount amounts, and invoice party identification across all payment scenarios.
