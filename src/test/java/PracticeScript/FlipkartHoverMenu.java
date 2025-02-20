package PracticeScript;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class FlipkartHoverMenu {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		try {
			driver.findElement(By.xpath("span[role='button']")).click();
		}
		catch(NoSuchElementException e) {
			System.out.println("No login pop appear");	
		}
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Actions act = new Actions(driver);
		
		WebElement electronicsMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Electronics']")));
		act.moveToElement(electronicsMenu).perform();
		
		WebElement LaptopMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Laptop and Desktop']")));
		act.moveToElement(LaptopMenu).perform();
		
		WebElement GamingLaptop = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='_3490ry'][normalize-space()='Gaming Laptops']")));
	     GamingLaptop.click();
	    
	    driver.quit();
		

	}

}
