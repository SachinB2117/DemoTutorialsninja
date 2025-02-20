package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	//These are objects
	@FindBy(id="input-email")
	private WebElement emiailaddressfield;//Private makes the WebElement available for this class only 
	
	@FindBy(id="input-password")
	private WebElement passwordfield;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement loginbutton;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement EmialORPasswordWarning;
	
	//constructor of LoginPage. It does not have return type
	public LoginPage(WebDriver driver) {
		this.driver=driver;                
		PageFactory.initElements(driver,this);//this here is HomePage.class.To initialize the elements present in HomePage.
	}
	
	//Actions methods
	public void EnterEmailaddress(String emailText) {
		emiailaddressfield.sendKeys(emailText);
	}
	public void EnterPassword(String PasswordText) {
		passwordfield.sendKeys(PasswordText);
	}
	public void ClickonLoginButton() {
		loginbutton.click();;
	}
	public String NomatchwarningofEmailandPassword() {
		String WarningText = EmialORPasswordWarning.getText();
		return WarningText;
	}
	

}
