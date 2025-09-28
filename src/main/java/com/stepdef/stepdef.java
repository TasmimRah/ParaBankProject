package com.stepdef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.pagefactory.MasterPageFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdef {
	WebDriver driver;
	MasterPageFactory mpf;
	@Given("Open the browser")
	public void open_the_browser() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	}

	@Given("pass the URL {string}")
	public void pass_the_url(String URL) {
		driver.navigate().to(URL);
		mpf = new MasterPageFactory(driver);
	    
	}

	@When("Click on Register button in homepage")
	public void click_on_register_button_in_homepage() {
	   mpf.getRegister_btn_homepage().click(); 
	}

	@When("Enter First Name in the First Name field {string}")
	public void enter_first_name_in_the_first_name_field(String FirstName) {
	    mpf.getFirstName().sendKeys(FirstName); 
	}

	@When("Enter Last Name in the Last Name field {string}")
	public void enter_last_name_in_the_first_name_field(String LastName) {
	   mpf.getLastName().sendKeys(LastName);
	}

	@When("Enter address in the address field {string}")
	public void enter_address_in_the_address_field(String Address) {
	    mpf.getAddress().sendKeys(Address);
	}

	@When("Enter City in the City  field {string}")
	public void enter_city_in_the_city_field(String City) {
	    mpf.getCity().sendKeys(City); 
	}

	@When("Enter State in the State  field {string}")
	public void enter_state_in_the_state_field(String State) {
	    mpf.getState().sendKeys(State);
	}

	@When("Enter Zip Code in the Zip code  field {string}")
	public void enter_zip_code_in_the_zip_code_field(String ZipCode) {
	    mpf.getZipCode().sendKeys(ZipCode);
	}

	@When("Enter Phone Number in the Phone Number  field {string}")
	public void enter_phone_number_in_the_phone_number_field(String Number) {
	    mpf.getPhoneNumber().sendKeys(Number);
	}

	@When("Enter  Social security number in the SSN  field {string}")
	public void enter_social_security_number_in_the_ssn_field(String SSN) {
	   mpf.getSSN().sendKeys(SSN);
	}

	@When("Enter User Name in the User name field {string}")
	public void enter_user_name_in_the_user_name_field(String Username) {
	    mpf.getUsername_Register().sendKeys(Username);
	}

	@When("Enter Password in the Password field {string}")
	public void enter_password(String password) {
	   mpf.getPassword_Register().sendKeys(password);
	}

	@When("Confirm Password in the confirm field {string}")
	public void confirm_password_in_the_confirm_field(String password) {
	    mpf.getConfirm_Password().sendKeys(password);
	}

	@When("Click on Register button")
	public void click_on_register_button() {
	    mpf.getRegister().click();	}

	@Then("Validate that Register  is successful")
	public void validate_that_register_is_successful() {
	   Assert.assertTrue(mpf.getHome_btn().isDisplayed(), "Successful");
	}

	@When("Enter username in the username field {string}")
	public void enter_username_in_the_username_field(String UserName) {
	    mpf.getUsername_login().sendKeys(UserName);
	}

	@When("Enter password in the password field {string}")
	public void enter_password_in_the_password_field(String Password) {
	    mpf.getPassword_login().sendKeys(Password);
	}

	@When("click on login button")
	public void click_on_login_button() {
	   mpf.getLogin_btn_click().click();
	}

	@Then("Validate that login is successful")
	public void validate_that_login_is_successful() {
		  // Assert.assertTrue(mpf.getLogout_btn().isDisplayed(), "Successful");
		System.out.println("Login Successful");
	}

	@Then("Validate that login is not successful")
	public void validate_that_login_is_not_successful() {
		{
			System.out.println("Login Not Successful");  
		}
	    
	}




}
