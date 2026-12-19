package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {
    private final By header = By.cssSelector(".app_logo");
    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By itemNames = By.cssSelector(".inventory_item_name");
    private final By itemPrices = By.cssSelector(".inventory_item_price");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By burgerButton = By.id("react-burger-menu-btn");
    private final By closeMenuButton = By.id("react-burger-cross-btn");
    private final By menuAllItems = By.id("inventory_sidebar_link");
    private final By menuAbout = By.id("about_sidebar_link");
    private final By menuLogout = By.id("logout_sidebar_link");
    private final By menuReset = By.id("reset_sidebar_link");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        waitForUrlContains("inventory.html");
        return isDisplayed(pageTitle);
    }

    public String getHeaderText() {
        return getText(header);
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        waitForVisible(inventoryItems);
        return findAll(inventoryItems).size();
    }

    public List<String> getProductNames() {
        waitForVisible(itemNames);
        return findAll(itemNames).stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        waitForVisible(itemPrices);
        return findAll(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public boolean isCartIconDisplayed() {
        return isDisplayed(cartLink);
    }

    public boolean isCartBadgeDisplayed() {
        return !findAll(cartBadge).isEmpty();
    }

    // ---- burger menu ----
    public InventoryPage openMenu() {
        click(burgerButton);
        waitForVisible(menuLogout);
        return this;
    }

    public InventoryPage closeMenu() {
        click(closeMenuButton);
        return this;
    }

    public boolean areMenuLinksDisplayed() {
        return isDisplayed(menuAllItems) && isDisplayed(menuAbout)
                && isDisplayed(menuLogout) && isDisplayed(menuReset);
    }

    public List<String> getMenuLinkTexts() {
        return List.of(getText(menuAllItems), getText(menuAbout), getText(menuLogout), getText(menuReset));
    }

    public LoginPage logout() {
        openMenu();
        click(menuLogout);
        return new LoginPage(driver);
    }

    // ---- sorting ----
    public InventoryPage sortBy(String visibleText) {
        selectByVisibleText(sortDropdown, visibleText);
        return this;
    }

    public String getSelectedSortOption() {
        return getSelectedOption(sortDropdown);
    }

    // ---- navigation ----
    public ProductDetailPage openProduct(String productName) {
        click(By.xpath("//div[@class='inventory_item_name ' and normalize-space()='" + productName + "']"));
        return new ProductDetailPage(driver);
    }
}
