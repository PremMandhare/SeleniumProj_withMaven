package TestNgBasics;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

public class DataProviderTest {
	
	WebDriver d;
	String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	
  @Test(dataProvider = "dp")
  public void f(String fname, String mname, String lname) throws InterruptedException {
	  
	  d.findElement(By.xpath("//a[contains(.,'PIM')]")).click();
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//i[@class='oxd-icon bi-plus oxd-button-icon']")).click();
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//input[@name='firstName']")).sendKeys(fname);
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//input[@name='middleName']")).sendKeys(mname);
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lname);
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//button[contains(.,'Save')]")).click();
	  Thread.sleep(2000);
	  
	  d.close();
  }
  
  
  @BeforeMethod
  public void beforeMethod() throws InterruptedException {
	  
	d= new FirefoxDriver();
	d.get(url);
	Thread.sleep(2000);
	
	d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	Thread.sleep(2000);
	d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	Thread.sleep(2000);
	d.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(2000);
	
	
  }


  @DataProvider
  public Object[][] dp() {
    Object[][] obj= new Object[4][3];
                           //no of users //no of input
    //0th set
    obj[0][0]="abcd";
    obj[0][1]="mik";
    obj[0][2]="mojd";
    
    //1st set
    obj[1][0]="abcdddd";
    obj[1][1]="dhdk";
    obj[1][2]="bhaag";
    
    //2nd set
    obj[2][0]="flfk";
    obj[2][1]="mikdhd";
    obj[2][2]="mfjfjd";
    
    //3rd set
    obj[3][0]="afdgcd";
    obj[3][1]="eemik";
    obj[3][2]="msosojd";
    
    return obj;
  }
}