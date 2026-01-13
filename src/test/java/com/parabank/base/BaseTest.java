package com.parabank.base;

import com.parabank.utils.Config;
import com.parabank.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    /**
     * Updated Lifecycle:
     * This runs BEFORE every single @Test method. 
     * It creates a brand new Driver session and navigates to the base URL.
     */
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        // 1. Create a fresh driver instance for this specific test method
        DriverFactory.createDriver(browser);
        driver = DriverFactory.getDriver();

        // 2. Load base url value from config
        baseUrl = Config.get("url");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://parabank.parasoft.com/parabank/index.htm";
        }

        // 3. Navigate immediately to ensure the test starts on the correct page
        try {
            driver.get(baseUrl);
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='username']")));
        } catch (Exception e) {
            System.out.println("Warning: username field not detected after navigation. Page title: " + safeTitle());
        }
    }

    /**
     * Updated Lifecycle:
     * This runs AFTER every single @Test method.
     * It completely quits the browser, destroying the session.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            DriverFactory.quitDriver();
        } catch (org.openqa.selenium.NoSuchSessionException e) {
            // session already closed - ignore
            System.out.println("Driver session already closed: " + e.getMessage());
        } catch (Exception e) {
            // other unexpected errors during quit - log and continue
            e.printStackTrace();
        }
    }

    private String safeTitle() {
        try {
            return driver.getTitle();
        } catch (Exception ex) {
            return "unknown (driver error)";
        }
    }
}