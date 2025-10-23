package com.finzly.galaxy.rtp.generator;

import com.finzly.galaxy.rtp.generator.dto.GeneratedMessage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Service for exporting test case details to Excel
 */
@Service
public class ExcelExportService {

    /**
     * Export test case details to Excel format
     */
    public byte[] exportTestCaseDetailsToExcel(List<GeneratedMessage> messages) throws IOException {
        Workbook workbook = new XSSFWorkbook();

        // Create ONLY the test case field categorization sheet (primary sheet)
        Sheet categorizationSheet = workbook.createSheet("Test Case Field Categorization");
        createTestCaseFieldCategorizationSheet(categorizationSheet, messages);

        // Convert to byte array
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream.toByteArray();
    }

    /**
     * Create test case field categorization sheet
     * Shows for each test case: Mandatory fields, Optional fields, Conditional
     * fields, Unique field tags
     */
    private void createTestCaseFieldCategorizationSheet(Sheet sheet, List<GeneratedMessage> messages) {
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
                "Test Case ID", "Mandatory Fields", "Optional Fields", "Conditional Fields",
                "Unique Field Tags (Choice Groups)"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(createHeaderStyle(sheet.getWorkbook()));
        }

        int rowNum = 1;

        for (int msgIndex = 0; msgIndex < messages.size(); msgIndex++) {
            GeneratedMessage message = messages.get(msgIndex);
            Map<String, Object> testCaseDetails = message.getTestCaseDetails();
            String testCaseId = (String) testCaseDetails.get("testCaseId");

            Row row = sheet.createRow(rowNum++);

            // Test Case ID
            row.createCell(0).setCellValue(testCaseId);

            // Categorize fields by their status
            Set<String> mandatoryFields = new HashSet<>();
            Set<String> optionalFields = new HashSet<>();
            Set<String> conditionalFields = new HashSet<>();
            Set<String> uniqueFieldTags = new HashSet<>();

            // Get included fields
            Set<String> includedFields = message.getIncludedFields();

            // Get choice group selections (unique field tags)
            Map<String, String> choiceGroupSelections = message.getChoiceGroupSelections();
            for (String choiceGroup : choiceGroupSelections.keySet()) {
                uniqueFieldTags.add(choiceGroup + " -> " + choiceGroupSelections.get(choiceGroup));
            }

            // Categorize fields based on their names and patterns
            for (String field : includedFields) {
                if (isMandatoryField(field)) {
                    mandatoryFields.add(field);
                } else if (isOptionalField(field)) {
                    optionalFields.add(field);
                } else if (isConditionalField(field)) {
                    conditionalFields.add(field);
                } else {
                    // Default to optional if not categorized
                    optionalFields.add(field);
                }
            }

            // Populate the row
            row.createCell(1).setCellValue(String.join(", ", mandatoryFields));
            row.createCell(2).setCellValue(String.join(", ", optionalFields));
            row.createCell(3).setCellValue(String.join(", ", conditionalFields));
            row.createCell(4).setCellValue(String.join(", ", uniqueFieldTags));
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Determine if a field is mandatory based on its name and patterns
     */
    private boolean isMandatoryField(String fieldName) {
        // Core mandatory fields in PACS.008
        if (fieldName.equals("GrpHdr") || fieldName.equals("MsgId") || fieldName.equals("CreDtTm") ||
                fieldName.equals("NbOfTxs") || fieldName.equals("SttlmInf") || fieldName.equals("SttlmMtd") ||
                fieldName.equals("ClrSys") || fieldName.equals("Cd") || fieldName.equals("PmtId") ||
                fieldName.equals("InstrId") || fieldName.equals("EndToEndId") || fieldName.equals("TxId") ||
                fieldName.equals("PmtTpInf") || fieldName.equals("SvcLvl") || fieldName.equals("LclInstrm") ||
                fieldName.equals("CtgyPurp") || fieldName.equals("IntrBkSttlmAmt") || fieldName.equals("Ccy") ||
                fieldName.equals("ChrgBr") || fieldName.equals("DbtrAgt") || fieldName.equals("CdtrAgt") ||
                fieldName.equals("Dbtr") || fieldName.equals("Cdtr") || fieldName.equals("IntrBkSttlmAmt")) {
            return true;
        }

        // Mandatory child fields
        if (fieldName.contains("FinInstnId") && !fieldName.contains("AcctId")) {
            return true;
        }

        return false;
    }

    /**
     * Determine if a field is optional based on its name and patterns
     */
    private boolean isOptionalField(String fieldName) {
        // Optional fields
        if (fieldName.startsWith("PrvsInstgAgt") || fieldName.startsWith("IntrmyAgt") ||
                fieldName.equals("UltmtDbtr") || fieldName.equals("UltmtCdtr") ||
                fieldName.equals("DbtrAcct") || fieldName.equals("CdtrAcct") ||
                fieldName.equals("Purp") || fieldName.equals("RmtInf") ||
                fieldName.contains("AcctId") || fieldName.contains("Nm") ||
                fieldName.contains("PstlAdr") || fieldName.contains("Id")) {
            return true;
        }

        return false;
    }

    /**
     * Determine if a field is conditional based on its name and patterns
     */
    private boolean isConditionalField(String fieldName) {
        // Conditional fields (choice group fields)
        if (fieldName.contains("FinInstnId") || fieldName.contains("AcctId") ||
                fieldName.contains("Id") || fieldName.equals("Purp") ||
                fieldName.contains("BICFI") || fieldName.contains("ClrSysMmbId") ||
                fieldName.contains("IBAN") || fieldName.contains("Othr") ||
                fieldName.contains("OrgId") || fieldName.contains("PrvtId")) {
            return true;
        }

        return false;
    }

    /**
     * Create comprehensive test case differences sheet
     */
    private void createTestCaseDifferencesSheet(Sheet sheet, List<GeneratedMessage> messages) {
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
                "Test Case ID", "Message Index", "Field Name", "Field Path", "Choice Group",
                "Selected Choice", "XML Tag", "Value", "Difference From Previous", "Structural Change"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(createHeaderStyle(sheet.getWorkbook()));
        }

        int rowNum = 1;
        Map<String, String> previousChoices = new HashMap<>();

        for (int msgIndex = 0; msgIndex < messages.size(); msgIndex++) {
            GeneratedMessage message = messages.get(msgIndex);
            Map<String, Object> testCaseDetails = message.getTestCaseDetails();
            String testCaseId = (String) testCaseDetails.get("testCaseId");

            // Get choice group selections
            Map<String, String> choiceGroupSelections = message.getChoiceGroupSelections();

            // Get included fields
            Set<String> includedFields = message.getIncludedFields();

            // Process each choice group selection
            for (Map.Entry<String, String> entry : choiceGroupSelections.entrySet()) {
                String fieldName = entry.getKey();
                String selectedChoice = entry.getValue();
                String previousChoice = previousChoices.get(fieldName);

                // Determine if this is a structural change
                boolean isStructuralChange = (previousChoice != null && !previousChoice.equals(selectedChoice));

                // Create row for this field
                Row row = sheet.createRow(rowNum++);

                // Test Case ID
                row.createCell(0).setCellValue(testCaseId);

                // Message Index
                row.createCell(1).setCellValue(msgIndex + 1);

                // Field Name
                row.createCell(2).setCellValue(fieldName);

                // Field Path (XML path)
                row.createCell(3).setCellValue(getFieldXmlPath(fieldName, selectedChoice));

                // Choice Group
                row.createCell(4).setCellValue(getChoiceGroupName(fieldName));

                // Selected Choice
                row.createCell(5).setCellValue(selectedChoice);

                // XML Tag
                row.createCell(6).setCellValue(getXmlTag(fieldName, selectedChoice));

                // Value
                row.createCell(7).setCellValue(getFieldValue(fieldName, selectedChoice));

                // Difference From Previous
                if (isStructuralChange) {
                    row.createCell(8).setCellValue("Changed from " + previousChoice + " to " + selectedChoice);
                } else if (previousChoice == null) {
                    row.createCell(8).setCellValue("New field");
                } else {
                    row.createCell(8).setCellValue("Same as previous");
                }

                // Structural Change
                row.createCell(9).setCellValue(isStructuralChange ? "YES" : "NO");

                // Update previous choices
                previousChoices.put(fieldName, selectedChoice);
            }

            // Add separator row between test cases
            if (msgIndex < messages.size() - 1) {
                Row separatorRow = sheet.createRow(rowNum++);
                for (int i = 0; i < headers.length; i++) {
                    separatorRow.createCell(i).setCellValue("---");
                }
            }
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Get XML path for a field and choice
     */
    private String getFieldXmlPath(String fieldName, String choice) {
        if (fieldName.contains("FinInstnId")) {
            if ("BICFI".equals(choice)) {
                return "/" + fieldName.replace("FinInstnId", "") + "/FinInstnId/BICFI";
            } else if ("ClrSysMmbId".equals(choice)) {
                return "/" + fieldName.replace("FinInstnId", "") + "/FinInstnId/ClrSysMmbId";
            }
        } else if (fieldName.contains("AcctId")) {
            if ("IBAN".equals(choice)) {
                return "/" + fieldName.replace("AcctId", "") + "/AcctId/IBAN";
            } else if ("Othr".equals(choice)) {
                return "/" + fieldName.replace("AcctId", "") + "/AcctId/Othr";
            }
        } else if (fieldName.contains("Id")) {
            if ("OrgId".equals(choice)) {
                return "/" + fieldName.replace("Id", "") + "/Id/OrgId";
            } else if ("PrvtId".equals(choice)) {
                return "/" + fieldName.replace("Id", "") + "/Id/PrvtId";
            }
        } else if ("Purp".equals(fieldName)) {
            if ("Cd".equals(choice)) {
                return "/Purp/Cd";
            } else if ("Prtry".equals(choice)) {
                return "/Purp/Prtry";
            }
        }
        return "/" + fieldName + "/" + choice;
    }

    /**
     * Get choice group name for a field
     */
    private String getChoiceGroupName(String fieldName) {
        if (fieldName.contains("FinInstnId")) {
            return "Financial Institution ID";
        } else if (fieldName.contains("AcctId")) {
            return "Account ID";
        } else if (fieldName.contains("Id")) {
            return "Party ID";
        } else if ("Purp".equals(fieldName)) {
            return "Purpose";
        }
        return "Other";
    }

    /**
     * Get XML tag for a field and choice
     */
    private String getXmlTag(String fieldName, String choice) {
        return "<" + choice + ">";
    }

    /**
     * Get field value for a field and choice
     */
    private String getFieldValue(String fieldName, String choice) {
        if ("BICFI".equals(choice)) {
            return "BANKCODE";
        } else if ("ClrSysMmbId".equals(choice)) {
            return "MEMBERID";
        } else if ("IBAN".equals(choice)) {
            return "ACCOUNT123456789";
        } else if ("Othr".equals(choice)) {
            return "OTHERID";
        } else if ("OrgId".equals(choice)) {
            return "ORGID123";
        } else if ("PrvtId".equals(choice)) {
            return "PRIVATEID";
        } else if ("Cd".equals(choice)) {
            return "PURPOSE_CODE";
        } else if ("Prtry".equals(choice)) {
            return "PROPRIETARY";
        }
        return choice;
    }

    /**
     * Create test case details sheet
     */
    private void createTestCaseSheet(Sheet sheet, List<GeneratedMessage> messages) {
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
                "Test Case ID", "Message Index", "Generated At", "Total Fields",
                "Included Fields", "Choice Group Selections", "Tag Combination Signature",
                "Is Unique", "Description"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(createHeaderStyle(sheet.getWorkbook()));
        }

        // Create data rows
        int rowNum = 1;
        for (GeneratedMessage message : messages) {
            Row row = sheet.createRow(rowNum++);

            Map<String, Object> testCaseDetails = message.getTestCaseDetails();
            if (testCaseDetails != null) {
                row.createCell(0).setCellValue((String) testCaseDetails.get("testCaseId"));
                row.createCell(1).setCellValue((Integer) testCaseDetails.get("messageIndex"));
                row.createCell(2).setCellValue((String) testCaseDetails.get("generatedAt"));

                Map<String, Object> tagStructure = (Map<String, Object>) testCaseDetails.get("tagStructure");
                if (tagStructure != null) {
                    row.createCell(3).setCellValue((Integer) tagStructure.get("totalFields"));
                    row.createCell(4)
                            .setCellValue(String.join(", ", (List<String>) tagStructure.get("includedFields")));

                    Map<String, Object> choiceGroups = (Map<String, Object>) tagStructure.get("choiceGroupSelections");
                    if (choiceGroups != null) {
                        StringBuilder choiceGroupStr = new StringBuilder();
                        for (Map.Entry<String, Object> entry : choiceGroups.entrySet()) {
                            choiceGroupStr.append(entry.getKey()).append("=").append(entry.getValue()).append("; ");
                        }
                        row.createCell(5).setCellValue(choiceGroupStr.toString());
                    }
                }

                row.createCell(6).setCellValue(message.getTagCombinationSignature());

                Map<String, Object> uniqueness = (Map<String, Object>) testCaseDetails.get("uniqueness");
                if (uniqueness != null) {
                    row.createCell(7).setCellValue((Boolean) uniqueness.get("isUnique"));
                }

                row.createCell(8).setCellValue((String) testCaseDetails.get("description"));
            }
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Create choice group analysis sheet
     */
    private void createChoiceGroupAnalysisSheet(Sheet sheet, List<GeneratedMessage> messages) {
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
                "Test Case ID", "Choice Group", "Selected Option", "Frequency", "Percentage"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(createHeaderStyle(sheet.getWorkbook()));
        }

        // Analyze choice group selections
        int rowNum = 1;
        for (GeneratedMessage message : messages) {
            Map<String, Object> testCaseDetails = message.getTestCaseDetails();
            if (testCaseDetails != null) {
                String testCaseId = (String) testCaseDetails.get("testCaseId");
                Map<String, Object> tagStructure = (Map<String, Object>) testCaseDetails.get("tagStructure");

                if (tagStructure != null) {
                    Map<String, Object> choiceGroups = (Map<String, Object>) tagStructure.get("choiceGroupSelections");
                    if (choiceGroups != null) {
                        for (Map.Entry<String, Object> entry : choiceGroups.entrySet()) {
                            Row row = sheet.createRow(rowNum++);
                            row.createCell(0).setCellValue(testCaseId);
                            row.createCell(1).setCellValue(entry.getKey());
                            row.createCell(2).setCellValue(entry.getValue().toString());
                            row.createCell(3).setCellValue(1); // Frequency
                            row.createCell(4).setCellValue(100.0 / messages.size()); // Percentage
                        }
                    }
                }
            }
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Create uniqueness analysis sheet
     */
    private void createUniquenessAnalysisSheet(Sheet sheet, List<GeneratedMessage> messages) {
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
                "Test Case ID", "Tag Combination Signature", "Permutation Hash",
                "Is Unique", "Unique Fields Count", "Choice Group Count"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(createHeaderStyle(sheet.getWorkbook()));
        }

        // Create data rows
        int rowNum = 1;
        for (GeneratedMessage message : messages) {
            Row row = sheet.createRow(rowNum++);

            Map<String, Object> testCaseDetails = message.getTestCaseDetails();
            if (testCaseDetails != null) {
                row.createCell(0).setCellValue((String) testCaseDetails.get("testCaseId"));
                row.createCell(1).setCellValue(message.getTagCombinationSignature());

                Map<String, Object> uniqueness = (Map<String, Object>) testCaseDetails.get("uniqueness");
                if (uniqueness != null) {
                    row.createCell(2).setCellValue(uniqueness.get("permutationHash").toString());
                    row.createCell(3).setCellValue((Boolean) uniqueness.get("isUnique"));
                }

                Map<String, Object> tagStructure = (Map<String, Object>) testCaseDetails.get("tagStructure");
                if (tagStructure != null) {
                    row.createCell(4).setCellValue((Integer) tagStructure.get("totalFields"));

                    Map<String, Object> choiceGroups = (Map<String, Object>) tagStructure.get("choiceGroupSelections");
                    if (choiceGroups != null) {
                        row.createCell(5).setCellValue(choiceGroups.size());
                    }
                }
            }
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Create core difference log sheet
     */
    private void createCoreDifferenceLogSheet(Sheet sheet, List<GeneratedMessage> messages) {
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
                "Column Header", "Data to Log", "Example Output"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(createHeaderStyle(sheet.getWorkbook()));
        }

        // Create template row
        Row templateRow = sheet.createRow(1);
        templateRow.createCell(0).setCellValue("Difference From Previous Case");
        templateRow.createCell(1).setCellValue("Describe the change in plain language.");
        templateRow.createCell(2).setCellValue("TC_002: Changed CdtrAgtAcctId from IBAN to Othr.");

        Row templateRow2 = sheet.createRow(2);
        templateRow2.createCell(0).setCellValue("Field Changed (XML Tag)");
        templateRow2.createCell(1).setCellValue("The specific field tag (e.g., <IBAN>, <Othr>).");
        templateRow2.createCell(2).setCellValue("/CdtrAgt/AcctId/Othr");

        Row templateRow3 = sheet.createRow(3);
        templateRow3.createCell(0).setCellValue("New Value/Choice");
        templateRow3.createCell(1).setCellValue("The data value or the choice selected for the field.");
        templateRow3.createCell(2).setCellValue("Othr was chosen.");

        // Create actual difference log data
        int rowNum = 5; // Start after template
        Map<String, String> previousChoices = new HashMap<>();

        for (int i = 0; i < messages.size(); i++) {
            GeneratedMessage message = messages.get(i);
            Map<String, Object> testCaseDetails = message.getTestCaseDetails();

            if (testCaseDetails != null) {
                String testCaseId = (String) testCaseDetails.get("testCaseId");
                Map<String, Object> tagStructure = (Map<String, Object>) testCaseDetails.get("tagStructure");

                if (tagStructure != null) {
                    Map<String, Object> choiceGroups = (Map<String, Object>) tagStructure.get("choiceGroupSelections");
                    if (choiceGroups != null) {
                        // Compare with previous choices
                        for (Map.Entry<String, Object> entry : choiceGroups.entrySet()) {
                            String fieldName = entry.getKey();
                            String currentChoice = entry.getValue().toString();
                            String previousChoice = previousChoices.get(fieldName);

                            if (previousChoice != null && !previousChoice.equals(currentChoice)) {
                                // Create difference log entry
                                Row diffRow = sheet.createRow(rowNum++);
                                diffRow.createCell(0).setCellValue("Difference From Previous Case");
                                diffRow.createCell(1).setCellValue("Describe the change in plain language.");
                                diffRow.createCell(2).setCellValue(testCaseId + ": Changed " + fieldName + " from "
                                        + previousChoice + " to " + currentChoice + ".");

                                Row fieldRow = sheet.createRow(rowNum++);
                                fieldRow.createCell(0).setCellValue("Field Changed (XML Tag)");
                                fieldRow.createCell(1).setCellValue("The specific field tag (e.g., <IBAN>, <Othr>).");
                                fieldRow.createCell(2).setCellValue(getXmlPath(fieldName, currentChoice));

                                Row valueRow = sheet.createRow(rowNum++);
                                valueRow.createCell(0).setCellValue("New Value/Choice");
                                valueRow.createCell(1)
                                        .setCellValue("The data value or the choice selected for the field.");
                                valueRow.createCell(2).setCellValue(currentChoice + " was chosen.");

                                // Add empty row for separation
                                rowNum++;
                            }

                            // Update previous choices
                            previousChoices.put(fieldName, currentChoice);
                        }
                    }
                }
            }
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Get XML path for a field and choice
     */
    private String getXmlPath(String fieldName, String choice) {
        // Map field names to XML paths
        if (fieldName.contains("FinInstnId")) {
            if ("BICFI".equals(choice)) {
                return "/" + fieldName.replace("FinInstnId", "") + "/FinInstnId/BICFI";
            } else if ("ClrSysMmbId".equals(choice)) {
                return "/" + fieldName.replace("FinInstnId", "") + "/FinInstnId/ClrSysMmbId";
            }
        } else if (fieldName.contains("AcctId")) {
            if ("IBAN".equals(choice)) {
                return "/" + fieldName.replace("AcctId", "") + "/AcctId/IBAN";
            } else if ("Othr".equals(choice)) {
                return "/" + fieldName.replace("AcctId", "") + "/AcctId/Othr";
            }
        } else if (fieldName.contains("Id")) {
            if ("OrgId".equals(choice)) {
                return "/" + fieldName.replace("Id", "") + "/Id/OrgId";
            } else if ("PrvtId".equals(choice)) {
                return "/" + fieldName.replace("Id", "") + "/Id/PrvtId";
            }
        } else if ("Purp".equals(fieldName)) {
            if ("Cd".equals(choice)) {
                return "/Purp/Cd";
            } else if ("Prtry".equals(choice)) {
                return "/Purp/Prtry";
            }
        }

        return "/" + fieldName + "/" + choice;
    }

    /**
     * Create header style
     */
    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return style;
    }
}
