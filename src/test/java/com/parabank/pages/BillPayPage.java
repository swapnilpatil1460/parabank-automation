package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BillPayPage {
    private WebDriver driver;

    @FindBy(id = "payeeName")
    private WebElement payeeName;

    @FindBy(id = "amount")
    private WebElement amount;

    @FindBy(css = "input.button")
    private WebElement sendBtn;

    @FindBy(css = "div.success")
    private WebElement successMsg;

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void payBill(String name, String amt) {
        payeeName.clear();
        payeeName.sendKeys(name);
        amount.clear();
        amount.sendKeys(amt);
        sendBtn.click();
    }

    public boolean isSuccess() {
        try { return successMsg.isDisplayed(); } catch (Exception e) { return false; }
    }
}
