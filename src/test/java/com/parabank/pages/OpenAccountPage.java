package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OpenAccountPage {
    private WebDriver driver;

    @FindBy(id = "type")
    private WebElement accountTypeSelect;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountSelect;

    @FindBy(css = "input.button")
    private WebElement openBtn;

    @FindBy(css = "p.message")
    private WebElement successMessage;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openNewAccount(String type, String fromAccount) {
        if(type != null && !type.isEmpty()) new Select(accountTypeSelect).selectByVisibleText(type);
        if(fromAccount != null && !fromAccount.isEmpty()) new Select(fromAccountSelect).selectByVisibleText(fromAccount);
        openBtn.click();
    }

    public boolean isSuccessMessageShown() {
        try { return successMessage.isDisplayed(); } catch (Exception e) { return false; }
    }
}
