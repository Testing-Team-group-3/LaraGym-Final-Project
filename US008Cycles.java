package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class US008Cycles {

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

        // Open the Cycles page and wait until the table has rows
        static void openCycles(WebDriver driver) throws InterruptedException {
                driver.get("http://localhost:5173/cycles");
                for (int i = 0; i < 10; i++) {
                        Thread.sleep(1500);
                        if (driver.findElements(By.cssSelector("tbody tr")).size() > 0) {
                                break;
                        }
                }
                Thread.sleep(1500);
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

                // TC-001: Table has the required columns
                try {
                        openCycles(driver);
                        List<String> headers = new ArrayList<>();
                        for (WebElement h : driver.findElements(By.cssSelector("thead th"))) {
                                headers.add(h.getText().trim());
                        }
                        List<String> expected = Arrays.asList("ID", "Name", "Number of Days", "Status", "Description", "Actions");
                        printResult("TC-001", headers.equals(expected), "FAIL", "columns found: " + headers);
                } catch (Exception e) {
                        System.out.println("TC-001: ERROR - " + e.getMessage());
                }

                // TC-002: Each row has a status and Edit / Delete buttons
                try {
                        openCycles(driver);
                        WebElement firstRow = driver.findElements(By.cssSelector("tbody tr")).get(0);
                        List<WebElement> cells = firstRow.findElements(By.tagName("td"));
                        String status = cells.get(3).getText().trim();
                        int buttons = firstRow.findElements(By.tagName("button")).size();
                        printResult("TC-002", !status.isEmpty() && buttons == 2, "PASS", "status: " + status + ", buttons: " + buttons);
                } catch (Exception e) {
                        System.out.println("TC-002: ERROR - " + e.getMessage());
                }

                // TC-003: Search box exists
                try {
                        openCycles(driver);
                        int searchBoxes = driver.findElements(By.cssSelector("input[type='search'], input[placeholder*='earch']")).size();
                        printResult("TC-003", searchBoxes > 0, "FAIL", "search boxes found: " + searchBoxes);
                } catch (Exception e) {
                        System.out.println("TC-003: ERROR - " + e.getMessage());
                }

                // TC-006: Status filter exists
                try {
                        openCycles(driver);
                        int filters = driver.findElements(By.xpath("//select[contains(translate(@aria-label,'STATUS','status'),'status') or contains(translate(@name,'STATUS','status'),'status')]")).size();
                        printResult("TC-006", filters > 0, "FAIL", "status filters found: " + filters);
                } catch (Exception e) {
                        System.out.println("TC-006: ERROR - " + e.getMessage());
                }

                // TC-009: Default page size is 15
                try {
                        openCycles(driver);
                        Select pageSize = new Select(driver.findElement(By.cssSelector("select")));
                        String selected = pageSize.getFirstSelectedOption().getText().trim();
                        int rows = driver.findElements(By.cssSelector("tbody tr")).size();
                        printResult("TC-009", selected.equals("15 Items") && rows <= 15, "PASS", "page size: " + selected + ", rows: " + rows);
                } catch (Exception e) {
                        System.out.println("TC-009: ERROR - " + e.getMessage());
                }

                // TC-010: Page size 5 shows 5 rows
                try {
                        openCycles(driver);
                        Select pageSize = new Select(driver.findElement(By.cssSelector("select")));
                        pageSize.selectByVisibleText("5 Items");
                        Thread.sleep(4000);
                        int rows = driver.findElements(By.cssSelector("tbody tr")).size();
                        printResult("TC-010", rows == 5, "PASS", "rows: " + rows);
                } catch (Exception e) {
                        System.out.println("TC-010: ERROR - " + e.getMessage());
                }

                // TC-011: Page size options are 5, 10, 15, 20, 40, 100
                try {
                        openCycles(driver);
                        Select pageSize = new Select(driver.findElement(By.cssSelector("select")));
                        List<String> options = new ArrayList<>();
                        for (WebElement o : pageSize.getOptions()) {
                                options.add(o.getText().trim());
                        }
                        List<String> expected = Arrays.asList("5 Items", "10 Items", "15 Items", "20 Items", "40 Items", "100 Items");
                        printResult("TC-011", options.equals(expected), "FAIL", "options found: " + options);
                } catch (Exception e) {
                        System.out.println("TC-011: ERROR - " + e.getMessage());
                }

                // TC-012: Page 2 shows different cycles
                try {
                        openCycles(driver);
                        String footer = driver.findElement(By.cssSelector("tfoot th")).getText();
                        int totalCycles = Integer.parseInt(footer.replaceAll("\\D", ""));

                        if (totalCycles <= 5) {
                                System.out.println("TC-012: SKIPPED - need more than 5 cycles");
                        } else {
                                Select pageSize = new Select(driver.findElement(By.cssSelector("select")));
                                pageSize.selectByVisibleText("5 Items");
                                Thread.sleep(4000);

                                String firstId = driver.findElements(By.cssSelector("tbody tr")).get(0)
                                                .findElements(By.tagName("td")).get(0).getText().trim();

                                driver.findElement(By.cssSelector("button[aria-label='Next page']")).click();
                                Thread.sleep(4000);

                                String newFirstId = driver.findElements(By.cssSelector("tbody tr")).get(0)
                                                .findElements(By.tagName("td")).get(0).getText().trim();
                                printResult("TC-012", !newFirstId.equals(firstId), "PASS", "first ID on page 1: " + firstId + ", on page 2: " + newFirstId);
                        }
                } catch (Exception e) {
                        System.out.println("TC-012: ERROR - " + e.getMessage());
                }

                System.out.println("-----");
                System.out.println("US-008 finished. Same result as Excel: " + same + " of " + total);

                driver.quit();
        }
}
