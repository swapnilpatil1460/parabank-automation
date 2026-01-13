package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.TransferPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransferFundsTest extends BaseTest {

    @Test
    public void transferPositive() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToTransferFunds();
        TransferPage t = new TransferPage(driver);
        t.transfer("12345", "54321", "10"); // sample accounts and amount
        Assert.assertTrue(t.getMessageText().toLowerCase().contains("success"), "Transfer should be successful");
    }

    @Test
    public void transferNegative_insufficientFunds() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToTransferFunds();
        TransferPage t = new TransferPage(driver);
        t.transfer("12345", "54321", "99999999"); // large amount expected to fail
        Assert.assertTrue(t.getMessageText().toLowerCase().contains("insufficient") ||
                          t.getMessageText().toLowerCase().contains("error"), "Should show insufficient funds or error");
    }

    @Test
    public void transferBoundary_exactBalance() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToTransferFunds();
        TransferPage t = new TransferPage(driver);
        t.transfer("12345", "54321", "100");
        Assert.assertTrue(t.getMessageText().toLowerCase().contains("success") ||
                          t.getMessageText().toLowerCase().contains("completed"));
    }
}
