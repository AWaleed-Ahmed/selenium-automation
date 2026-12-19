package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InventoryPage;
import com.automation.pages.ProductDetailPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductNavigationTest extends BaseTest {

    private static final String PRODUCT = "Sauce Labs Backpack";

    @Test(description = "Product detail page shows name, price, description and add-to-cart")
    public void productDetailsAreCorrect() {
        InventoryPage inventory = loginPage.loginAs(validUser(), validPassword());
        ProductDetailPage detail = inventory.openProduct(PRODUCT);

        Assert.assertTrue(detail.getCurrentUrl().contains("inventory-item.html?id="));
        Assert.assertEquals(detail.getName(), PRODUCT);
        Assert.assertEquals(detail.getPrice(), "$29.99");
        Assert.assertTrue(detail.getDescription().startsWith("carry.allTheThings()"),
                "Unexpected description: " + detail.getDescription());
        Assert.assertTrue(detail.isImageDisplayed(), "Product image should show");
        Assert.assertTrue(detail.isAddToCartDisplayed(), "Add to cart should be visible");
        Assert.assertTrue(detail.isAddToCartEnabled(), "Add to cart should be enabled");
        Assert.assertEquals(detail.getAddToCartText(), "Add to cart");
    }

    @Test(description = "Add to cart from the detail page updates the cart badge")
    public void addToCartFromDetailPage() {
        ProductDetailPage detail = loginPage.loginAs(validUser(), validPassword()).openProduct(PRODUCT);
        detail.addToCart();
        Assert.assertEquals(detail.getCartBadgeCount(), "1");
    }

    @Test(description = "Back to products returns to the inventory list")
    public void backToProductsReturnsToInventory() {
        ProductDetailPage detail = loginPage.loginAs(validUser(), validPassword()).openProduct(PRODUCT);
        InventoryPage inventory = detail.backToProducts();
        Assert.assertTrue(inventory.isLoaded());
        Assert.assertEquals(inventory.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(inventory.getProductCount(), 6);
    }
}
