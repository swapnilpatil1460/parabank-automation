package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest {

    @Test
    public void fullFlowLoginOpenAccountTransferVerify() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLoggedIn(), "should be logged in");

        home.goToOpenAccount();
        OpenAccountPage open = new OpenAccountPage(driver);
        open.openNewAccount("SAVINGS", "12345");
        Assert.assertTrue(open.isSuccessMessageShown(), "Account creation should succeed");

        home.goToTransferFunds();
        TransferPage t = new TransferPage(driver);
        t.transfer("12345", "54321", "10");
        Assert.assertTrue(t.getMessageText().toLowerCase().contains("success"), "Transfer should succeed");
    }
}
