# Excel Export with Core Difference Log

## Overview

The Galaxy RTP Validator now includes comprehensive Excel export functionality that generates detailed test case information with a **Core Difference Log** section that tracks changes between test cases.

## Excel Export Features

### 📊 **Four Comprehensive Sheets**

1. **Test Cases Sheet** - Main test case information
2. **Choice Group Analysis Sheet** - Analysis of choice group selections  
3. **Uniqueness Analysis Sheet** - Uniqueness verification details
4. **Core Difference Log Sheet** - **NEW!** Tracks differences between test cases

### 🔍 **Core Difference Log Format**

The Core Difference Log follows the exact format you requested:

| Column Header | Data to Log | Example Output |
|---------------|-------------|----------------|
| Difference From Previous Case | Describe the change in plain language. | TC_002: Changed CdtrAgtAcctId from IBAN to Othr. |
| Field Changed (XML Tag) | The specific field tag (e.g., <IBAN>, <Othr>). | /CdtrAgt/AcctId/Othr |
| New Value/Choice | The data value or the choice selected for the field. | Othr was chosen. |

### 📋 **Template Section**

The Excel includes a template section at the top showing the expected format:

```
Row 1: Difference From Previous Case | Describe the change in plain language. | TC_002: Changed CdtrAgtAcctId from IBAN to Othr.
Row 2: Field Changed (XML Tag) | The specific field tag (e.g., <IBAN>, <Othr>). | /CdtrAgt/AcctId/Othr  
Row 3: New Value/Choice | The data value or the choice selected for the field. | Othr was chosen.
```

### 🔄 **Automatic Difference Detection**

The system automatically:
- **Compares each test case** with the previous one
- **Identifies changed fields** and their new values
- **Maps field names to XML paths** (e.g., `CdtrAgtAcctId` → `/CdtrAgt/AcctId/IBAN`)
- **Generates plain language descriptions** of changes
- **Tracks choice group selections** across test cases

## API Endpoints

### 📥 **Export to Excel**
```http
POST /api/rtp-message/export-excel
Content-Type: application/json

{
  "selectedFields": ["DbtrAgt", "CdtrAgt", "Dbtr", "Cdtr"],
  "generateMaxCombinations": false,
  "maxMessages": 5
}
```

**Response:** Excel file download (`test_case_details.xlsx`)

### 🔍 **Get Test Case Details**
```http
GET /api/rtp-message/test-case/{messageIndex}
```

**Response:**
```json
{
  "testCaseId": "TC_000001",
  "messageIndex": 1,
  "description": "Test Case 1 - Unique tag combination",
  "isUnique": true,
  "generatedAt": "2025-10-23T00:37:08.490465400"
}
```

## Excel Sheet Details

### 📋 **Sheet 1: Test Cases**
- Test Case ID (TC_000001, TC_000002, etc.)
- Message Index
- Generated At timestamp
- Total Fields count
- Included Fields list
- Choice Group Selections
- Tag Combination Signature
- Uniqueness verification
- Description

### 📊 **Sheet 2: Choice Group Analysis**
- Test Case ID
- Choice Group name
- Selected Option
- Frequency
- Percentage

### 🔍 **Sheet 3: Uniqueness Analysis**
- Test Case ID
- Tag Combination Signature
- Permutation Hash
- Is Unique flag
- Unique Fields Count
- Choice Group Count

### 📝 **Sheet 4: Core Difference Log**
- **Template section** with format examples
- **Actual difference log** showing changes between test cases
- **XML path mapping** for each changed field
- **Plain language descriptions** of changes

## XML Path Mapping

The system automatically maps field names to XML paths:

| Field Name | Choice | XML Path |
|------------|--------|----------|
| `CdtrAgtAcctId` | IBAN | `/CdtrAgt/AcctId/IBAN` |
| `CdtrAgtAcctId` | Othr | `/CdtrAgt/AcctId/Othr` |
| `DbtrAgtFinInstnId` | BICFI | `/DbtrAgt/FinInstnId/BICFI` |
| `DbtrAgtFinInstnId` | ClrSysMmbId | `/DbtrAgt/FinInstnId/ClrSysMmbId` |
| `DbtrId` | OrgId | `/Dbtr/Id/OrgId` |
| `DbtrId` | PrvtId | `/Dbtr/Id/PrvtId` |
| `Purp` | Cd | `/Purp/Cd` |
| `Purp` | Prtry | `/Purp/Prtry` |

## Example Core Difference Log Output

```
TC_000002: Changed CdtrAgtAcctId from IBAN to Othr.
Field Changed (XML Tag): /CdtrAgt/AcctId/Othr
New Value/Choice: Othr was chosen.

TC_000003: Changed DbtrAgtFinInstnId from BICFI to ClrSysMmbId.
Field Changed (XML Tag): /DbtrAgt/FinInstnId/ClrSysMmbId
New Value/Choice: ClrSysMmbId was chosen.

TC_000004: Changed DbtrId from OrgId to PrvtId.
Field Changed (XML Tag): /Dbtr/Id/PrvtId
New Value/Choice: PrvtId was chosen.
```

## Usage Examples

### 🚀 **Generate and Export Test Cases**
```bash
# Generate 5 unique test cases and export to Excel
curl -X POST "http://localhost:8080/rtp-message/api/rtp-message/export-excel" \
  -H "Content-Type: application/json" \
  -d '{
    "selectedFields": ["DbtrAgt", "CdtrAgt", "Dbtr", "Cdtr"],
    "generateMaxCombinations": false,
    "maxMessages": 5
  }' \
  --output test_case_details.xlsx
```

### 🔍 **View Specific Test Case**
```bash
# Get details for test case 1
curl -X GET "http://localhost:8080/rtp-message/api/rtp-message/test-case/1"
```

## Technical Implementation

### 🏗️ **Architecture**
- **ExcelExportService**: Main service for Excel generation
- **Apache POI**: Library for Excel file creation
- **Core Difference Log**: Tracks changes between test cases
- **XML Path Mapping**: Maps field names to XML structures

### 🔧 **Key Features**
- **Automatic difference detection** between test cases
- **XML path generation** for changed fields
- **Plain language descriptions** of changes
- **Professional Excel formatting** with headers and styling
- **Multiple analysis sheets** for comprehensive coverage

## Benefits

### ✅ **For Test Case Management**
- **Clear visibility** into what makes each test case unique
- **Easy identification** of differences between test cases
- **Professional documentation** format
- **Comprehensive analysis** of choice group selections

### ✅ **For Quality Assurance**
- **Verification** that each test case is truly unique
- **Tracking** of field changes across test cases
- **Documentation** of XML structure variations
- **Export capability** for external analysis

### ✅ **For Development**
- **Debugging** test case generation logic
- **Validation** of unique message generation
- **Analysis** of choice group permutations
- **Documentation** of test case structures

## File Structure

```
galaxy-rtp-validator-service/
├── src/main/java/com/finzly/galaxy/rtp/generator/
│   ├── ExcelExportService.java          # Main Excel export service
│   ├── CorrectedMessageGenerationService.java  # Message generation
│   └── dto/GeneratedMessage.java        # Message DTO with test case details
└── src/main/java/com/finzly/galaxy/rtp/rest/
    └── CorrectedTagBasedGeneratorController.java  # REST endpoints
```

## Next Steps

1. **Generate test cases** using the API
2. **Export to Excel** using the export endpoint
3. **Review the Core Difference Log** to understand changes
4. **Use test case details** for individual analysis
5. **Share Excel files** with stakeholders for review

The Excel export now provides comprehensive test case documentation with the exact Core Difference Log format you requested! 🎉
