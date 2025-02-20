package PracticeScript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class BrokrnlinksPractice {
    public static void main(String[] args) {
        // Set the path to your ChromeDriver

        // Initialize the WebDriver
        WebDriver driver = new ChromeDriver();

        // Open the webpage
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Find all links on the webpage
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // Iterate through the links and check their status
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            if (url != null && !url.isEmpty()) {
                try {
                    HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
                    connection.setRequestMethod("HEAD");
                    connection.connect();
                    int responseCode = connection.getResponseCode();
                    if (responseCode >= 400) {
                        System.out.println(url + " is broken.");
                    } else {
                        System.out.println(url + " is working.");
                    }
                } catch (IOException e) {
                    System.out.println(url + " is broken.");
                }
            } else {
                System.out.println("URL is either not configured for anchor tag or it is empty.");
            }
        }

        // Close the WebDriver
        driver.quit();
    }
}
