package CrossBroswertesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CrossBroswerTestOnSingleProgram {
	
	WebDriver d;
	String url ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@Test (priority = 1)
	public void ChromeBrowserTest1() throws Exception {
		
		d=new ChromeDriver();
		d.get(url);
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		d.close();

   }
	
	@Test (priority = 2)
	public void FireFoxBroswerTest2() throws Exception {
		
		d=new FirefoxDriver();
		d.get(url);
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		d.close();
  }

	
	@Test (priority = 3)
	public void EdgeBroswerTest3() throws Exception {
		
		d=new EdgeDriver();
		d.get(url);
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		d.close();
  }
}