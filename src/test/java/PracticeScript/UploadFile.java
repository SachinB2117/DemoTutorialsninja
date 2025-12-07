package PracticeScript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        
        driver.get("https://the-internet.herokuapp.com/upload"); // Change to your target URL
        Thread.sleep(3000);
        // Locate file upload input field
        WebElement uploadElement = driver.findElement(By.id("file-upload"));

        // Provide absolute file path
        uploadElement.sendKeys("C:\\Users\\Sachin Baviskar\\Downloads\\7.png");

        // Optionally, submit the form if required
        driver.findElement(By.id("file-submit")).click();

        // Close browser
        //driver.quit();
    }
}
