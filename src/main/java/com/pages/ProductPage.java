package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By firstProductAddToCartBtn = By.xpath("(//div[@class='shelf-item__buy-btn'])[1]");
    private By cartBagOpen = By.className("float-cart--open");
    private By checkoutButton = By.className("buy-btn");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProductAddToCartBtn));
        driver.findElement(firstProductAddToCartBtn).click();
    }

    public boolean isCartOpen() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartBagOpen));
            return driver.findElement(cartBagOpen).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        driver.findElement(checkoutButton).click();
    }
    
   /* public int getCartItemCount() {
        // Wait until the badge text transitions to a visible number state
        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        wait.until(driver -> !driver.findElement(By.className("bag__quantity")).getText().trim().isEmpty());
        
        String countText = driver.findElement(By.className("bag__quantity")).getText().trim();
        return Integer.parseInt(countText);
    }*/
    
 // Locators
    private By cartBagQuantity = By.className("bag__quantity");
    private By cartBagButton = By.className("bag");

    
    /**
     * Finds a product by its text title and clicks its matching "Add to cart" button.
     * @param productName Name of the product (e.g., "iPhone 12", "Pixel 5")
     */
    public void addProductToCart(String productName) {
        // Dynamic XPath: Finds the paragraph matching the product title, 
        // then looks down for the adjacent 'Add to Cart' button div container.
        String xpathExpression = "//p[text()='" + productName + "']/following-sibling::div[@class='shelf-item__buy-btn']";
        By dynamicAddToCartBtn = By.xpath(xpathExpression);
        
        // Wait for the button to be clickable and click it
        wait.until(ExpectedConditions.elementToBeClickable(dynamicAddToCartBtn)).click();
    }

    /**
     * Retrieves the item count number displayed on the top-right cart badge.
     */
    public int getCartItemCount() {
        // Wait until the cart badge text transitions from empty to having a value loaded
        wait.until(driver -> !driver.findElement(cartBagQuantity).getText().trim().isEmpty());
        
        String countText = driver.findElement(cartBagQuantity).getText().trim();
        return Integer.parseInt(countText);
    }

    /**
     * Clicks the shopping bag icon to open the flyout cart window pane.
     */
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartBagButton)).click();
    }
    
 // Inside ProductPage.java
    public void closeCart() {
        // Dynamic overlay close button class selector
        By closeCartBtn = By.className("float-cart__close-btn");
        wait.until(ExpectedConditions.elementToBeClickable(closeCartBtn)).click();
        
        // Ensure the side panel overlay disappears cleanly before proceeding
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("float-cart--open")));
    }
}
