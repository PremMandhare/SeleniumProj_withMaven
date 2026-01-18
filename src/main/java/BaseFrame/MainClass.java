package BaseFrame;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MainClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver d =new FirefoxDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(2000);
		
		POM p= new POM(d);
		
		p.username.sendKeys("Admin");
		Thread.sleep(2000);
		
		p.password.sendKeys("admin123");
		Thread.sleep(2000);
		
		p.loginbutton.click();
		Thread.sleep(2000);
		
		p.PIM.click();
		Thread.sleep(2000);
		
		p.add.click();
		Thread.sleep(2000);
		
		//Image upload
		File f=new File("C:\\Users\\Pream\\Downloads\\123.jpg");
		//file is predefined class form java.io package
		p.imageupload.sendKeys(f.getAbsolutePath());
		Thread.sleep(2000);

		
		p.firstname.sendKeys("raj");
		Thread.sleep(2000);
		
		p.middlename.sendKeys("ram");
		Thread.sleep(2000);
		
		p.lastname.sendKeys("mane");
		Thread.sleep(2000);
		
		p.save.click();
		Thread.sleep(2000);
		
		p.PIM2.click();
		Thread.sleep(2000);
		
		p.empname.sendKeys("raj ram mane");
		Thread.sleep(2000);
		
		p.search.click();
		Thread.sleep(2000);
		
		p.checkbox.click();
		Thread.sleep(2000);
		
		p.delete.click();
		Thread.sleep(2000);
		
		p.yesdelete.click();
		Thread.sleep(2000);
		
		p.muser.click();
		Thread.sleep(2000);
		
		p.logout.click();
		Thread.sleep(2000);
		
				

	}

}
