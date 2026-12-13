package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    //String password = "secret_sauce";
    String backpack = "Sauce Labs Backpack";
    String bikeLight = "Sauce Labs Bike Light";
    String boltTShirt = "Sauce Labs Bolt T-Shirt";
    String cartUrl = "https://www.saucedemo.com/cart.html";
    String inventoryUrl = "https://www.saucedemo.com/inventory.html";

    //TC-36
    @Test(priority = 36)
    public void addedProductsAreDisplayedInCart() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        double backpackPrice = productsPage.getProductPrice(backpack);
        double boltTShirtPrice = productsPage.getProductPrice(boltTShirt);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnProductButton(boltTShirt);

        productsPage.clickOnCartIcon();

        Assert.assertEquals(driver.getCurrentUrl(), cartUrl);
        Assert.assertEquals(cartPage.getPageTitleText(), "Your Cart");
        Assert.assertEquals(cartPage.getCartItemNames(), List.of(backpack, boltTShirt));
        Assert.assertEquals(cartPage.getCartItemPrices(), List.of(backpackPrice, boltTShirtPrice));
        Assert.assertEquals(cartPage.getCartItemQuantities(), List.of("1", "1"));
    }

    //TC-37
    @Test(priority = 37)
    public void userCanRemoveProductFromCartPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        //loginPage.login("problem_user", password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnProductButton(bikeLight);
        productsPage.clickOnCartIcon();

        cartPage.clickOnRemoveButton(backpack);

        Assert.assertEquals(cartPage.getCartItemNames(), List.of(bikeLight));
        Assert.assertEquals(cartPage.getCartBadgeText(), "1");
    }

    //TC-38
    @Test(priority = 38)
    public void continueShoppingReturnsToProductsPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        //loginPage.login("performance_glitch_user", password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnCartIcon();

        cartPage.clickOnContinueShoppingButton();

        Assert.assertEquals(driver.getCurrentUrl(), inventoryUrl);
        Assert.assertEquals(productsPage.getCartBadgeText(), "1");
    }

    //TC-39 - Bug-10
    @Test(priority = 39)
    public void checkoutIsNotPossibleWithEmptyCart() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnCartIcon();

        cartPage.clickOnCheckoutButton();

        Assert.assertEquals(driver.getCurrentUrl(), cartUrl);
    }
}