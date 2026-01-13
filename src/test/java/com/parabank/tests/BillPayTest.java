package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.BillPayPage;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BillPayTest extends BaseTest {

    @Test
    public void billPayPositive() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToBillPay();
        BillPayPage bill = new BillPayPage(driver);
        bill.payBill("Electric Co", "50");
        Assert.assertTrue(bill.isSuccess(), "Bill pay should succeed with valid inputs");
    }

    @Test
    public void billPayNegative_invalidAmount() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToBillPay();
        BillPayPage bill = new BillPayPage(driver);
        bill.payBill("Electric Co", "-100");
        Assert.assertFalse(bill.isSuccess(), "Negative amount should fail");
    }

    @Test
    public void billPayBoundary_zeroAmount() {
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");
        HomePage home = new HomePage(driver);
        home.goToBillPay();
        BillPayPage bill = new BillPayPage(driver);
        bill.payBill("Electric Co", "0");
        Assert.assertFalse(bill.isSuccess(), "Zero amount should be rejected (boundary)");
    }
}
