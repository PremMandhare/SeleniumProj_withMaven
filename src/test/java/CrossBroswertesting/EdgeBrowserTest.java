package CrossBroswertesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class EdgeBrowserTest {
	
	WebDriver d;
	String url ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@Test
	public void CrossBrowser1() throws Exception {
		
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
