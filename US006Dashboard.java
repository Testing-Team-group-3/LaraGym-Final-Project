package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

public class US006Dashboard {

        static int total = 0;
        static int same = 0;

        // Print the result of one test case and compare it with the Excel file
        static void printResult(String tc, boolean ok, String excel, String details) {
                String result = ok ? "PASS" : "FAIL";
                total++;
                if (result.equals(excel)) {
                        same++;
                }
                System.out.println(tc + ": " + result + " (Excel: " + excel + ") - " + details);
        }

        // Find one KPI card by its title
        static WebElement getCard(WebDriver driver, String title) {
                for (WebElement card : driver.findElements(By.cssSelector(".stat-card"))) {
                        if (card.getText().contains(title)) {
                                return card;
                        }
                }
                return null;
        }

        public static void main(String[] args) throws InterruptedException {

                WebDriver driver;
                try {
                        WebDriverManager.chromedriver().setup();
                        driver = new ChromeDriver();
                } catch (Exception e) {
                        System.out.println("Chrome did not start, using Edge");
                        WebDriverManager.edgedriver().setup();
                        driver = new EdgeDriver();
                }

                driver.manage().window().maximize();

                // Login
                driver.get("http://localhost:5173/login");
                Thread.sleep(3000);

                driver.findElement(By.name("email")).sendKeys("admin@admin.com");
                driver.findElement(By.name("password")).sendKeys("password");
                driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

                Thread.sleep(6000);

                // TC-001: Dashboard shows 4 KPI cards with numbers
                driver.get("http://localhost:5173/");

                boolean cardsOk = false;
                String values = "";
                for (int i = 0; i < 10 && !cardsOk; i++) {
                        Thread.sleep(2000);
                        try {
                                List<WebElement> cards = driver.findElements(By.cssSelector(".stat-card"));
                                cardsOk = cards.size() == 4;
                                values = "";
                                for (WebElement card : cards) {
                                        String value = card.findElement(By.cssSelector(".stat-card-value")).getText().trim();
                                        values = values + value + " ";
                                        if (!value.matches("\\d+")) {
                                                cardsOk = false;
                                        }
                                }
                        } catch (Exception e) {
                                cardsOk = false;
                        }
                }
                printResult("TC-001", cardsOk, "PASS", "numbers on the cards: " + values);

                // TC-009 to TC-012: View All link on each card opens its page
                String[] tcNames = {"TC-009", "TC-010", "TC-011", "TC-012"};
                String[] titles = {"Total Subscription", "Total Services", "Total Packages", "Total Members"};
                String[] paths = {"/subscriptions", "/services", "/packages", "/members"};

                for (int i = 0; i < 4; i++) {
                        driver.get("http://localhost:5173/");
                        Thread.sleep(6000);

                        boolean pageOk;
                        try {
                                WebElement card = getCard(driver, titles[i]);
                                card.findElement(By.xpath(".//a[contains(normalize-space(.),'View All')]")).click();
                                Thread.sleep(4000);
                                pageOk = driver.getCurrentUrl().endsWith(paths[i]);
                        } catch (Exception e) {
                                pageOk = false;
                        }
                        printResult(tcNames[i], pageOk, "PASS", titles[i] + " -> " + driver.getCurrentUrl());
                }

                System.out.println("-----");
                System.out.println("US-006 finished. Same result as Excel: " + same + " of " + total);

                driver.quit();
        }
}
