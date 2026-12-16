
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


                // TC-001: Successful Registration

                driver.get("http://localhost:5174/register");

                WebElement element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                WebElement email = driver.findElement(By.name("email"));
                email.sendKeys("ahmed20@gmail.com");

                WebElement password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                WebElement confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@12345");

                WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);

//**********************************************************************************************

                // TC-002: Existing Active Email

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("ahmed12@gmail.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@12345");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);


                // TC-003: Existing Inactive Email
                // BLOCKED: No inactive account is available.

//********************************************************************************************

                // TC-004: Passwords Don't Match

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("mismatch20@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@54321");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);


                // TC-005: Password = 5 Characters

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("test5@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("12345");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);

//************************************************************************************************

                // TC-006: Password = 20 Characters

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("test20@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("12345678901234567890");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("12345678901234567890");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);

//*************************************************************************************************

                // TC-007: Password Less Than 5

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("testless@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("1234");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("1234");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);
//**********************************************************************************************

                // TC-008: Password More Than 20

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("testmore@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("123456789012345678901");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("123456789012345678901");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);

//*******************************************************************************************

                // TC-009: Account Number

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("account009@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@12345");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);

                //****************************************************************

                // TC-010: Unique Account Numbers

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("unique1@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@12345");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);


                // Register Second Member

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Mohamed Ahmed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("unique2@test.com");

                password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@12345");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);

//************************************************************************************************
                // TC-011: Empty Required Fields

                driver.get("http://localhost:5174/register");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);


                // TC-012: Invalid Email Format

                driver.get("http://localhost:5174/register");

                element = driver.findElement(By.name("name"));
                element.sendKeys("Ahmed Mohamed");

                email = driver.findElement(By.name("email"));
                email.sendKeys("invalid-email");

                password = driver.findElement(By.name("password"));
                password.sendKeys("Test@12345");

                confirmPassword = driver.findElement(By.name("password_confirmation"));
                confirmPassword.sendKeys("Test@12345");

                submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
                submitButton.click();

                Thread.sleep(3000);


                driver.quit();
        }
}
