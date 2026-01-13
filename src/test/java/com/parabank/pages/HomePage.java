package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    
    @FindBy(xpath = "//a[text()='Open New Account']")
    private WebElement openAccountLink;

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;

    @FindBy(linkText = "Bill Pay")
    private WebElement billPayLink;

    @FindBy(linkText = "Log Out")
    private WebElement logoutLink;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void goToOpenAccount() { openAccountLink.click(); }
    public void goToTransferFunds() { transferFundsLink.click(); }
    public void goToBillPay() { billPayLink.click(); }
    public void logout() { logoutLink.click(); }

    public String logout_text()
    {
    	return logoutLink.getText();
    }
    public boolean isLoggedIn() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(logoutLink)).isDisplayed();
        } catch (Exception e) { return false; }
    }

}
