package vn.ngocanh.assetmanagement.asset.service;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vn.ngocanh.assetmanagement.asset.controller.admin.AssetGroupController;
import vn.ngocanh.assetmanagement.asset.domain.AssetGroup;
import jakarta.servlet.ServletContext;

@Service
public class UploadService {

    private final ServletContext servletContext;
    @Autowired
    private AssetGroupService assetGroupService;

    public UploadService(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    public String handleUploadFile(MultipartFile file, String folderPath) {
        if (file.isEmpty()) {
            return "";
        }
        String rootPath = this.servletContext.getRealPath("/resource/images");
        String finalName = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        try {
            byte[] bytes;
            bytes = file.getBytes();

            File dir = new File(rootPath + File.separator + folderPath);
            if (!dir.exists())
                dir.mkdirs();

            // Create the file on server
            File serverFile = new File(dir.getAbsolutePath() + File.separator + finalName);

            BufferedOutputStream stream = new BufferedOutputStream(
                    new FileOutputStream(serverFile));
            stream.write(bytes);
            stream.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return finalName;
    }

    @Transactional
    public List<AssetGroup> importAssetGroupsFromExcel(MultipartFile file) {
        List<AssetGroup> assetGroups = new ArrayList<>();
        List<AssetGroup> validAssetGroups = new ArrayList<>();
        Set<String> existingCodes = new HashSet<>();
        Set<String> existingNames = new HashSet<>();
        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            // Skip header row
            if (rowIterator.hasNext()) {
                rowIterator.next();
                System.out.println("Skipped header row");
            }

            int rowIndex = 1;
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                rowIndex++;
                System.out.println("Processing row " + rowIndex);

                AssetGroup assetGroup = createAssetGroupFromRow(row);
                System.out.println("Created AssetGroup: "
                        + (assetGroup != null ? assetGroup.getCode() + " - " + assetGroup.getName() : "null"));
                if (assetGroup != null) {
                    String code = assetGroup.getCode();
                    String name = assetGroup.getName();
                    System.out.println("Checking code: '" + code + "', name: '" + name + "'");

                    // Only check code duplicates if code is not empty
                    if (code != null && !code.trim().isEmpty()) {
                        // Check for duplicate codes in current import
                        if (existingCodes.contains(code)) {
                            System.out.println("Skip - duplicate code in current import: " + code);
                            continue;
                        }
                        // Check for duplicate codes in database
                        if (this.assetGroupService.existsByCode(code)) {
                            System.out.println("Skip - code exists in database: " + code);
                            continue;
                        }
                        existingCodes.add(code);
                    }

                    // Check for duplicate names
                    if (existingNames.contains(name)) {
                        System.out.println("Skip - duplicate name in current import: " + name);
                        continue;
                    }
                    // Check for duplicate names in database
                    if (this.assetGroupService.existsByName(name)) {
                        System.out.println("Skip - name exists in database: " + name);
                        continue;
                    }
                    existingNames.add(name);

                    validAssetGroups.add(assetGroup);
                } else {
                    System.out.println("AssetGroup is null for row " + rowIndex);
                }
            }

            // Save all valid asset groups at once
            if (!validAssetGroups.isEmpty()) {
                System.out.println("About to save " + validAssetGroups.size() + " AssetGroups");
                assetGroups = this.assetGroupService.saveAllAssetGroups(validAssetGroups);
                System.out.println("Saved successfully!");
            }

            System.out.println("Total imported: " + assetGroups.size());
            return assetGroups;
        } catch (Exception e) {
            // Log the error but don't throw it
            System.out.println("Error during import: " + e.getMessage());
            e.printStackTrace();
            return assetGroups;
        }
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                // Format numbers without decimal places if they're whole numbers
                double numericValue = cell.getNumericCellValue();
                if (numericValue == Math.floor(numericValue)) {
                    return String.format("%.0f", numericValue);
                }
                return String.valueOf(numericValue);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    switch (cell.getCachedFormulaResultType()) {
                        case NUMERIC:
                            return String.valueOf(cell.getNumericCellValue());
                        case STRING:
                            return cell.getStringCellValue();
                        case BOOLEAN:
                            return String.valueOf(cell.getBooleanCellValue());
                        default:
                            return "";
                    }
                } catch (Exception e) {
                    return "";
                }
            case BLANK:
                return "";
            default:
                return "";
        }
    } // Helper method to validate and format group data

    private AssetGroup createAssetGroupFromRow(Row row) {
        AssetGroup assetGroup = new AssetGroup();

        String code = getCellValueAsString(row.getCell(0)); // Code is in column A (index 0)
        assetGroup.setCode(code.toUpperCase().trim());

        assetGroup.setName(getCellValueAsString(row.getCell(1))); // Name in column B (index 1)
        assetGroup.setState(Boolean.parseBoolean(getCellValueAsString(row.getCell(2)))); // State in column C (index 2)
        assetGroup.setNote(getCellValueAsString(row.getCell(3))); // note in column D (index 3)

        System.out.println("Raw data - Code: '" + getCellValueAsString(row.getCell(0)) + "', Name: '"
                + getCellValueAsString(row.getCell(1)) + "'");

        return assetGroup;
    }

    public void exportAssetGroupsToExcel(OutputStream outputStream) {
        List<AssetGroup> assetGroups = this.assetGroupService.getAllAssetGroup();

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("AssetGroups");

            // Create header row
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Mã nhóm tài sản");
            headerRow.createCell(1).setCellValue("Tên nhóm tài sản");
            headerRow.createCell(2).setCellValue("trạng thái");
            headerRow.createCell(3).setCellValue("ghi chú");
            // Create data rows
            int rowNum = 1;
            for (AssetGroup assetGroup : assetGroups) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(assetGroup.getCode());
                row.createCell(1).setCellValue(assetGroup.getName());
                row.createCell(2).setCellValue(assetGroup.getState());
                row.createCell(3).setCellValue(assetGroup.getNote() != null ? assetGroup.getNote() : "");
            }

            // Autosize columns
            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(outputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
