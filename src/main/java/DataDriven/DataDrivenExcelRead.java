package DataDriven;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class DataDrivenExcelRead {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver d=new FirefoxDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(12000);
		
		d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		
		
		FileInputStream f = new FileInputStream(new File("C:\\Users\\Pream\\Desktop\\Project\\Testing Project\\DataDriven.xlsx"));
		//FileInputStream is predefined class
		//from java.io package
		//it is used to read the data from excel file
		
		XSSFWorkbook w =new XSSFWorkbook(f);
		//XSSFWorkbook is predfined class from poi.apache package
		
		XSSFSheet sh= w.getSheetAt(0);
		//XSSFSheet is predfined class from poi.apache package
		
		XSSFCell c;
		//XSSFCell is predifined class from poi.apache package
		//Column is called cell
		
		//getLastRowNum  is predefined method of XSSFSheet
		//It is used to read the data until it get empty or null value
		
		for(int i=1; i<=sh.getLastRowNum(); i++)
		{
			d.findElement(By.xpath("//a[contains(.,'PIM')]")).click();
			Thread.sleep(2000);
			d.findElement(By.xpath("//button[contains(.,'Add')]")).click();
			Thread.sleep(2000);
			
			
			c=sh.getRow(i).getCell(0);
			//Row =1, column =0
			c.setCellType(CellType.STRING);
			System.out.println(c.getStringCellValue());
			//abcd
			d.findElement(By.xpath("//input[@name='firstName']")).sendKeys(c.getStringCellValue());
			Thread.sleep(2000);
		
			
			c=sh.getRow(i).getCell(1);
			//Row =1, column =1
			c.setCellType(CellType.STRING);
			System.out.println(c.getStringCellValue());
			//xyz
			d.findElement(By.xpath("//input[@name='middleName']")).sendKeys(c.getStringCellValue());
			Thread.sleep(2000);
			
			
			c=sh.getRow(i).getCell(2);
			//Row =1, column =2
			c.setCellType(CellType.STRING);
			System.out.println(c.getStringCellValue());
			//xyz
			d.findElement(By.xpath("//input[@name='lastName']")).sendKeys(c.getStringCellValue());
			Thread.sleep(2000);
			
			d.findElement(By.xpath("//button[contains(.,'Save')]")).click();
			Thread.sleep(2000);
			
			
		}
	}

}
