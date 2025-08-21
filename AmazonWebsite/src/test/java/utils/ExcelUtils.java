package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {
    public static String getData(String filePath, int rowNum, int cellNum) {
        String value = "";
        try {
            FileInputStream fis = new FileInputStream(filePath);
            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheetAt(0);
            value = sheet.getRow(rowNum).getCell(cellNum).getStringCellValue();
            wb.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return value;
    }
}
