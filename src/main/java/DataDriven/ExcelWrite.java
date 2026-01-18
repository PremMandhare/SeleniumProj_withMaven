package DataDriven;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ExcelWrite {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
        WebDriver d=new FirefoxDriver();
        d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        
     
		FileInputStream f = new FileInputStream(new File("C:\\Users\\Pream\\Desktop\\Project\\Testing Project\\demotesting.xlsx"));
		//FileInputStream is predefined class
		//from java.io package
		//it is used to read the data from excel file
		
		XSSFWorkbook w =new XSSFWorkbook(f);
		//XSSFWorkbook is predfined class from poi.apache package
		
		XSSFSheet sh= w.getSheetAt(0);
		//XSSFSheet is predfined class from poi.apache package
		
		XSSFCell cell;
		
		String data[]=new String[5];
		data[0]="Stauts";
		data[1]="Pass";
		data[2]="Fail";
		data[3]="Pass";
		data[4]="Fail";
		//           0<5
		for(int i=0; i<=sh.getLastRowNum(); i++)
		{
			//Username
			cell=sh.getRow(i).getCell(0);
			cell.setCellType(CellType.STRING);
			d.findElement(By.xpath("//input[@name='username']")).sendKeys(cell.getStringCellValue());
			Thread.sleep(2000);
			
			//Password
			cell=sh.getRow(i).getCell(0);
			cell.setCellType(CellType.STRING);
			d.findElement(By.xpath("//input[@name='password']")).sendKeys(cell.getStringCellValue());
			Thread.sleep(2000);
			
			//Login Button
			d.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(2000);
			
			
			//      row 0
			Row r=sh.getRow(i);// check row position
			
			if(r==null) // check if row value is null or empty
			{
				r=sh.createRow(i); // if it is null then  it will fill the data 
			}
			
			Cell c=r.createCell(3); // Giving Column position as 3
			//Column is called cell
			c.setCellValue(data[i]);// filling data at column 3 , row 0
			
			
		}
		
		FileOutputStream fo=new FileOutputStream("C:\\Users\\Pream\\Desktop\\Project\\Testing Project\\demotesting.xlsx");
		//FileOutputStream is predefined class from java.io package
		//it is used to write the data into excel file
	
		w.write(fo);//write data in workbook
		
	}

}
