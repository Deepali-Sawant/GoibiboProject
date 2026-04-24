package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;

public class ExcelUtils {

    static Workbook workbook;
    static Sheet sheet;

    // Open Excel File
    public static void openExcel(String filePath, String sheetName)
    {
        try
        {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    // Get Row Count
    public static int getRowCount()
    {
        int rows = sheet.getLastRowNum();
        return rows;
    }

    // Get Cell Data
    public static String getCellData(int rowNum, int colNum)
    {
        String data = "";

        try
        {
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);

            data = cell.toString();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return data;
    }
    public static Object[][] getSheetData()
    {
        int rows = sheet.getLastRowNum(); // ignore header
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows][cols];

        for (int i = 1; i <= rows; i++) // start from 1 (skip header)
        {
            Row row = sheet.getRow(i);

            for (int j = 0; j < cols; j++)
            {
                Cell cell = row.getCell(j);
               // data[i - 1][j] = cell.toString();
                DataFormatter formatter = new DataFormatter();
                data[i - 1][j] = formatter.formatCellValue(cell);
            }
        }

        return data;
    }

    // Close Excel File
    public static void closeExcel()
    {
        try
        {
            workbook.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}