package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


public class ActionPractice {
	
	
	@Test
	public static void Actionclass() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 1000);");
		WebElement menu = driver.findElement(By.xpath("//button[@class='dropbtn']"));
		WebElement  submenu = driver.findElement(By.xpath("//a[contains(text(),'Mobiles')]"));
		Actions action = new Actions(driver);
		action.moveToElement(menu).click(submenu).build().perform();
		
		//driver.quit();
		
	}
	
}
