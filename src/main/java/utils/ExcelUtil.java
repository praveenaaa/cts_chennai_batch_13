package utils;


import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static final String EXCEL_PATH =
            "src/test/resource/testdata.xlsx";

    /**
     * Reads complete Excel sheet and returns data as Object[][]
     * Used for TestNG DataProvider
     */
    public static Object[][] getTestData() {

        Object[][] data = null;

        try {
            FileInputStream fis =
                    new FileInputStream(new File(EXCEL_PATH));
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) {
                for (int j = 0; j < colCount; j++) {

                    Cell cell = sheet
                            .getRow(i)
                            .getCell(j);

                    data[i - 1][j] =
                            new DataFormatter()
                                    .formatCellValue(cell);
                }
            }
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}