package com.training.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    public static void main(String[] args) throws IOException {

        //Path of the file
        FileInputStream file = new FileInputStream(ConfigReader.read(Constants.TEST_DATA_PATH, "TestData.xlsx"));
        //create obj of the workbook
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        //create obj of sheet
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Row row = sheet.getRow(2);
        System.out.println(row.getCell(3));

        int rowCount = sheet.getPhysicalNumberOfRows();
        System.out.println(rowCount);

        for (int i = 0; i < rowCount; i ++) {
            Row row1 = sheet.getRow(i);
            for (int j = 0; j < row1.getPhysicalNumberOfCells(); j++) {
                Cell cell = row1.getCell(j);

                System.out.print(row1.getCell(j).toString() +"\t");
            }
            System.out.println();
        }
    }
}
