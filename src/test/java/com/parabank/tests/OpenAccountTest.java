package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.OpenAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for Open New Account feature that match the OpenAccountPage API:
 *   openNewAccount(String type, String fromAccount, Integer fromIndexIfNull)
 *   isAccountOpened()
 *
 * Notes:
 * - Prefer index-based selection (fromIndexIfNull) for stability in CI/parallel runs.
 * - Invalid visible-text selections are handled defensively and will fall back to index selection if provided.
 */
public class OpenAccountTest extends BaseTest {

    @Test
    public void openAccountPositive() throws InterruptedException {
        // login
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        // navigate
        HomePage home = new HomePage(driver);
        home.goToOpenAccount();

        // open account: select SAVINGS and use index 1 for from-account (safer than visible text)
        OpenAccountPage open = new OpenAccountPage(driver);
        open.openNewAccount("SAVINGS", null, 1);

        // assert success
        Assert.assertTrue(open.isAccountOpened(), "Account open success message should be shown");
    }

    @Test
    public void openAccountNegative_invalidFromAccount() {
        // login
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        // navigate
        HomePage home = new HomePage(driver);
        home.goToOpenAccount();

        OpenAccountPage open = new OpenAccountPage(driver);

        // Attempt to select a visible text that likely doesn't exist.
        // The page method will try visible text first; if it doesn't exist and no index provided,
        // it may throw — so catch and continue to assert the account did NOT open.
        try {
            open.openNewAccount("CHECKING", "invalid-visible-text", null);
        } catch (Exception e) {
            // expected in some UIs — log and continue to assertion
            System.out.println("Expected exception selecting invalid visible text: " + e.getMessage());
        }

        // account should NOT be opened
        Assert.assertFalse(open.isAccountOpened(), "Invalid from account should not open account");
    }

    @Test
    public void openAccountBoundary_minSelection() {
        // login
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo");

        // navigate
        HomePage home = new HomePage(driver);
        home.goToOpenAccount();

        OpenAccountPage open = new OpenAccountPage(driver);

        // No selections provided (type=null, no fromAccount, no index) — just click
        open.openNewAccount(null, null, null);

        // Expect failure / no success message
        Assert.assertFalse(open.isAccountOpened(), "Empty selections should not succeed");
    }
}
