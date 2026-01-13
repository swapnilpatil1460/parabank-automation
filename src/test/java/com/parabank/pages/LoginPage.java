package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // PageFactory elements (kept simple) — explicit waits used before access
    @FindBy(xpath = "//input[@name='username']")
    private WebElement username;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement password;

    @FindBy(xpath = "//input[@value='Log In' or @type='submit']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String u) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
        username.clear();
        username.sendKeys(u);
    }

    public void enterPassword(String p) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
        password.clear();
        password.sendKeys(p);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void login(String u, String p) {
        enterUsername(u);
        enterPassword(p);
        clickLogin();
    }

    /**
     * Robust error detection: waits for either a known error element or generic paragraph in right panel.
     */
    public boolean isErrorDisplayed() {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'error') and string-length(normalize-space())>0]")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='rightPanel']//p[string-length(normalize-space())>0]")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Invalid') or contains(text(),'invalid') or contains(text(),'Error') or contains(text(),'error')]"))
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
