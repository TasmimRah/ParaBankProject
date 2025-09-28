package com.generic;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.pagefactory.MasterPageFactory;

public class LoginParaBank {
	MasterPageFactory mpf;
	public void getLogin() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://parabank.parasoft.com/parabank/index.htm");
		mpf= new MasterPageFactory(driver);
		mpf.getUsername_login().sendKeys("Tasmim12");
		mpf.getPassword_login().sendKeys("12345");
		mpf.getLogin_btn_click().click();
		if(mpf.getLogout_btn().isDisplayed()) {
			System.out.println("Login successful"); 
		}else {
			System.out.println("Login failed"); 
		}
	
		
		//Assert.assertTrue(mpf.getLogout_btn().isDisplayed(), "login successful");
	}
	
	public static void main(String[] args) {
		LoginParaBank obj = new LoginParaBank();
		obj.getLogin();
	}

}
