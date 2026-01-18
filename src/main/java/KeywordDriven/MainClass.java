package KeywordDriven;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class MainClass {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		FileInputStream f=new FileInputStream(new File("C:\\Users\\Pream\\Desktop\\Project\\Testing Project\\keyword 2.xlsx"));
        // FileInputStream is predefined class fromm java.io paackge
		// it is used to read data from file
		
		XSSFWorkbook w=new XSSFWorkbook(f);
		
		XSSFSheet sh=w.getSheetAt(0);
		
		for (int i=1; i <= sh.getLastRowNum(); i++)
		{
			//Row
			XSSFRow row = sh.getRow(i); // Row 1
			if (row == null) continue;
			
			//Column
			XSSFCell c;
			
			c=row.getCell(1); //Column 1
			if (c == null) continue;
			String keyword = c.getStringCellValue().trim();
			
			c = row.getCell(2); //Column 2
			String locatorType = c != null ? c.getStringCellValue().trim() : "";
			
			//!= is not equal to
			//== is equal to
			//getStringCellValue() is predefined method of XSSFCell class
			// it is used to read  exact single data from excel sheet
			
			c= row.getCell(3); //Column 3
			String locatorValue = c != null ? c.getStringCellValue().trim() : "";
			
			c = row.getCell(4); //Column 4
			String testdata = c != null ? c.getStringCellValue().trim() :"";
			
			System.out.println(keyword + " | "+ locatorType + " | " + locatorValue + " | " + testdata);
			
			switch (keyword)
			{
			case "openBrowser" -> ActionKeyword.openBrowser(testdata);
			case "navigate" -> ActionKeyword.navigate(testdata);
			case "enterText" -> ActionKeyword.enterText(locatorType, locatorValue, testdata);
			case "clickOn" ->  ActionKeyword.clickOn(locatorType, locatorValue);
			default -> System.out.println("Unknown keyword: " + keyword); 
			}	
			
			
		}
		
		
	}

}
