package Bdd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignupFormTest {
	
	WebDriver d;
	String url="https://www.facebook.com/r.php?entry_point=login";
	
	
	@Given("user is on sign up page of facebook")
	public void user_is_on_sign_up_page_of_facebook() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d=new ChromeDriver();
	    d.get(url);
		Thread.sleep(2000);
  
	}

	@When("^user will enter (.*) in firstname field$")
	public void user_will_enter_abcd_in_firstname_field(String fname) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		   d.findElement(By.xpath("//input[@name='firstname']")).sendKeys(fname);
		    Thread.sleep(2000);

	}

	@And("^user will enter (.*) in surname field$")
	public void user_will_enter_xyz_in_surname_field(String lname) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		 d.findElement(By.xpath("//input[@name='lastname']")).sendKeys(lname);
		   Thread.sleep(2000);

	}

	@When("^user will select (.*),(.*),(.*) DOB field")
	public void user_will_select_feb_dob_field(String day,String month,String year) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		
		new Select(d.findElement(By.xpath("//select[@title='Day']"))).selectByVisibleText(day);
		Thread.sleep(2000);
	    new Select(d.findElement(By.xpath("//select[@title='Month']"))).selectByVisibleText(month);
	    Thread.sleep(2000);
	    new Select(d.findElement(By.xpath("//select[@title='Year']"))).selectByVisibleText(year);
	   Thread.sleep(2000);

	}

	@And("^user will click on (.*) field$")
	public void user_will_click_on_male_field(String gender) {
	    // Write code here that turns the phrase above into concrete actions
	   
		
		if(gender.equalsIgnoreCase("Male"))
		{
			d.findElement(By.xpath("//input[@value='2']")).click();
		}
		else if(gender.equalsIgnoreCase("Female"))
		{
			d.findElement(By.xpath("//input[@value='1']")).click();
		}
		else if(gender.equalsIgnoreCase("Custom"))
		{
			d.findElement(By.xpath("//input[@value='-1']")).click();
		}
		
		
	}

	@When("^user will enter (.*) or email in mobile number or email address field$")
	public void user_will_enter_or_email_in_mobile_number_or_email_address_field(String mobno) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		 d.findElement(By.xpath("//input[@aria-label='Mobile number or email address']")).sendKeys(mobno);
		    Thread.sleep(2000);

	}

	@And("^user will enter (.*) in new password field$")
	public void user_will_enter_abcd_in_new_password_field(String password) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@aria-label='New password']")).sendKeys(password);
		Thread.sleep(2000);

	}

	@Then("user will click on signup button")
	public void user_will_click_on_signup_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		   d.findElement(By.xpath("//button[contains(@name,'websubmit')]")).click();
		    Thread.sleep(2000);
	//	    d.navigate().to(url);
		    
  
	}

	


}
