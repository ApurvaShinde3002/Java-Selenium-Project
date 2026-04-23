//package Selenium;
//
//import java.io.File;
//import java.io.FileInputStream;
//
//import org.apache.poi.ss.usermodel.CellType;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//
//
//public class readfileprac {
//	File file = new File("D:\\Apurva shinde\\Nettech notes testing\\Seleumin testing\\Practice read excel file\\File1 prac.xlsx");
//
//    // read the excel file
//    FileInputStream io = new FileInputStream(file);
//
//    // fetch the workbook
//    XSSFWorkbook wb = new XSSFWorkbook(io);
//
//    // fetch the sheet
//    XSSFSheet sheet = wb.getSheet("demo");
//
//    // get total rows
//    int totalRows = sheet.getLastRowNum();
//
//    // Outer loop → rows
//    for (int i = 0; i <= totalRows; i++) {
//
//        XSSFRow row = sheet.getRow(i);
//
//        int totalCols = row.getLastCellNum();
//
//        // Inner loop → columns
//        for (int j = 0; j < totalCols; j++) {
//
//            XSSFCell cell = row.getCell(j);
//
//            if (cell.getCellType() == CellType.STRING) {
//                System.out.print(cell.getStringCellValue());
//            } 
//            else if (cell.getCellType() == CellType.NUMERIC) {
//                System.out.print((int) cell.getNumericCellValue());
//            }
//
//            if (j < totalCols - 1) {
//                System.out.print("||");
//            }
//        }
//
//        System.out.println(); // next row
//    }
//
//    wb.close();
//    io.close();
//	}
//
//
//}
