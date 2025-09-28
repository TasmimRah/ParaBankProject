package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pagefactory.MasterPageFactory;

public class RegisterTestNG {
	
	MasterPageFactory mpf;
	@Test
	public void getReg() {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://parabank.parasoft.com/parabank/index.htm");
	mpf = new MasterPageFactory(driver);
	mpf.getRegister_btn_homepage().click();
	mpf.getFirstName().sendKeys("Tasmim");
	mpf.getLastName().sendKeys("Rahman");
	mpf.getAddress().sendKeys("123 w park st");
	mpf.getCity().sendKeys("Deer park");
	mpf.getState().sendKeys("New York");
	mpf.getZipCode().sendKeys("123455");
	mpf.getPhoneNumber().sendKeys("123456789");
	mpf.getSSN().sendKeys("12345") ;
	mpf.getUsername_Register().sendKeys("Tasmim12");
	mpf.getPassword_Register().sendKeys("12345");
	mpf.getConfirm_Password().sendKeys("12345");
	mpf.getRegister().click();
	Assert.assertTrue(mpf.getHome_btn().isDisplayed(), "Regeister Successful");
	}

}
