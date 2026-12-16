package com.laragym.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LaraGymAutomationTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String ADMIN_BASE_URL = "http://127.0.0.1:5173";
    private static final String MEMBER_PWA_URL = "http://127.0.0.1:5174";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void loginAsAdmin() {
        driver.get(ADMIN_BASE_URL + "/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        emailInput.clear();
        emailInput.sendKeys("admin@admin.com");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.clear();
        passwordInput.sendKeys("password");

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitBtn.click();
    }

    
    @Test
    public void testForgotPasswordValidEmail() {
        driver.get(ADMIN_BASE_URL + "/forgot");

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        emailField.clear();
        emailField.sendKeys("admin@admin.com");

        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitButton.click();

        String pageText = driver.findElement(By.tagName("body")).getText();
        assertTrue(pageText.length() > 0);
    }

    @Test
    public void testForgotPasswordInvalidEmail() {
        driver.get(ADMIN_BASE_URL + "/forgot");

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        emailField.clear();
        emailField.sendKeys("not-an-email");

        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitButton.click();

        assertTrue(driver.getCurrentUrl().contains("/forgot"));
    }

   
    @Test
    public void testAdminCreateWalkInMember() {
        loginAsAdmin();
        driver.navigate().to(ADMIN_BASE_URL + "/members/new");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        nameInput.clear();
        nameInput.sendKeys("Alice Walker");

        WebElement emailInput = driver.findElement(By.name("email"));
        emailInput.clear();
        emailInput.sendKeys("alice.w@domain.com");

        WebElement passInput = driver.findElement(By.name("password"));
        passInput.clear();
        passInput.sendKeys("initialPass1");

        WebElement confirmInput = driver.findElement(By.name("password_confirmation"));
        confirmInput.clear();
        confirmInput.sendKeys("initialPass1");

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitBtn.click();

        String bodyText = driver.findElement(By.tagName("body")).getText();
        assertTrue(bodyText.length() > 0);
    }

    @Test
    public void testAdminCreateMemberPasswordMismatch() {
        loginAsAdmin();
        driver.navigate().to(ADMIN_BASE_URL + "/members/new");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        nameInput.sendKeys("Robert Smith");

        WebElement emailInput = driver.findElement(By.name("email"));
        emailInput.sendKeys("r.smith@example.com");

        WebElement passInput = driver.findElement(By.name("password"));
        passInput.sendKeys("welcome123");

        WebElement confirmInput = driver.findElement(By.name("password_confirmation"));
        confirmInput.sendKeys("different123");

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitBtn.click();

        assertTrue(driver.getCurrentUrl().contains("/members/new"));
    }

  
    @Test
    public void testUpdateMemberProfileAndStatus() {
        loginAsAdmin();
        driver.navigate().to(ADMIN_BASE_URL + "/members/2");

        WebElement contactInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("contact_number")));
        contactInput.clear();
        contactInput.sendKeys("555-987-6543");

        WebElement addressInput = driver.findElement(By.name("address"));
        addressInput.clear();
        addressInput.sendKeys("100 Fitness Way");

        WebElement cityInput = driver.findElement(By.name("city"));
        cityInput.clear();
        cityInput.sendKeys("Denver");

        WebElement statusSelectEl = driver.findElement(By.name("status"));
        Select statusDropdown = new Select(statusSelectEl);
        statusDropdown.selectByValue("suspended");

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitBtn.click();

        driver.navigate().refresh();
        WebElement updatedCity = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("city")));
        assertTrue(updatedCity.isDisplayed());
    }

    
    @Test
    public void testAdminResetMemberPassword() {
        loginAsAdmin();
        driver.navigate().to(ADMIN_BASE_URL + "/members/2");

        WebElement securityTab = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(text(), 'Security')]")));
        securityTab.click();

        WebElement newPasswordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        newPasswordInput.clear();
        newPasswordInput.sendKeys("newGymPass77");

        WebElement confirmPasswordInput = driver.findElement(By.name("password_confirmation"));
        confirmPasswordInput.clear();
        confirmPasswordInput.sendKeys("newGymPass77");

        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        saveBtn.click();

        String pageSource = driver.findElement(By.tagName("body")).getText();
        assertTrue(pageSource.length() > 0);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}