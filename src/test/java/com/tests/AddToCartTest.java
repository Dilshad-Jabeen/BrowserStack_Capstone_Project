package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.pages.LoginPage;
import com.pages.ProductPage;
import com.base.BaseTest;
import com.pages.CartPage;
import com.pages.CheckoutPage;

public class AddToCartTest extends BaseTest {

    @Test(priority = 1, description = "TC_004: Add single item to cart")
    public void testAddSingleItemToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        ProductPage productPage = new ProductPage(driver);
        // Add a specific product to the cart
        productPage.addProductToCart("iPhone 12");

        int cartCount = productPage.getCartItemCount();
        
        // Assert that the item count updated correctly
        Assert.assertEquals(cartCount, 1, "Cart badge count did not update to 1.");
        System.out.println("\n[TC_004] Console Output -> Added single item. Current cart count badge: " + cartCount + "\n");
    }

    @Test(priority = 2, description = "TC_005: Add multiple items to cart and verify cart count")
    public void testAddMultipleItemsToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        ProductPage productPage = new ProductPage(driver);
        // Add two distinct items
        productPage.addProductToCart("iPhone 12");
        System.out.println("Product 1 added ");
        productPage.addProductToCart("Pixel 4");
        System.out.println("Product 2 added ");

        int cartCount = productPage.getCartItemCount();
        Assert.assertEquals(cartCount, 2, "Cart badge count did not update to 2.");
        
        // Open the flyout/sliding cart pane to verify listing details
        productPage.openCart();
        CartPage cartPage = new CartPage(driver);
        
        boolean isIphoneInCart = cartPage.isProductInCart("iPhone 12");
        boolean isPixelInCart = cartPage.isProductInCart("Pixel 4");
        
        Assert.assertTrue(isIphoneInCart, "iPhone 12 missing from cart wrapper listing.");
        Assert.assertTrue(isPixelInCart, "Pixel 4 missing from cart wrapper listing.");
        
        System.out.println("\n[TC_005] Console Output -> Added multiple items. Validated cart count badge: " + cartCount);
        System.out.println("[TC_005] Verified items in cart panel: iPhone 12 (" + isIphoneInCart + "), Pixel 4 (" + isPixelInCart + ")\n");
    }

    @Test(priority = 3, description = "TC_006: Remove item from cart")
    public void testRemoveItemFromCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        ProductPage productPage = new ProductPage(driver);
        productPage.addProductToCart("iPhone 12");
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);
        // Remove item using the structural close button
        cartPage.removeItem("iPhone 12");
        
        boolean isEmpty = cartPage.isCartEmpty();
        Assert.assertTrue(isEmpty, "The shopping cart display container did not show empty message state after deletion.");
        
        System.out.println("\n[TC_006] Console Output -> Removed item from cart.");
        System.out.println("[TC_006] Is cart showing empty state message? " + isEmpty + "\n");
    }
}