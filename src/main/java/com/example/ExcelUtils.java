package com.example;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javafx.collections.ObservableList;

public class ExcelUtils {

    public static void writeProjectsToExcel(String fileName, ObservableList<Project> projects) throws IOException {
        // Δημιουργία νέου βιβλίου εργασίας Excel
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Projects");

        // Δημιουργία της γραμμής κεφαλίδων
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Project Name");
        headerRow.createCell(1).setCellValue("Description");
        headerRow.createCell(2).setCellValue("Start Date");
        headerRow.createCell(3).setCellValue("End Date");

        // Προσθήκη δεδομένων έργων στο φύλλο
        int rowNum = 1;
        for (Project project : projects) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(project.getName());
            row.createCell(1).setCellValue(project.getDescription());
            row.createCell(2).setCellValue(project.getStartDate());
            row.createCell(3).setCellValue(project.getEndDate());
        }

        // Γράψιμο του βιβλίου εργασίας σε αρχείο
        try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
            workbook.write(fileOut);
        }

        // Κλείσιμο του βιβλίου εργασίας
        workbook.close();
    }
}