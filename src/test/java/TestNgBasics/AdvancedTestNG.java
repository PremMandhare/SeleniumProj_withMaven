package TestNgBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class AdvancedTestNG {
	
	WebDriver d;
	String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	
	@Test (priority = 1)
	public void Setup() throws Exception
	{
		d= new FirefoxDriver();
		d.get(url);
		Thread.sleep(2000);
	}
	
	@Test (priority = 2)
	public void LoginFormAutomate() throws Exception
	{

		  d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//button[@type='submit']")).click();
		  Thread.sleep(2000);
	}
	
	@Test (priority = 3, invocationCount = 4)
	public void AddEmp() throws Exception
	{
		 d.findElement(By.xpath("//a[contains(.,'PIM')]")).click();
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//i[@class='oxd-icon bi-plus oxd-button-icon']")).click();
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Raj");
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//input[@name='middleName']")).sendKeys("Ram");
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Mane");
		  Thread.sleep(2000);
		  d.findElement(By.xpath("//button[contains(.,'Save')]")).click();
		  Thread.sleep(2000);
		 
	}
	
	@Test (priority = 4,  enabled = false)
	public void MouseHover() throws Exception
	{
		
	}
}
