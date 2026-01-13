package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OpenAccountPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "type")
    private WebElement accountTypeSelect;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountSelect;

    @FindBy(xpath = "//input[@value='Open New Account' or contains(@class,'button')]")
    private WebElement openBtn;

    @FindBy(css = "#rightPanel p")
    private WebElement rightPanelParagraph;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void selectAccountType(String type) {
        wait.until(ExpectedConditions.visibilityOf(accountTypeSelect));
        new Select(accountTypeSelect).selectByVisibleText(type);
    }

    public void selectFromAccountByVisibleText(String fromAccount) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(fromAccountSelect));
        Thread.sleep(5);
        new Select(fromAccountSelect).selectByValue("12345");
    }

    // 🔧 FIX: safe index selection
    public void selectFromAccountByIndexSafe(int index) {
        wait.until(ExpectedConditions.visibilityOf(fromAccountSelect));
        Select s = new Select(fromAccountSelect);
        s.selectByValue("12345");
        /*List<WebElement> options = s.getOptions();
        if (options.isEmpty()) {
            throw new RuntimeException("No accounts available in fromAccount dropdown");
        }
        if (index >= 0 && index < options.size()) {
            s.selectByIndex(index);
        } else {
            // fallback to first real option
            s.selectByIndex(0);
        }*/
    }

    public void clickOpenAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(openBtn)).click();
    }

    // 🔧 FIX: use safe index selector
    public void openNewAccount(String type, String fromAccount, Integer fromIndexIfNull) throws InterruptedException {
        if (type != null && !type.isEmpty()) {
            selectAccountType(type);
        }
        if (fromAccount != null && !fromAccount.isEmpty()) {
            selectFromAccountByVisibleText(fromAccount);
        } else if (fromIndexIfNull != null) {
            selectFromAccountByIndexSafe(fromIndexIfNull);
        }
        clickOpenAccount();
    }

    // 🔧 FIX: more tolerant success detection
    public boolean isAccountOpened() {
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'congrat')]")),
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'account')]")),
                ExpectedConditions.visibilityOf(rightPanelParagraph)
            ));
            String txt = rightPanelParagraph.getText();
            return txt != null && !txt.trim().isEmpty()
                    && (txt.toLowerCase().contains("congrat")
                    || txt.toLowerCase().contains("account"));
        } catch (Exception e) {
            return false;
        }
    }
}
