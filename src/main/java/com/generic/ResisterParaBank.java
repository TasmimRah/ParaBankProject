package com.generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.pagefactory.MasterPageFactory;

public class ResisterParaBank {
	MasterPageFactory mpf;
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
	
	if(mpf.getHome_btn().isDisplayed()) {
		System.out.println("Register successful"); 
	}else {
		System.out.println("Register failed"); 
	}

	
	//Assert.assertTrue(mpf.getHome_btn().isDisplayed(), "Regeister Successful");
	}
	public static void main(String[] args) {
		ResisterParaBank obj = new ResisterParaBank();
		obj.getReg();
	} 

}
