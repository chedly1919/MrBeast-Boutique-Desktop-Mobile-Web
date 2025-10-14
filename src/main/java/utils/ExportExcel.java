package utils;


import javafx.scene.transform.Shear;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExportExcel {
    public static void exportToExcel(File file){
        XSSFWorkbook workbook=new XSSFWorkbook();
        Sheet sheet=workbook.createSheet("Abonnement");

        int row=0;
        Row headerRow=sheet.createRow(row++);
        Cell cell=headerRow.createCell(0, CellType.STRING);
        cell.setCellValue("Abonnement 1");
        cell=headerRow.createCell(1, CellType.STRING);
        cell.setCellValue("Abonnement 2");
        cell=headerRow.createCell(2, CellType.STRING);
        cell.setCellValue("Abonnement 3");
        Row nameRow=sheet.createRow(row++);
        Cell cell1=nameRow.createCell(0,CellType.STRING);
        cell1.setCellValue("Basique");
        cell1=nameRow.createCell(1,CellType.STRING);
        cell1.setCellValue("Premium");
        cell1=nameRow.createCell(2,CellType.STRING);
        cell1.setCellValue("VIP");
        Row prixRow=sheet.createRow(row++);
        Cell cell2=prixRow.createCell(0,CellType.NUMERIC);
        cell2.setCellValue(100);
        cell2=prixRow.createCell(1,CellType.NUMERIC);
        cell2.setCellValue(1000);
        cell2=prixRow.createCell(2,CellType.NUMERIC);
        cell2.setCellValue(3000);
        Row accesRow=sheet.createRow(row++);
        Cell cell3=accesRow.createCell(0,CellType.STRING);
        cell3.setCellValue("Accès limité à certains equipments et cours");
        cell3=accesRow.createCell(1,CellType.STRING);
        cell3.setCellValue("Accès illimité à tous les equipments et cours");
        cell3=accesRow.createCell(2,CellType.STRING);
        cell3.setCellValue("Accès illimité à tous les equipments et cours et accès VIP (sauna,piscine)");
        Row dureeRow=sheet.createRow(row++);
        Cell cell4=dureeRow.createCell(0,CellType.STRING);
        cell4.setCellValue("3 mois");
        cell4=dureeRow.createCell(1,CellType.STRING);
        cell4.setCellValue("6 mois");
        cell4=dureeRow.createCell(2,CellType.STRING);
        cell4.setCellValue("12 mois");
        FileOutputStream outputStream= null;
        try {
            outputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            workbook.write(outputStream);
            workbook.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
