package TestNgBasics;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.ExecutionException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class ClassicTestNG {
	
	/* 
	 * TestNG is a base framework
	 * NG - Next Generation
	 * TestNG dose not have java main method
	 * TestNG has its own main method
	 * 
	 * @Test
	 * Public void test1()
	 * {
	 * 
	 * }
	 * 
	 * Annotations are the term used to control
	 * flow of execution of the method
	 * Annotations has its dependency with methods
	 * Annotations are always  written above the method
	 * 
	 * TestNG are of 2 types:-
	 * 1. Classic TestNG
	 * 2. Advanced TestNG
	 * 
	 * TestNG is used for Cross broswer testing
	 * TestNG is also used for testing different scenarios parallel
	 * TestNG is used for testing single login form with multiple inputs
	 * TestNG is also used for SEO Testing (IMP)
	 * 
	 */
	
	WebDriver d;
	String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	
  @Test
  public void f() {
	  System.out.println("Main Method");
  }
  @BeforeMethod
  public void AddEmp_InPIMPanel() throws Exception {
	  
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
	  
	  //gender field automate code
	  //new select(d.findelement(by.xpath(""))).selectbyvisiletext("male");
	 
	
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("After Method");
  }

  @BeforeClass
  public void MouserHover_On_Every_MenuItems() {
	  
	  Actions a=new Actions(d); 
	  // it is used for mouse hover.
	  //a.moveToElement(d.findElement(By.xpath(""))).perform();
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("After Class Method");
  }

  @BeforeTest
  public void LoginFormAutomate() throws Exception {
	  
	  d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	  Thread.sleep(2000);
	  d.findElement(By.xpath("//button[@type='submit']")).click();
	  Thread.sleep(2000);
	  
	 // d.navigate().refresh();
	 // it is used for refreshing the page.
	  
	 //d.navigate().back();
	 // it is used for go to previous page.
	  
	 //d.navigate().forward();
	 // it is used to go to next page.
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("After Test Method");
  }

  @BeforeSuite
  public void Setup() throws Exception{
	
	d=new ChromeDriver();
	d.get(url);
	Thread.sleep(2000);
	
	//d.manage().window().maximize();
	//d.manage().window().fullscreen();
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("After Suite Method");
  }

}
