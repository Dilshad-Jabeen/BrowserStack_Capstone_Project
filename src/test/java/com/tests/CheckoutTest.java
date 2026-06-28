package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.CartPage;
import com.pages.CheckoutPage;
import com.pages.LoginPage;
import com.pages.ProductPage;

public class CheckoutTest extends BaseTest {

	@Test(priority = 1, description = "TC_007: Place order with valid details")
	public void testPlaceOrderWithValidDetails() throws InterruptedException {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");

		ProductPage productPage = new ProductPage(driver);
		productPage.addProductToCart("iPhone 12");
		productPage.openCart();

		CartPage cartPage = new CartPage(driver);
		cartPage.clickCheckout();

		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.fillShippingDetails("John", "Doe", "123 Main Street", "Bangalore", "560001");

		checkoutPage.clickSubmit();
		String actualMessage = checkoutPage.getConfirmationMessage();
		Assert.assertEquals(actualMessage, "Your Order has been successfully placed.",
				"Order confirmation message is incorrect.");

		// ==================================================
		// 2. ADD THIS: Print the captured message to Console
		// ==================================================
		System.out.println("--------------------------------------------------");
		System.out.println("Captured Order Status Message: " + actualMessage);
		System.out.println("--------------------------------------------------");
		Thread.sleep(4000);

	}

	@Test(priority = 2, description = "TC_008: Checkout without adding items")
	public void testCheckoutWithoutAddingItems() throws InterruptedException {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");

		ProductPage productPage = new ProductPage(driver);
		productPage.openCart();

		CartPage cartPage = new CartPage(driver);

		Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty.");

		String expectedMessage = "Add some products in the bag\n:)";
		String actualMessage = cartPage.getEmptyCartMessage();

		Assert.assertEquals(actualMessage, expectedMessage, "Empty cart message text does not match!");

		// ==========================================
		// DISPLAYING THE MESSAGES IN THE CONSOLE
		// ==========================================
		System.out.println("--------------------------------------------------");
		System.out.println("Expected Message: \n" + expectedMessage);
		System.out.println("Actual Message Found: \n" + actualMessage);
		System.out.println("--------------------------------------------------");
		System.out.println("[SUCCESS] Empty cart validation assertion passed successfully!");

		Thread.sleep(4000);
		// Optional:
		// Assert.assertFalse(cartPage.isCheckoutButtonDisplayed());
	}
}