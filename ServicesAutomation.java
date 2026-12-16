package com.laragym.automation;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class ServicesAutomation {
    private static final Duration WAIT = Duration.ofSeconds(20);
    private static final String DEFAULT_ADMIN_URL = "http://127.0.0.1:5173";

    private ServicesAutomation() {
    }

    public static void main(String[] args) {
        String baseUrl = envOrDefault("LARAGYM_ADMIN_URL", DEFAULT_ADMIN_URL)
                .replaceAll("/+$", "");
        String email = envOrDefault("LARAGYM_E2E_EMAIL", "admin@admin.com");
        String password = envOrDefault("LARAGYM_E2E_PASSWORD", "password");
        String serviceName = newServiceName();

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");

        WebDriver driver = new EdgeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, WAIT);

        try {
            driver.get(baseUrl + "/login");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
                    .sendKeys(email);
            driver.findElement(By.name("password")).sendKeys(password);
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Login']"))).click();

            By servicesLink = By.xpath("//a[normalize-space()='Services']");
            wait.until(ExpectedConditions.elementToBeClickable(servicesLink)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h3[normalize-space()='Manage Services']")));

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Add Item']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h3[normalize-space()='Add Service']")));

            driver.findElement(By.name("name")).sendKeys(serviceName);
            new Select(driver.findElement(By.name("status"))).selectByValue("active");
            driver.findElement(By.name("description")).sendKeys("karate");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Submit']"))).click();
            wait.until(ExpectedConditions.urlMatches(".*/services/?$"));

            // Allow the UI list to refresh, then confirm the row is still present.
            Thread.sleep(3000);
            By createdServiceRow = serviceRow(serviceName);
            WebElement row = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(createdServiceRow));
            assertActive(row);

            driver.navigate().refresh();
            row = wait.until(ExpectedConditions.visibilityOfElementLocated(createdServiceRow));
            assertActive(row);

            System.out.println("PASS: service was saved and remained after reload.");
            System.out.println("Created service: " + serviceName);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Automation was interrupted.", e);
        } finally {
            driver.quit();
        }
    }

    private static By serviceRow(String serviceName) {
        return By.xpath("//tbody/tr[.//a[normalize-space()='" + serviceName + "']]");
    }

    private static void assertActive(WebElement row) {
        if (!row.getText().toLowerCase(Locale.ROOT).contains("active")) {
            throw new AssertionError("The new service is visible, but its status is not Active.");
        }
    }

    private static String newServiceName() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String suffix = UUID.randomUUID().toString().substring(0, 6);
        return "karate-auto-" + timestamp + "-" + suffix;
    }

    private static String envOrDefault(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}
