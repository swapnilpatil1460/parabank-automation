package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class TransferPage {
    private WebDriver driver;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccount;

    @FindBy(id = "toAccountId")
    private WebElement toAccount;

    @FindBy(id = "amount")
    private WebElement amount;

    @FindBy(css = "input.button")
    private WebElement transferBtn;

    @FindBy(css = "div#rightPanel .message")
    private WebElement message;

    public TransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void transfer(String from, String to, String amt) {
        if(from != null && !from.isEmpty()) new Select(fromAccount).selectByVisibleText(from);
        if(to != null && !to.isEmpty()) new Select(toAccount).selectByVisibleText(to);
        amount.clear();
        amount.sendKeys(amt);
        transferBtn.click();
    }

    public String getMessageText() {
        try { return message.getText(); } catch (Exception e) { return ""; }
    }
}
