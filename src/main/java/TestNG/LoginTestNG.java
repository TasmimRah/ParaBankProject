package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pagefactory.MasterPageFactory;

public class LoginTestNG {
	MasterPageFactory mpf;
	@Test
	public void getLogin() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://parabank.parasoft.com/parabank/index.htm");
		mpf= new MasterPageFactory(driver);
		mpf.getUsername_login().sendKeys("Tasmim12");
		mpf.getPassword_login().sendKeys("12345");
		mpf.getLogin_btn_click().click();
		Assert.assertTrue(mpf.getLogout_btn().isDisplayed(), "login successful");
	}
}
