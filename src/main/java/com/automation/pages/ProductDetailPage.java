package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {
    private final By name = By.cssSelector("[data-test='inventory-item-name']");
    private final By description = By.cssSelector("[data-test='inventory-item-desc']");
    private final By price = By.cssSelector("[data-test='inventory-item-price']");
    private final By image = By.cssSelector(".inventory_details_img");
    private final By addToCartButton = By.cssSelector("[data-test^='add-to-cart']");
    private final By removeButton = By.cssSelector("[data-test^='remove']");
    private final By backButton = By.cssSelector("[data-test='back-to-products']");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
        waitForUrlContains("inventory-item.html");
    }

    public String getName() {
        return getText(name);
    }

    public String getDescription() {
        return getText(description);
    }

    public String getPrice() {
        return getText(price);
    }

    public boolean isImageDisplayed() {
        return isDisplayed(image);
    }

    public boolean isAddToCartDisplayed() {
        return isDisplayed(addToCartButton);
    }

    public boolean isAddToCartEnabled() {
        return isEnabled(addToCartButton);
    }

    public String getAddToCartText() {
        return getText(addToCartButton);
    }

    public ProductDetailPage addToCart() {
        click(addToCartButton);
        waitForVisible(removeButton);
        return this;
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public InventoryPage backToProducts() {
        click(backButton);
        return new InventoryPage(driver);
    }
}
