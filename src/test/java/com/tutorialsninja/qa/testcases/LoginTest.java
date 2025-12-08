package com.tutorialsninja.qa.testcases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Baseclass;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class LoginTest extends Baseclass {
	public LoginTest() {
		super();
	}
	
	public WebDriver driver;

	@BeforeMethod
	public void setup() {
		
		 driver = initializeBrowserAndURL(prop.getProperty("browserName"));
		 HomePage homepage = new HomePage(driver);
		 homepage.clickOnMyAccount();
		 homepage.SelectLoginOption();
	}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
	
	@Test (priority = 1,dataProvider="ValidCredentialSupplier")
	public void LoginwithValidCredential(String email,String password){
		 //email & password Values are coming from Excel sheet
		LoginPage login = new LoginPage(driver);
		login.EnterEmailaddress(email);
		login.EnterPassword(password);
		login.ClickonLoginButton();
		AccountPage account = new AccountPage(driver);
		Assert.assertTrue(account.EdityourAccountInfoAssertion());
		System.out.println("The test was succesfull");
		 
		 	 
	}
	@DataProvider(name="ValidCredentialSupplier")
	public Object[][] SupplyTestData() throws IOException{
	Object[][] data = Utilities.getDataFromExcel("Login");
	return data;
	}
	
	
	@Test(priority = 2)
    public void loginwithInvalidCredentials() {
		LoginPage login = new LoginPage(driver);
		login.EnterEmailaddress("sachin"+Utilities.generateTimestamp()+"@mailinator.com");
		login.EnterPassword(prop.getProperty("InvalidPassword"));
		login.ClickonLoginButton();
		
		String actualwarningmsg = login.NomatchwarningofEmailandPassword();
		String expectedwarningmsg = prop.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualwarningmsg.contains(expectedwarningmsg),"Expected warning msg not displayed");
		 
		 
	}
	@Test(priority=3)
	public void loginwithInvalidEmial() {
		LoginPage login = new LoginPage(driver);
		login.EnterEmailaddress("sachin"+Utilities.generateTimestamp()+"@mailinator.com");
		login.EnterPassword(prop.getProperty("Password"));
		login.ClickonLoginButton();
		
		String actualwarningmsg = login.NomatchwarningofEmailandPassword();
		String expectedwarningmsg = prop.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualwarningmsg.contains(expectedwarningmsg),"Expected warning msg not displayed");
		 
		 
	}
	@Test(priority=4)
	public void loginwithInvalidPassword() {
		LoginPage login = new LoginPage(driver);
		login.EnterEmailaddress(prop.getProperty("ValidEmail"));
		login.EnterPassword(prop.getProperty("InvalidPassword"));
		login.ClickonLoginButton();
		
		String actualwarningmsg = login.NomatchwarningofEmailandPassword();
		String expectedwarningmsg = prop.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualwarningmsg.contains(expectedwarningmsg),"Expected warning msg not displayed");
		 
	}
	@Test(priority=5)
	public void loginwithoutCredentials() {
		LoginPage login = new LoginPage(driver);
		login.ClickonLoginButton();
		
		String actualwarningmsg = login.NomatchwarningofEmailandPassword();
		String expectedwarningmsg = prop.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualwarningmsg.contains(expectedwarningmsg),"Expected warning msg not displayed");
		 
		 
	}
	
	
	

}
