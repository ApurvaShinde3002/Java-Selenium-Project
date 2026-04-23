package Selenium;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//fetch the file
		File file=new File("D:\\Apurva shinde\\Nettech notes testing\\Seleumin testing\\Practice read excel file\\File1 prac.xlsx");
		
		//read the excel file
		FileInputStream io = new FileInputStream(file);
		
		// fetch the workbook
		XSSFWorkbook wb=new XSSFWorkbook(io);
		
		// fetch the sheet
		XSSFSheet sheet=wb.getSheet("demo");
		//XSSFSheet sheet=wb.getSheetAt(0);
		
		//Row 0 cell 0
		XSSFRow row0=sheet.getRow(0);
		XSSFCell cell00=row0.getCell(0);
		String id=cell00.getStringCellValue();
	//	System.out.println(id);
		
		//Row 0 cell 1
		XSSFCell cell01=row0.getCell(1);	
		String name=cell01.getStringCellValue();
	//	System.out.println(name);
		
		//Row 0 cell 2
		XSSFCell cell02=row0.getCell(2);
		String city=cell02.getStringCellValue();
		
		System.out.println(id+"||"+name+"||"+city);
		
		//Row 1 cell 0
		XSSFRow row1=sheet.getRow(1);
		XSSFCell cell10=row1.getCell(0);
	    double id1=cell10.getNumericCellValue();
	   // System.out.println(id1);
	    
	    //Row 1 cell 1
	    XSSFCell cell11=row1.getCell(1);	
		String name1=cell11.getStringCellValue();
	  //System.out.println(name);
		
		//Row 1 cell 2
		XSSFCell cell12=row1.getCell(2);
		String city1=cell12.getStringCellValue();
		System.out.println(id1+"||"+name1+"||"+city1);
		
		//Row 2 cell 0
		XSSFRow row2 = sheet.getRow(2);
		XSSFCell cell20 = row2.getCell(0);
		double id2 = cell20.getNumericCellValue();

		//Row 2 cell 1
		XSSFCell cell21 = row2.getCell(1);
		String name2 = cell21.getStringCellValue();

		//Row 2 cell 2
		XSSFCell cell22 = row2.getCell(2);
		String city2 = cell22.getStringCellValue();

		System.out.println(id2 + "||" + name2 + "||" + city2);


		//Row 3 cell 0
		XSSFRow row3 = sheet.getRow(3);
		XSSFCell cell30 = row3.getCell(0);
		double id3 = cell30.getNumericCellValue();

		//Row 3 cell 1
		XSSFCell cell31 = row3.getCell(1);
		String name3 = cell31.getStringCellValue();

		//Row 3 cell 2
		XSSFCell cell32 = row3.getCell(2);
		String city3 = cell32.getStringCellValue();

		System.out.println(id3 + "||" + name3 + "||" + city3);

		
		
				
				
	    
	    
	    
		
		
		
		
		
		

	}

}
