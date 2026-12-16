
package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LancheDriver {

        public static void main(String[] args) throws InterruptedException {

                WebDriverManager.chromedriver().setup();
                WebDriver driver = new ChromeDriver();

                driver.manage().window().maximize();

                // Login
                driver.get("http://localhost:5174/login");

                driver.findElement(By.name("email")).sendKeys("John@gmail.com");
                driver.findElement(By.name("password")).sendKeys("password123");
                driver.findElement(By.xpath("//button[@type='submit']")).click();

                Thread.sleep(3000);

                // Open Profile Page
                driver.get("http://localhost:5174/profile");
                Thread.sleep(3000);

                // TC-001: Open Profile Page
                System.out.println("TC-001: Profile page opened");

                // TC-002: Update Profile Information
                driver.findElement(By.xpath("//input[@placeholder='+1 555 000 0000']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='+1 555 000 0000']")).sendKeys("01012345678");

                driver.findElement(By.xpath("//input[@placeholder='123 Main Street']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='123 Main Street']")).sendKeys("Minya Street");

                driver.findElement(By.xpath("//input[@placeholder='City']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='City']")).sendKeys("Minya");

                driver.findElement(By.xpath("//input[@placeholder='State']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='State']")).sendKeys("Minya");

                driver.findElement(By.xpath("//input[@placeholder='Country']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='Country']")).sendKeys("Egypt");

                driver.findElement(By.xpath("//input[@placeholder='00000']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='00000']")).sendKeys("61519");

                WebElement saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                // TC-003: Verify Updated Data After Refresh
                driver.navigate().refresh();
                Thread.sleep(3000);

                // TC-004: Update Contact Number
                driver.findElement(By.xpath("//input[@placeholder='+1 555 000 0000']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='+1 555 000 0000']")).sendKeys("01123456789");

                saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                // TC-005: Update Address
                driver.findElement(By.xpath("//input[@placeholder='123 Main Street']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='123 Main Street']")).sendKeys("New Address");

                saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                // TC-006: Empty Contact Number
                driver.findElement(By.xpath("//input[@placeholder='+1 555 000 0000']")).clear();

                saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                // TC-007: Contact Number and Postcode Accept 20 Characters
                driver.findElement(By.xpath("//input[@placeholder='+1 555 000 0000']")).sendKeys("12345678901234567890");

                driver.findElement(By.xpath("//input[@placeholder='00000']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='00000']")).sendKeys("12345678901234567890");

                saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                // TC-008: Address Accepts 255 Characters
                driver.findElement(By.xpath("//input[@placeholder='123 Main Street']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='123 Main Street']")).sendKeys("A".repeat(255));

                saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                // TC-009: City, State and Country Accept 100 Characters
                driver.findElement(By.xpath("//input[@placeholder='City']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='City']")).sendKeys("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

                driver.findElement(By.xpath("//input[@placeholder='State']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='State']")).sendKeys("BBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBB");

                driver.findElement(By.xpath("//input[@placeholder='Country']")).clear();
                driver.findElement(By.xpath("//input[@placeholder='Country']")).sendKeys("CCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCC");

                saveButton = driver.findElement(By.xpath("//button[contains(.,'Save Changes')]"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
                saveButton.click();

                Thread.sleep(3000);

                driver.quit();
        }
}
