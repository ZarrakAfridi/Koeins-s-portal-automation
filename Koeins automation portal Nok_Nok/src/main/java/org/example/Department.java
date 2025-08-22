package org.example;

import Utilities.screnshoots;
import com.sun.management.OperatingSystemMXBean;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.management.ManagementFactory;
import java.time.Duration;
import java.util.List;

public class Department {

    public WebDriver driver = null;

    @BeforeClass
    public void Start() {
        ChromeOptions co = new ChromeOptions();
        co.addArguments("--remote-allow-origins=*");
        co.addArguments("--start-maximized");
        driver = new ChromeDriver(co);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait with 10 seconds timeout
        co.addArguments("--start-maximized");
    }

    @Test(priority = 1)
    public void LoginPortal() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait with 10 seconds timeout
        long start = System.currentTimeMillis();

        driver.get("https://noknokportal.koeinbeta.com/auth/sign-in/");

        long finish = System.currentTimeMillis();
        long totalTime = finish - start;
        System.out.println(">>>>  Total Time for portal process - " + totalTime / 1000 + " Seconds");

        try {
            // Enter credentials
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\":R6sval7rqaja:\"]"))).sendKeys("zafridi.pk@ieng-group.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\":R3asval7rqaja:\"]"))).sendKeys("Zarrak@12345678");
            System.out.println(">>>>  Put email and password: credentials");
            screnshoots.takeScreenshot(driver);

            // Click login button
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\":Resval7rqaja:\"]"))).click();
            System.out.println(">>>>  Click on login");
            screnshoots.takeScreenshot(driver);
            Thread.sleep(7000);  // Wait for login process to complete

            // Wait until the image element is visible after logging in (or after page loads)
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root__layout\"]/div[1]/div[1]/a/img")));
            System.out.println(">>>>  Image is visible. Login successful!");
            screnshoots.takeScreenshot(driver);

            // Take screenshot after the image is visible to verify login
            screnshoots.takeScreenshot(driver);

        } catch (Exception e) {
            throw new RuntimeException("Login failed or element was not visible in time.", e);
        }



        long finish2 = System.currentTimeMillis();
        long totalTime2 = finish2 - start;
        System.out.println(">>>>  ******************Total Time for login process - " + totalTime2 / 1000 + " Seconds*********************");
        screnshoots.takeScreenshot(driver);
        // Memory details
        com.sun.management.OperatingSystemMXBean osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
        long totalPhysicalMemorySize = osBean.getTotalPhysicalMemorySize();
        long freeMemory = osBean.getFreePhysicalMemorySize();
        long usedMemory = totalPhysicalMemorySize - freeMemory;

        System.out.println(">>>>  Total RAM OF SYSTEM: " + totalPhysicalMemorySize / (1024 * 1024 * 1024) + " GB");
        System.out.println(">>>>  Free RAM OF SYSTEM: " + freeMemory / (1024 * 1024 * 1024) + " GB");
        System.out.println(">>>>  Used RAM OF SYSTEM: " + usedMemory / (1024 * 1024 * 1024) + " GB");
        screnshoots.takeScreenshot(driver);
        // Chrome memory usage
        String chromeProcessName = "chrome";
        String command = "tasklist /FI \"IMAGENAME eq " + chromeProcessName + ".exe\"";
        long totalMemoryUsageInKB = 0;

        try {
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(chromeProcessName)) {
                    String[] processInfo = line.trim().split("\\s+");
                    String memoryUsage = processInfo[4].replace(",", "");
                    totalMemoryUsageInKB += Long.parseLong(memoryUsage);
                }
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        screnshoots.takeScreenshot(driver);
        long totalMemoryUsageInMB = totalMemoryUsageInKB / 1024;
        System.out.println(">>>>  Total Chrome Memory Usage when we open New NOKNOK portal: " + totalMemoryUsageInMB + " MB");

    }


    @Test(priority = 2)
    public void DepScreen() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait with 10 seconds timeout
        // Wait until the image element is visible after logging in (or after page loads)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root__layout\"]/div[1]/div[2]/div[1]/div[2]/div/div/div/nav/ul/li[4]/ul/li/a/span[2]/span")));
        System.out.println(">>>>  Order tab is visible. Navigated successful!");
        screnshoots.takeScreenshot(driver);

 }



    @Test(priority = 3)
    public void DepEditActivity() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait with 10 seconds timeout
        // Wait until the image element is visible after logging in (or after page loads)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root__layout\"]/div[1]/div[2]/div[1]/div[2]/div/div/div/nav/ul/li[4]/ul/li/a/span[2]/span")));
        System.out.println(">>>>  Order tab is visible. Navigated successful!");
        screnshoots.takeScreenshot(driver);

    }
}