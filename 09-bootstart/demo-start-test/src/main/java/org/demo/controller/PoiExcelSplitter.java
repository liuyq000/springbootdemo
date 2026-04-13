package org.demo.controller;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class PoiExcelSplitter {

    public static void splitExcel(String inputPath, String outputDir, int rowsPerFile) {
        try (FileInputStream fis = new FileInputStream(inputPath);
             Workbook sourceWorkbook = new XSSFWorkbook(fis)) { // 使用 XSSFWorkbook 读取源文件

            Sheet sourceSheet = sourceWorkbook.getSheetAt(0);
            int totalRows = sourceSheet.getPhysicalNumberOfRows();
            
            // 获取表头（假设第一行是表头）
            Row headerRow = sourceSheet.getRow(0);

            int fileCount = 0;
            // 每次创建一个新的工作簿
            for (int startRow = 0; startRow < totalRows; startRow += rowsPerFile) {
                fileCount++;
                // 使用 SXSSFWorkbook 进行流式写入，防止内存溢出
                try (SXSSFWorkbook newWorkbook = new SXSSFWorkbook()) {
                    Sheet newSheet = newWorkbook.createSheet("Sheet1");
                    
                    // 1. 写入表头
                    copyRow(headerRow, newSheet.createRow(0));

                    // 2. 写入数据行
                    int endRow = Math.min(startRow + rowsPerFile, totalRows);
                    for (int i = startRow + 1; i < endRow; i++) { // 从 startRow+1 开始，因为第0行是表头
                        Row sourceRow = sourceSheet.getRow(i);
                        if (sourceRow != null) {
                            copyRow(sourceRow, newSheet.createRow(i - startRow));
                        }
                    }

                    // 3. 保存文件
                    String outputFilePath = outputDir + "split_file_" + fileCount + ".xlsx";
                    try (FileOutputStream fos = new FileOutputStream(outputFilePath)) {
                        newWorkbook.write(fos);
                    }
                    System.out.println("生成文件: " + outputFilePath);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 简单的行复制工具方法
    private static void copyRow(Row sourceRow, Row targetRow) {
        for (int i = 0; i < sourceRow.getPhysicalNumberOfCells(); i++) {
            Cell sourceCell = sourceRow.getCell(i);
            Cell targetCell = targetRow.createCell(i);
            if (sourceCell != null) {
                targetCell.setCellValue(sourceCell.toString()); // 简单复制值，如需保留格式需增加样式代码
            }
        }
    }

    public static void main(String[] args) {
        splitExcel("E:\\05-data\\123.xlsx", "E:\\05-data\\output\\", 350);
    }
}