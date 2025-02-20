package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Baseclass;

public class SearchTest extends Baseclass {
	public SearchTest() {
		super();
	}
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		 driver = initializeBrowserAndURL(prop.getProperty("browserName"));
	}
	@AfterMethod
	public void Teardown() {
		driver.quit();
	}
	
	@Test(priority=1)
	public void searchwithValidProduct() {
		driver.findElement(By.xpath("//input[@class='form-control input-lg']")).sendKeys(prop.getProperty("validProduct"));
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		Assert.assertTrue(driver.findElement(By.linkText("HP LP3065")).isDisplayed());
		
	}
	@Test(priority=2)
	public void searchInvalidProduct() {
		
		driver.findElement(By.xpath("//input[@class='form-control input-lg']")).sendKeys(prop.getProperty("invalidProduct"));
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		String actualmsg = driver.findElement(By.xpath("//p[contains(text(),'There is no product that matches the search criter')]")).getText();
		Assert.assertEquals(actualmsg,prop.getProperty("NoProductTextInSearchResult"),"Msg not displayed");
		
	}
	@Test(priority=3,dependsOnMethods={"searchInvalidProduct"})
	public void searchwithoutproduct() {
		driver.findElement(By.xpath("//input[@class='form-control input-lg']")).sendKeys("");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		String actualmsg = driver.findElement(By.xpath("//p[contains(text(),'There is no product that matches the search criter')]")).getText();
		Assert.assertEquals(actualmsg,prop.getProperty("NoProductTextInSearchResults"),"Msg not displayed");
		
	}

}
