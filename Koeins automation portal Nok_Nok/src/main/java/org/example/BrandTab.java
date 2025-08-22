import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class BrandTab{
    public static void main(String[] args) {
        // Set up ChromeOptions
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        // Define the URL to check for internet connectivity
        String url = "https://www.google.com"; // Can be any reliable website

        try {
            driver.get(url);

            // Wait for the page to load (ensuring internet is connected)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.titleContains("Google"));

            System.out.println("Internet connectivity is successful.");
        } catch (Exception e) {
            System.out.println("Failed to access the internet. Please check your connection.");
        } finally {
            driver.quit();
        }
    }
}
