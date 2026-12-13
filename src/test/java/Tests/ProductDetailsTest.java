package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {

    //String validPassword = "secret_sauce";
    String backpack = "Sauce Labs Backpack";
    String inventoryUrl = "https://www.saucedemo.com/inventory.html";

    //TC-31
    @Test(priority = 31)
    public void productDetailsOpenByClickingProductName() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        double priceOnProductsPage = productsPage.getProductPrice(backpack);

        productsPage.clickOnProductName(backpack);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"));
        Assert.assertEquals(productDetailsPage.getProductNameText(), backpack);
        Assert.assertEquals(productDetailsPage.getProductPriceValue(), priceOnProductsPage);
    }

    //TC-33
    @Test(priority = 33)
    public void productDetailsOpenByClickingProductImage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.clickOnProductImage(backpack);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"));
        Assert.assertEquals(productDetailsPage.getProductNameText(), backpack);
    }

    //TC-34
    @Test(priority = 34)
    public void backToProductsButtonReturnsToProductsPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductName(backpack);

        productDetailsPage.clickOnBackToProductsButton();

        Assert.assertEquals(driver.getCurrentUrl(), inventoryUrl);
        Assert.assertEquals(productsPage.getPageTitleText(), "Products");
    }

    //TC-35 - Bug-09
    @Test(priority = 35)
    public void clickingProductOpensCorrectProductProblemUser() {
        String username = excelReader.getStringData("Users", 3, 0);
        String password = excelReader.getStringData("Users", 3, 1);
        loginPage.login(username, password);

        productsPage.clickOnProductName(backpack);

        Assert.assertEquals(productDetailsPage.getProductNameText(), backpack);
    }
}