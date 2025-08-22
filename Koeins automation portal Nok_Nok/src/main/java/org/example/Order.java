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

public class Order {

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
    public void OrderScreen() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait with 10 seconds timeout
        // Wait until the image element is visible after logging in (or after page loads)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root__layout\"]/div[1]/div[2]/div[1]/div[2]/div/div/div/nav/ul/li[1]/ul/li/a/span[2]/span")));
        System.out.println(">>>>  Order tab is visible. Navigated successful!");
        screnshoots.takeScreenshot(driver);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root__layout\"]/div[1]/div[2]/div[1]/div[2]/div/div/div/nav/ul/li[1]/ul/li/a/span[2]/span"))).click();
            System.out.println(">>>>  Open Order Tab");
            Reporter.log("<p>>>>  Open Order Tab</p>");
            screnshoots.takeScreenshot(driver);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Thread.sleep(2000);
        String expectedsc = "Orders"; // Replace with the actual title
        String actualsc = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"root__layout\"]/div[2]/header/div[2]/div/p")
        )).getText();
        Assert.assertEquals(actualsc, expectedsc);
        System.out.println("\u001B[32m>>>>>>>  TC: Navigate successfully to the Order Screen *******\u001B[0m");
        Reporter.log("<p>>>>>  Refresh the list of Users</p>");
        screnshoots.takeScreenshot(driver);

        JavascriptExecutor js = (JavascriptExecutor) driver;

//        try {
//
//            // Wait for the page to load (Optional: You can use WebDriverWait here)
//            Thread.sleep(3000);
//
//            // Locate the table element
//            WebElement userTable = driver.findElement(By.xpath("/html/body/app-root/app-dashboard/div/div/div/div[2]/div[3]/app-users-management/div/div/div/div[2]/div/div/app-user-list/p-table/div/div/table"));
//
//
//            // Get all rows from the table (excluding the header)
//            List<WebElement> rows = userTable.findElements(By.tagName("tr"));
//
//            // Extract header names
//            List<WebElement> headers = rows.get(0).findElements(By.tagName("th"));
//            StringBuilder headerNames = new StringBuilder();
//            for (WebElement header : headers) {
//                headerNames.append(header.getText()).append(" | ");
//            }
//            System.out.println("Headers: " + headerNames.toString());
//
//            // Extract data for each user
//            System.out.println("User Data: ");
//            for (int i = 1; i < rows.size(); i++) { // Skipping header row
//                List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));
//                StringBuilder rowData = new StringBuilder();
//                for (WebElement column : columns) {
//                    rowData.append(column.getText()).append(" | ");
//                }
//                System.out.println(rowData.toString());
//            }
//
//            // Print total user count
//            System.out.println("Total number of users: " + (rows.size() - 1));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        try {
            // Scroll down to the bottom quickly
            js.executeScript("window.scrollTo(0, document.documentElement.scrollHeight);");
            screnshoots.takeScreenshot(driver);

            // Scroll up to the top quickly
            js.executeScript("window.scrollTo(0, 0);");
            screnshoots.takeScreenshot(driver);

            // Scroll down again to the bottom quickly
            js.executeScript("window.scrollTo(0, document.documentElement.scrollHeight);");
            screnshoots.takeScreenshot(driver);

            // Scroll up to the top quickly
            js.executeScript("window.scrollTo(0, 0);");
            screnshoots.takeScreenshot(driver);

            System.out.println("\u001B[32m>>>> Successfully scrolled down, up, and down again.\u001B[0m");
            Reporter.log("<p>>>>> Successfully scrolled down, up, and down again.</p>");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
        @Test(priority = 3)
    public void OrderScreenActivities() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait with 10 seconds timeout


// Wait for the label (e.g., "Total Orders") and get the text
        WebElement label = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[1]/div[2]/p")));
        String labelText = label.getText();

// Wait for the number (e.g., 891) and get the text
        WebElement number = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[1]/div[2]/h4")));
        String totalOrders = number.getText();

// Log the results
        System.out.println(">>>> Label: " + labelText + " |: " + totalOrders);
        Reporter.log("<p>>>> Label: " + labelText + " |: " + totalOrders + "</p>");

// Take screenshot
        screnshoots.takeScreenshot(driver);

// Wait for the Active Orders Label (e.g., "Active Orders") and get the text
            WebElement activeOrderLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[2]/div[2]/p")));
            String activeOrderText = activeOrderLabel.getText();

// Wait for the Active Orders Count (e.g., "891") and get the text
            WebElement activeOrderCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[2]/div[2]/h4")));
            String activeOrderNumber = activeOrderCount.getText();

// Log the results for active orders
            System.out.println(">>>> Active Order Text: " + activeOrderText + " | Active Order Count: " + activeOrderNumber);
            Reporter.log("<p>>>> Active Order Text: " + activeOrderText + " | Active Order Count: " + activeOrderNumber + "</p>");

// Wait for the Completed Orders Label (e.g., "Completed Orders") and get the text
            WebElement completedOrderLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[3]/div[2]/p")));
            String completedOrderText = completedOrderLabel.getText();

// Wait for the Completed Orders Count (e.g., "456") and get the text
            WebElement completedOrderCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[3]/div[2]/h4")));
            String completedOrderNumber = completedOrderCount.getText();

// Log the results for completed orders
            System.out.println(">>>> Completed Order Text: " + completedOrderText + " | Completed Order Count: " + completedOrderNumber);
            Reporter.log("<p>>>> Completed Order Text: " + completedOrderText + " | Completed Order Count: " + completedOrderNumber + "</p>");

// Wait for the Canceled Orders Label (e.g., "Canceled Orders") and get the text
            WebElement canceledOrderLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[4]/div[2]/p")));
            String canceledOrderText = canceledOrderLabel.getText();

// Wait for the Canceled Orders Count (e.g., "123") and get the text
            WebElement canceledOrderCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root__layout']/div[2]/main/div/div[2]/div/div[4]/div[2]/h4")));
            String canceledOrderNumber = canceledOrderCount.getText();

// Log the results for canceled orders
            System.out.println(">>>> Canceled Order Text: " + canceledOrderText + " | Canceled Order Count: " + canceledOrderNumber);
            Reporter.log("<p>>>> Canceled Order Text: " + canceledOrderText + " | Canceled Order Count: " + canceledOrderNumber + "</p>");

        screnshoots.takeScreenshot(driver);

    }

    }
