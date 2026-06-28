package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.base.BaseTest;
import com.pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test(priority = 1, description = "TC_001: Login with valid credentials")
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        
        // 1. Execute login action
        loginPage.login("demouser", "testingisfun99");
        
        // 2. Fetch and log the logged-in username to console
        String loggedInUser = loginPage.getLoggedInUser();
        System.out.println("\n[TC_001] Console Output -> Logged in successfully as: " + loggedInUser + "\n");
        
        // 3. Verify user dashboard state matches expected user session
        Assert.assertEquals(loggedInUser, "demouser", "Logged-in user profile text mismatch!");
    }

    @Test(priority = 2, description = "TC_002: Login with invalid credentials")
    public void invalidLoginTest() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        
        // Pass a selectable dropdown user, but an incorrect password string
        loginPage.login("demouser", "wrong_password");
        
        boolean isErrorVisible = loginPage.isErrorMessageDisplayed();
        String errorText = loginPage.getErrorMessageText();
        
        // Assert to verify test passes
        Assert.assertTrue(isErrorVisible, "Application did not throw an authentication error message.");
        
        // This prints exactly what you requested to the console
        System.out.println("\n[TC_002] Console Output -> Is error alert visible for invalid credentials? " + isErrorVisible);
        System.out.println("[TC_002] Error Message Text: " + errorText + "\n");
    }

    @Test(priority = 3, description = "TC_003: Login with empty username/password")
    public void emptyCredentialsLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Passing blank strings to evaluate mandatory field validations
        loginPage.login("", "");
        
        boolean isErrorVisible = loginPage.isErrorMessageDisplayed();
        System.out.println("\n[TC_003] Console Output -> Is validation alert triggered for empty fields? " + isErrorVisible + "\n");
        
        // Assert that form submission was intercepted or blocked cleanly
        Assert.assertTrue(isErrorVisible, "Application did not display validation errors when fields were left entirely empty.");
    }
	
}