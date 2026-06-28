package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By cartItemTitle = By.cssSelector(".float-cart .shelf-item__title");
    private By cartQuantity = By.cssSelector(".float-cart .shelf-item__desc");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getProductTitleInCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemTitle));
        return driver.findElement(cartItemTitle).getText();
    }

    public String getProductDetailsInCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartQuantity));
        return driver.findElement(cartQuantity).getText();
    }
    
    public boolean isProductInCart(String productName) {
        // Look strictly within the expanded active float-cart overlay component
        By productLocator = By.xpath("//div[contains(@class, 'float-cart')]//p[@class='title' and text()='" + productName + "']");
        try {
            org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5));
            return wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(productLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    
    /**
     * Finds a specific item inside the opened cart flyout panel and clicks its delete (X) button.
     * @param productName Name of the item to remove (e.g., "iPhone 12")
     */
    public void removeItem(String productName) {
        // Dynamic XPath: Finds the title paragraph matching the item name inside the cart panel,
        // then moves up to its preceding sibling div element which represents the close/delete button.
        //String xpathExpression = "//div[@class='float-cart__content']//p[@class='title' and text()='" 
                               //  + productName + "']/preceding-sibling::div[@class='float-cart__del']";
         String xpathExpression =
                                		 "//p[normalize-space()='" + productName + "']" +
                                		 "/ancestor::div[contains(@class,'shelf-item')]" +
                                		 "/div[contains(@class,'shelf-item__del')]";
        By deleteButton = By.xpath(xpathExpression);
        
        // Wait until the delete button overlay element is clickable, then interact with it
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
        
        // Dynamic Guard: Wait for the item's DOM structure to cleanly disappear from view 
        // to avoid race conditions with subsequent steps
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='float-cart__content']//p[@class='title' and text()='" + productName + "']")));
    }

    /**
     * Checks if the cart contains the placeholder message indicating that it is empty.
     * @return true if the fallback text is present, false otherwise.
     */
    public boolean isCartEmpty() {
        // Fetch the inner structural panel wrapper text content cleanly
        String cartText = wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).getText();
        
        // bstackdemo.com prints "Add some products in the bag" when no items exist
        return cartText.contains("Add some products in the bag");
    }
    
 // Locators
    // This is the container that holds the fallback text when no items are inside the cart
    private By emptyCartMessage = By.className("float-cart__shelf-container");
    private By checkoutButton = By.className("buy-btn");

       /**
     * Helper method to verify if the checkout button is interactive or blocked.
     */
    public boolean isCheckoutButtonEnabled() {
        try {
            return driver.findElement(checkoutButton).isEnabled() && 
                   !driver.findElement(checkoutButton).getAttribute("class").contains("disabled");
        } catch (Exception e) {
            return false;
        }
    }
    
    private By checkoutButton1 =
            By.xpath("//div[text()='Checkout']");
    public void clickCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton1))
                .click();
    }
    
	
	 // Locates the empty cart message container
   By emptyCartMessageLocator = By.cssSelector(".float-cart__shelf-container .shelf-empty");
	
	public String getEmptyCartMessage() {
       WebElement emptyMessageElement = wait.until(
           ExpectedConditions.visibilityOfElementLocated(emptyCartMessageLocator)
       );
       return emptyMessageElement.getText();
   }

    
}