package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Baseclass;
import com.tutorialsninja.qa.utils.Utilities;

public class RegisterTest extends Baseclass {
	public RegisterTest() {
		super();
	}
	public WebDriver driver;
	
	@AfterMethod
	public void Teardown() {
		driver.quit();
	}
	@BeforeMethod
	public void setup() {
		
		driver = initializeBrowserAndURL(prop.getProperty("browserName"));
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();
	}
	
	
	@Test(priority=1)
	public void RegisterwithMandatoryfields() {
		driver.findElement(By.id("input-firstname")).sendKeys(prop.getProperty("FirstName"));
		driver.findElement(By.id("input-lastname")).sendKeys(prop.getProperty("LastName"));
		driver.findElement(By.id("input-email")).sendKeys("Sachin"+Utilities.generateTimestamp()+"@mailianator.com");
		driver.findElement(By.id("input-telephone")).sendKeys(prop.getProperty("telephoneNumber"));
		driver.findElement(By.id("input-password")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.id("input-confirm")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String actualText = driver.findElement(By.xpath("//div[@id='content']/h1")).getText();
		Assert.assertEquals(actualText,prop.getProperty("accountSuccessfullyCreatedHeading"),"Account is not created");
		
	}
	@Test(priority=2)
	public void RegisterwithallFields() {
		driver.findElement(By.id("input-firstname")).sendKeys(prop.getProperty("FirstName"));
		driver.findElement(By.id("input-lastname")).sendKeys(prop.getProperty("LastName"));
		driver.findElement(By.id("input-email")).sendKeys("Sachin"+Utilities.generateTimestamp()+"@mailianator.com");
		driver.findElement(By.id("input-telephone")).sendKeys(prop.getProperty("telephoneNumber"));
		driver.findElement(By.id("input-password")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.id("input-confirm")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//input[@name='newsletter'][@value='1']")).click();
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String actualText = driver.findElement(By.xpath("//div[@id='content']/h1")).getText();
		Assert.assertEquals(actualText,prop.getProperty("accountSuccessfullyCreatedHeading"),"Account is not created");
		
	}
	
	@Test(priority=3)
	public void RegisterwithExistingEmail() {
		driver.findElement(By.id("input-firstname")).sendKeys(prop.getProperty("FirstName"));
		driver.findElement(By.id("input-lastname")).sendKeys(prop.getProperty("LastName"));
		driver.findElement(By.id("input-email")).sendKeys(prop.getProperty("ValidEmail"));
		driver.findElement(By.id("input-telephone")).sendKeys(prop.getProperty("telephoneNumber"));
		driver.findElement(By.id("input-password")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.id("input-confirm")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//input[@name='newsletter'][@value='1']")).click();
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String actualText = driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		System.out.println(actualText);
	    Assert.assertEquals(actualText,prop.getProperty("duplicateEmailWarning"),"Warning message not displayed");
	}
	
	@Test(priority=4)
	public void RegisterwithoutDetails() {
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String actualpriacywarning = driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		System.out.println(actualpriacywarning);
	    Assert.assertEquals(actualpriacywarning,prop.getProperty("privacyPolicyWarning"),"Warning message not displayed");
	    
	    String FirstnameWarning = driver.findElement(By.xpath("//input[@id='input-firstname']/following-sibling::div")).getText();
	    Assert.assertTrue(FirstnameWarning.contains(prop.getProperty("firstNameWarning")),"Firstname text never displayed");
	    
	    String LastNameWarning = driver.findElement(By.xpath("//input[@id='input-lastname']/following-sibling::div")).getText();
	    Assert.assertEquals(LastNameWarning,prop.getProperty("lastNameWarning"),"Lastname message not displayed");
	    
	    String EmailWarning = driver.findElement(By.xpath("//input[@id='input-email']/following-sibling::div")).getText();
	    Assert.assertEquals(EmailWarning,prop.getProperty("emailWarning"),"Warning message not displayed");
	    
	    String TelephoneWarning = driver.findElement(By.xpath("//input[@id='input-telephone']/following-sibling::div")).getText();
	    Assert.assertEquals(TelephoneWarning,prop.getProperty("telephoneWarning"),"Warning message not displayed");
		
	    String PasswordWarning = driver.findElement(By.xpath("//input[@id='input-password']/following-sibling::div")).getText();
	    Assert.assertEquals(PasswordWarning,prop.getProperty("passwordWarning"),"Warning message not displayed");
	    
	}
			
		

}
