package KeywordDriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ActionKeyword {
	
	public static WebDriver d;

	
	public static void openBrowser(String browser)
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
			d=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox"))
		{
			d=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Edge"))
		{
			d=new EdgeDriver();
		}
		
	}
	
	
	/*Advanced if else (Single)
	 a<10 ? true statement : false statement
	*/
	
	
	public static void navigate(String url) throws InterruptedException
	{
		d.get(url);
		Thread.sleep(2000);
		
	}
	
	
	//id,class,xpath- type
		//value:-
		
	public static By getLocator(String type, String Value) throws Exception
	{
			return switch(type.toLowerCase())
					{
			case "id" -> By.id(Value);
			case "classnaame" -> By.className(Value);
			case "name" -> By.name(Value);
			case "xpath" -> By.xpath(Value);
			case "css" -> By.cssSelector(Value);
			default -> throw new Exception("Locator Type is wrong"+type);
					};
	}
		
		
	public static void enterText(String locatorType, String locatorValue, String text) throws Exception
	{
		d.findElement(getLocator(locatorType, locatorValue)).sendKeys(text);
	}
	
	public static void clickOn(String locatorType, String locatorVlue) throws Exception
	{
		d.findElement(getLocator(locatorType, locatorVlue)).click();
	}

}
