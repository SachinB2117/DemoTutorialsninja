package PracticeScript;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartHoverPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");

        // Close login pop-up if it appears
        try {
            driver.findElement(By.xpath("//button[text()='✕']")).click();
        } catch (NoSuchElementException e) {
            System.out.println("Login popup not found");
        }
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Create an Actions instance
        Actions actions = new Actions(driver);

        // Hover over "Home & Furniture"
        WebElement homeFurniture = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Home & Furniture']")));
        actions.moveToElement(homeFurniture).perform();


        // Hover over "Home Furnishings"
        WebElement homeFurnishings = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Home Furnishings']")));
        actions.moveToElement(homeFurnishings).perform();

        // Click on "Blankets"
        WebElement blankets = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Blankets']")));
        blankets.click();

        System.out.println("Navigated to Blankets page");

        driver.quit();
    }
}
