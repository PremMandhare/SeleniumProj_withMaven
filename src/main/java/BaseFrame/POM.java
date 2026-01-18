package BaseFrame;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM {
	
	// PAGE OBJECT MODEL (POM) IS BASE FRAMEWORK
	// IT IS USED TO STORE XPATH IN ONE CLASS AND THEN CALL ALL THAT XPATH IN OTHER CLASS
	
	private WebDriver d;
	
	//Paramterized constructor
	POM(WebDriver d)
	{
	this.d=d;
	PageFactory.initElements(d, this);
	}
	
	//@findby is predefined annotation form org.openqa.selenium package
	//it is used to store xpath in the obj of webelement.
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;
	
	@FindBy(xpath = "//input[@type='password']")
	WebElement password;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement loginbutton;
	
	@FindBy(xpath = "//a[contains(.,'PIM')]")
	WebElement PIM;
	
	@FindBy(xpath = "//button[contains(.,'Add')]")
	WebElement add;
	
	//image upload
	@FindBy(css="input[type='file']")
	WebElement imageupload;
	
	@FindBy(xpath = "//input[@name='firstName']")
	WebElement firstname;
	
	@FindBy(xpath = "//input[@name='middleName']")
	WebElement middlename;
	
	@FindBy(xpath = "//input[@name='lastName']")
	WebElement lastname;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement save;
	
	@FindBy(xpath = "//a[contains(.,'PIM')]")
	WebElement PIM2;
	
	@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
	WebElement empname;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement search;
	
	@FindBy(xpath = "(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[1]")
	WebElement checkbox;
	
	@FindBy(xpath = "//button[contains(.,'Delete Selected')]")
	WebElement delete;
	
	@FindBy(xpath = "//button[contains(.,'Yes, Delete')]")
	WebElement yesdelete;
	
	@FindBy(xpath = "//span[contains(.,'manda user')]")
	WebElement muser;
	
	@FindBy(xpath = "//a[contains(.,'Logout')]")
	WebElement logout;
	
	
	
	
}
