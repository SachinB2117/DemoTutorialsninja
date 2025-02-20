package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	
	//These are Objects
	@FindBy(xpath="//span[text()='My Account']" )
	private WebElement myAccountMenu;
	
	@FindBy(linkText="Login")
	private WebElement loginButtton;
	
	//constructor of Homepage
	public HomePage(WebDriver driver) {
		this.driver = driver;               
		PageFactory.initElements(driver, this);//this here is HomePage.class.To initialize the elements present in HomePage.
	}
	
	//Actions methods
	public void clickOnMyAccount() {
		myAccountMenu.click();
	}
	
	public void SelectLoginOption() {
		loginButtton.click();
	}

}
