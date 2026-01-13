package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.OpenAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenAccountTest extends BaseTest {

    @Test
    public void openAccountPositive() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToOpenAccount();
        OpenAccountPage open = new OpenAccountPage(driver);
        open.openNewAccount("SAVINGS", "12345"); // sample values
        Assert.assertTrue(open.isSuccessMessageShown(), "Account open success message should be shown");
    }

    @Test
    public void openAccountNegative_invalidFromAccount() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToOpenAccount();
        OpenAccountPage open = new OpenAccountPage(driver);
        open.openNewAccount("CHECKING", "invalid");
        Assert.assertFalse(open.isSuccessMessageShown(), "Invalid from account should not open account");
    }

    @Test
    public void openAccountBoundary_minSelection() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToOpenAccount();
        OpenAccountPage open = new OpenAccountPage(driver);
        open.openNewAccount("", "");
        Assert.assertFalse(open.isSuccessMessageShown(), "Empty selections should not succeed");
    }
}
