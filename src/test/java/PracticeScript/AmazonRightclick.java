package PracticeScript;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonRightclick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.webfx.com/");
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions act = new Actions(driver);
		WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[normalize-space()='Get a Proposal'])[2]")));
		act.contextClick(button).build().perform();
		Thread.sleep(2000);
//		String newTabScript = "window.open(arguments[1].href, '_blank');";
//        ((JavascriptExecutor) driver).executeScript(newTabScript, button);
		String newWindowScript = "window.open(arguments[0].href, '_blank', 'width=800,height=600');";
        ((JavascriptExecutor) driver).executeScript(newWindowScript, button);
        
        driver.quit();

		
		
	}

}
