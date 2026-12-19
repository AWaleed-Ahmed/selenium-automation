package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LoginSuccessTest extends BaseTest {

    private InventoryPage login() {
        return loginPage.loginAs(validUser(), validPassword());
    }

    @Test(description = "Valid login redirects to the inventory page")
    public void validLoginRedirectsToInventory() {
        InventoryPage inventory = login();
        Assert.assertTrue(inventory.isLoaded(), "Inventory page should load");
        Assert.assertEquals(inventory.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(inventory.getTitle(), "Swag Labs");
        Assert.assertEquals(inventory.getHeaderText(), "Swag Labs");
        Assert.assertEquals(inventory.getPageTitleText(), "Products");
    }

    @Test(description = "Homepage shows the product list and cart icon")
    public void homepageShowsProductsAndCart() {
        InventoryPage inventory = login();
        Assert.assertEquals(inventory.getProductCount(), 6, "Six products expected");
        Assert.assertTrue(inventory.getProductNames().contains("Sauce Labs Backpack"));
        Assert.assertTrue(inventory.isCartIconDisplayed(), "Cart icon should be visible");
        Assert.assertFalse(inventory.isCartBadgeDisplayed(), "Cart should be empty");
    }

    @Test(description = "Burger menu opens and lists its links")
    public void burgerMenuNavigation() {
        InventoryPage inventory = login().openMenu();
        Assert.assertTrue(inventory.areMenuLinksDisplayed());
        Assert.assertEquals(inventory.getMenuLinkTexts(),
                List.of("All Items", "About", "Logout", "Reset App State"));
    }

    @Test(description = "Logout from the burger menu returns to the login page")
    public void logoutReturnsToLogin() {
        var login = login().logout();
        Assert.assertTrue(login.isLoginFormDisplayed());
        Assert.assertEquals(login.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(description = "Sort dropdown orders products by name and price")
    public void sortDropdownWorks() {
        InventoryPage inventory = login();
        Assert.assertEquals(inventory.getSelectedSortOption(), "Name (A to Z)");

        inventory.sortBy("Name (Z to A)");
        List<String> names = inventory.getProductNames();
        List<String> expectedNames = new ArrayList<>(names);
        expectedNames.sort(Collections.reverseOrder());
        Assert.assertEquals(names, expectedNames, "Names should be sorted Z to A");

        inventory.sortBy("Price (low to high)");
        List<Double> prices = inventory.getProductPrices();
        List<Double> expectedPrices = new ArrayList<>(prices);
        Collections.sort(expectedPrices);
        Assert.assertEquals(prices, expectedPrices, "Prices should be ascending");

        inventory.sortBy("Price (high to low)");
        prices = inventory.getProductPrices();
        expectedPrices = new ArrayList<>(prices);
        expectedPrices.sort(Collections.reverseOrder());
        Assert.assertEquals(prices, expectedPrices, "Prices should be descending");
    }
}
