package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {
	WebDriver driver;
	
	//These are objects
	@FindBy(linkText="Edit your account information")
	private WebElement EdityourAccountInfo;
	
	//constructor of AccountPage
	public AccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	
	//Actions methods
	public boolean EdityourAccountInfoAssertion() {
	  boolean Displaystatus = EdityourAccountInfo.isDisplayed();
	return Displaystatus; //Use boolean if method is returning true or false value
	}

}
