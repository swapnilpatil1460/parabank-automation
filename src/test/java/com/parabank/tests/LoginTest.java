package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
	
	
    @Test
    public void validLogin() throws InterruptedException {
    	
    	Wait<WebDriver> wait= new FluentWait<WebDriver>(driver)
    			.withTimeout(Duration.ofSeconds(15))
    			.pollingEvery(Duration.ofSeconds(2))
    			 .ignoring(NoSuchElementException.class)   // Exceptions to ignore
    	          .ignoring(StaleElementReferenceException.class);
    	
        LoginPage login = new LoginPage(driver);
        login.login("john", "demo"); // adjust credentials if needed
       // HomePage home = new HomePage(driver);
        //Assert.assertTrue(home.isLoggedIn(), "User should be logged in");
        
        String expected= "Log Out";
     
        WebElement logout = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[text()='Log Out']")
        ));       
        
        String actual= logout.getText();
        
        Assert.assertEquals(expected, actual, "Log in Successfull:");
        System.out.print(actual);
    }

    @Test
    public void invalidLogin() {
    	
        LoginPage login = new LoginPage(driver);
        login.login("wrongUser", "wrongPass");
        //String expected = "Please enter a username and password.";
        //Assert.assertEquals(actual, expected, "Validation message did not match!");
        //Assert.assertTrue(login.isErrorDisplayed(), "Error message should appear for invalid credentials");
    }

    @Test
    public void emptyCredentialsBoundary() {
        LoginPage login = new LoginPage(driver);
        login.login("", "");
        Assert.assertTrue(login.isErrorDisplayed(), "Empty credentials should show an error");
    }
}
