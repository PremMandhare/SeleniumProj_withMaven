package DataDriven;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriteWithTryAndCatch {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		

		FileInputStream f = new FileInputStream(new File("C:\\Users\\Pream\\Desktop\\Project\\Testing Project\\demotesting.xlsx"));
		//FileInputStream is predefined class
		//from java.io package
		//it is used to read the data from excel file
		
		XSSFWorkbook w =new XSSFWorkbook(f);
		//XSSFWorkbook is predfined class from poi.apache package
		
		XSSFSheet sh= w.getSheetAt(0);
		//XSSFSheet is predfined class from poi.apache package
		
		XSSFCell cell;
		
		for(int i=1; i<=sh.getLastRowNum(); i++)
		{
            			
		}

	}

}
