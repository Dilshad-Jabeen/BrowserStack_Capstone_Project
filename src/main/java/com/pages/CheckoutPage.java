package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutPage {
	private WebDriver driver;
	private WebDriverWait wait;

	// Locators
	private By firstNameField = By.id("firstNameInput");
	private By lastNameField = By.id("lastNameInput");
	private By addressField = By.id("addressLine1Input");
	private By stateField = By.id("provinceInput");
	private By postalCodeField = By.id("postCodeInput");
	private By submitCheckoutBtn = By.id("checkout-shipping-continue");
	private By confirmationMessage = By.id("confirmation-message");

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void fillShippingDetails(String firstName, String lastName, String address, String state, String zipCode) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));

		driver.findElement(firstNameField).sendKeys(firstName);
		driver.findElement(lastNameField).sendKeys(lastName);
		driver.findElement(addressField).sendKeys(address);
		driver.findElement(stateField).sendKeys(state);
		driver.findElement(postalCodeField).sendKeys(zipCode);

	}

	public void clickCheckout() {
		// 1. Define the locators
		By cartPanel = By.cssSelector(".float-cart.float-cart--open");
		By checkoutButtonLocator = By.cssSelector(".buy-btn");

		// 2. Wait for the side cart panel to slide open and be visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(cartPanel));

		// 3. Find the checkout button inside the cart and wait until it's clickable
		WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(checkoutButtonLocator));

		// 4. Scroll to it and click it to navigate to the checkout form page
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkout);
		checkout.click();

	}

	public void clickSubmit() {
		driver.findElement(submitCheckoutBtn).click();
	}

	public String getConfirmationMessage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage));
		return driver.findElement(confirmationMessage).getText();
	}


}