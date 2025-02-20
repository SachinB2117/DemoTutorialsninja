package PracticeScript;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;

public class DoubleClickActionclass {
    public static void main(String[] args) throws InterruptedException {
        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open the jQuery double-click demo page
        driver.get("https://api.jquery.com/dblclick/");
        
        Thread.sleep(3000);

        // Switch to iframe (if any)
        driver.switchTo().frame(0); // Adjust based on the page
        
        Thread.sleep(3000);

        // Locate the box that changes color on double-click
        WebElement box = driver.findElement(By.cssSelector("div"));
        
        Thread.sleep(3000);

        // Create Actions instance
        Actions actions = new Actions(driver);

        // Perform double-click action
        actions.doubleClick(box).perform();
        
        Thread.sleep(3000);

        // Print confirmation
        System.out.println("Double-click action performed successfully!");

        // Close browser
       driver.quit();
    }
}
