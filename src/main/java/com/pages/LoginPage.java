package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;
	private WebDriverWait wait;

	// 1. Locators for elements on bstackdemo.com login page
	private By signinButton = By.id("signin");
	private By usernameDropdown = By.id("username");
	private By usernameOption = By.xpath("//div[text()='demouser']");
	private By passwordDropdown = By.id("password");
	private By passwordOption = By.xpath("//div[text()='testingisfun99']");
	private By loginButton = By.id("login-btn");
	private By userDisplay = By.className("username");

	// Constructor to pass the driver instance from the test layer
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// Helper method to handle clicks that might throw
	// StaleElementReferenceException
	private void safeClick(By locator) {
		int attempts = 0;
		while (attempts < 3) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
				break; // If click succeeds, break out of the loop
			} catch (StaleElementReferenceException e) {
				// If stale, loop again to fetch a fresh instance of the element
				attempts++;
			}
		}
	}

	public void login(String username, String password) {
		// Step 1: Click sign in button
		safeClick(signinButton);

		// Step 2: Select the username from dropdown if provided
		if (username != null && !username.isEmpty()) {
			safeClick(usernameDropdown);
			safeClick(By.xpath("//div[text()='" + username + "']"));
		}

		// Step 3: Handle Password selection dynamically
		if (password != null && !password.isEmpty()) {
			safeClick(passwordDropdown);

			try {
				// Try to find the password in the list up to 3 seconds max (don't wait 15s)
				WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
				shortWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + password + "']")))
						.click();
			} catch (Exception e) {
				// If the password text option isn't found (like 'wrong_password'),
				// close the dropdown by clicking the password box again so the login button is
				// accessible
				driver.findElement(passwordDropdown).click();
			}
		}

		// Step 4: Click login button to trigger the authentication validation message
		safeClick(loginButton);
	}

	public String getLoggedInUser() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(userDisplay));
		return driver.findElement(userDisplay).getText();
	}

	// Add this inside LoginPage.java to check if the error message shows up
	public boolean isErrorMessageDisplayed() {
		try {
			By errorMessage = By.className("api-error");
			return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Add this inside LoginPage.java to extract the actual text of the error
	public String getErrorMessageText() {
		By errorMessage = By.className("api-error");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
	}

}
