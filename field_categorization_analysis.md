# RTP Field Categorization Analysis

## Overview
This document analyzes the field categorizations in the RTP Message Specification v5.0 and compares them with the current implementation.

## Field Categories
- **M (Mandatory)**: Required in every message, occurrence `[1..1]`
- **O (Optional)**: User-selectable, occurrence `[0..1]` or `[0..n]`
- **C (Conditional)**: Required based on business rules or conditions

## Key Findings from Specification Analysis

### Mandatory Fields (M)
Based on the specification document, the following fields are marked as **M** (Mandatory):

1. **FIToFICstmrCdtTrf** - Root element
2. **GrpHdr** - Group Header
3. **MsgId** - Message Identification
4. **CreDtTm** - Creation Date Time
5. **NbOfTxs** - Number Of Transactions
6. **TtlIntrBkSttlmAmt** - Total Interbank Settlement Amount
7. **Ccy** - Currency (within TtlIntrBkSttlmAmt)
8. **IntrBkSttlmDt** - Interbank Settlement Date
9. **SttlmInf** - Settlement Information
10. **SttlmMtd** - Settlement Method
11. **ClrSys** - Clearing System
12. **Cd** - Code (within ClrSys)
13. **CdtTrfTxInf** - Credit Transfer Transaction Information
14. **PmtId** - Payment Identification
15. **InstrId** - Instruction Identification
16. **EndToEndId** - End To End Identification
17. **TxId** - Transaction Identification
18. **PmtTpInf** - Payment Type Information
19. **SvcLvl** - Service Level
20. **Cd** - Code (within SvcLvl)
21. **LclInstrm** - Local Instrument
22. **Prtry** - Proprietary (within LclInstrm)
23. **CtgyPurp** - Category Purpose
24. **Prtry** - Proprietary (within CtgyPurp)
25. **IntrBkSttlmAmt** - Interbank Settlement Amount
26. **Ccy** - Currency (within IntrBkSttlmAmt)
27. **ChrgBr** - Charge Bearer
28. **Dbtr** - Debtor
29. **Nm** - Name (within Dbtr)
30. **DbtrAcct** - Debtor Account
31. **Id** - Identification (within DbtrAcct)
32. **DbtrAgt** - Debtor Agent
33. **FinInstnId** - Financial Institution Identification (within DbtrAgt)
34. **CdtrAgt** - Creditor Agent
35. **FinInstnId** - Financial Institution Identification (within CdtrAgt)
36. **Cdtr** - Creditor
37. **Nm** - Name (within Cdtr)
38. **CdtrAcct** - Creditor Account
39. **Id** - Identification (within CdtrAcct)

### Optional Fields (O)
Based on the specification document, the following fields are marked as **O** (Optional):

1. **UETR** - Universal End-to-End Transaction Reference
2. **ClrSysRef** - Clearing System Reference
3. **PstlAdr** - Postal Address (various locations)
4. **UltmtDbtr** - Ultimate Debtor
5. **UltmtCdtr** - Ultimate Creditor
6. **InstrForCdtrAgt** - Instruction For Creditor Agent
7. **Purp** - Purpose
8. **RmtInf** - Remittance Information
9. **Ustrd** - Unstructured
10. **Strd** - Structured
11. **RfrdDocInf** - Referred Document Information
12. **RfrdDocAmt** - Referred Document Amount
13. **Invcr** - Invoice
14. **Invcee** - Invoicee

### Conditional Fields (C)
Based on the specification document, the following fields are marked as **C** (Conditional):

1. **BICFI** - Business Identifier Code for Financial Institutions
   - Only allowed when Local Instrument is "OLO" or "IXB"
2. **IBAN** - International Bank Account Number
   - Only allowed when Local Instrument is "OLO" or "IXB"
3. **ClrSysMmbId** - Clearing System Member Identification
   - Conditional based on clearing system type
4. **Othr** - Other identification types
   - Conditional based on identification scheme

## Current Implementation Issues

### Issues Found:

1. **BICFITag**: Currently has occurrence `[0..1]` but should be **CONDITIONAL** due to business rules
2. **IBANTag**: Currently has occurrence `[1..1]` but should be **CONDITIONAL** due to business rules
3. **TagRegistry.getTagType()**: The logic for determining conditional fields is incomplete
4. **isConditionalTag()**: The method doesn't properly identify all conditional fields

### Required Fixes:

1. Update `TagRegistry.getTagType()` method to properly handle conditional fields
2. Update `isConditionalTag()` method to identify all conditional patterns
3. Update `optional_fields.yaml` with correct categorization
4. Ensure UI components properly display field types

## Recommendations

1. **Immediate Actions**:
   - Fix the `getTagType()` method in TagRegistry
   - Update the `isConditionalTag()` method with comprehensive rules
   - Update the optional_fields.yaml file

2. **Testing**:
   - Validate that all fields are correctly categorized
   - Test the UI to ensure proper display of field types
   - Verify that conditional field logic works correctly

3. **Documentation**:
   - Update field documentation to reflect correct categorizations
   - Create a comprehensive field reference guide
