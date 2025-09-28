package com.pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MasterPageFactory {
	
	
	public MasterPageFactory(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//*[text()='Register']")
	private WebElement Register_btn_homepage;

	
	@FindBy(xpath="//*[@name='customer.firstName']")
	private WebElement FirstName;
	
	@FindBy(xpath="//*[@name='customer.lastName']")
	private WebElement LastName;
	
	@FindBy(xpath="//*[@name='customer.address.street']")
	private WebElement Address;
	
	@FindBy(xpath="//*[@name='customer.address.city']")
	private WebElement City;
	
	@FindBy(xpath="//*[@name='customer.address.state']")
	private WebElement State;
	
	@FindBy(xpath="//*[@name='customer.address.zipCode']")
	private WebElement ZipCode;
	
	@FindBy(xpath="//*[@name='customer.phoneNumber']")
	private WebElement PhoneNumber;
	
	@FindBy(xpath="//*[@name='customer.ssn']")
	private WebElement SSN;
	
	@FindBy(xpath="//*[@name='customer.username']")
	private WebElement Username_Register;
	
	@FindBy(xpath="//*[@name='customer.password']")
	private WebElement Password_Register;
	
	@FindBy(xpath="//*[@name='repeatedPassword']")
	private WebElement Confirm_Password;
	
	@FindBy(xpath="//*[@value='Register']")
	private WebElement Register;
	
	public WebElement getLogout_btn() {
		return logout_btn;
	}
	@FindBy(xpath="//*[@name='username']")
	private WebElement Username_login;
	
	@FindBy(xpath="//*[@name='password']")
	private WebElement Password_login;
	
	@FindBy(xpath="//*[@value='Log In']")
	private WebElement login_btn_click;
	
	
	@FindBy(xpath="//*[text()='Log Out']")
	private WebElement logout_btn;
	
	
	
	public WebElement getLogin_btn_click() {
		return login_btn_click;
	}
	@FindBy(xpath="//*[text()='home']")
	private WebElement Home_btn;
	
	

	public WebElement getHome_btn() {
		return Home_btn;
	}

	public WebElement getRegister_btn_homepage() {
		return Register_btn_homepage;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getLastName() {
		return LastName;
	}

	public WebElement getAddress() {
		return Address;
	}

	public WebElement getCity() {
		return City;
	}

	public WebElement getState() {
		return State;
	}

	public WebElement getZipCode() {
		return ZipCode;
	}

	public WebElement getPhoneNumber() {
		return PhoneNumber;
	}

	public WebElement getSSN() {
		return SSN;
	}

	public WebElement getUsername_Register() {
		return Username_Register;
	}

	public WebElement getPassword_Register() {
		return Password_Register;
	}

	public WebElement getConfirm_Password() {
		return Confirm_Password;
	}

	public WebElement getRegister() {
		return Register;
	}

	public WebElement getUsername_login() {
		return Username_login;
	}

	public WebElement getPassword_login() {
		return Password_login;
	}
	
	
	
	

}
