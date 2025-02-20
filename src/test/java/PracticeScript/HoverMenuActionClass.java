package PracticeScript;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HoverMenuActionClass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.webfx.com/"); 
		driver.manage().window().maximize();
		
		try {
			driver.findElement(By.xpath("//button[text()='✕']")).click();
			}
		catch(NoSuchElementException e) {
			System.out.println("No popup was found");
		}
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Actions action = new Actions(driver);
		WebElement firstElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'SEO & Lead Generation')]")));
		
	    action.moveToElement(firstElement).perform();
	    
	    WebElement secondElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Social Media Advertising']")));
	    secondElement.click();
	    
	    
	    driver.close();

	}

}
