package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;

public class ProductsTest extends BaseTest {

    //String validUsername = "standard_user";
    //String validPassword = "secret_sauce";
    String backpack = "Sauce Labs Backpack";
    String bikeLight = "Sauce Labs Bike Light";
    String fleeceJacket = "Sauce Labs Fleece Jacket";


    //TC-18
    @Test(priority = 18)
    public void userCanAddOneProductInCart(){
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);
        Assert.assertEquals(productsPage.getProductButtonText(backpack), "Remove");
        Assert.assertEquals(productsPage.getCartBadgeText(), "1");

    }

    //TC-19
    @Test(priority = 19)
    public void userCanAddMultipleProductsToCart() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnProductButton(bikeLight);
        productsPage.clickOnProductButton(fleeceJacket);

        Assert.assertEquals(productsPage.getProductButtonText(backpack), "Remove");
        Assert.assertEquals(productsPage.getProductButtonText(bikeLight), "Remove");
        Assert.assertEquals(productsPage.getProductButtonText(fleeceJacket), "Remove");
        Assert.assertEquals(productsPage.getCartBadgeText(), "3");
    }

    //TC-20
    @Test(priority = 20)
    public void userCanRemoveProductFromCart() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(fleeceJacket);

        productsPage.clickOnProductButton(fleeceJacket);

        Assert.assertEquals(productsPage.getProductButtonText(fleeceJacket), "Add to cart");
        Assert.assertEquals(productsPage.getCartBadgeText(), "");
    }

    //TC-21
    @Test(priority = 21)
    public void productsAreSortedByNameAToZ() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.sortBy("Name (A to Z)");

        List<String> expected = List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)");
        Assert.assertEquals(productsPage.getProductNames(), expected);
    }

    //TC-22
    @Test(priority = 22)
    public void productsAreSortedByNameZToA() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.sortBy("Name (Z to A)");

        List<String> expected = List.of(
                "Test.allTheThings() T-Shirt (Red)",
                "Sauce Labs Onesie",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Bike Light",
                "Sauce Labs Backpack");
        Assert.assertEquals(productsPage.getProductNames(), expected);
    }

    //TC-23
    @Test(priority = 23)
    public void productsAreSortedByPriceHighToLow() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.sortBy("Price (high to low)");

        List<Double> expected = List.of(49.99, 29.99, 15.99, 15.99, 9.99, 7.99);
        Assert.assertEquals(productsPage.getProductPrices(), expected);
    }

    //TC-24
    @Test(priority = 24)
    public void productsAreSortedByPriceLowToHigh() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.sortBy("Price (low to high)");

        List<Double> expected = List.of(7.99, 9.99, 15.99, 15.99, 29.99, 49.99);
        Assert.assertEquals(productsPage.getProductPrices(), expected);
    }

    //TC-25 - Bug-01
    @Test(priority = 25)
    public void eachProductHasItsOwnImageProblemUser() {
        String username = excelReader.getStringData("Users", 3, 0);
        String password = excelReader.getStringData("Users", 3, 1);
        loginPage.login(username, password);

        List<String> images = productsPage.getProductImageSources();

        // HashSet keeps only different values: 6 different images -> size 6
        Assert.assertEquals(new HashSet<>(images).size(), 6);
    }

    //TC-26 - Bug-04
    @Test(priority = 26)
    public void productsAreSortedByNameZToAProblemUser() {
        String username = excelReader.getStringData("Users", 3, 0);
        String password = excelReader.getStringData("Users", 3, 1);
        loginPage.login(username, password);

        productsPage.sortBy("Name (Z to A)");

        Assert.assertEquals(productsPage.getProductNames().get(0), "Test.allTheThings() T-Shirt (Red)");
    }

    //TC-27 - Bug-05
    @Test(priority = 27)
    public void everyProductCanBeAddedToCartProblemUser() {
        String username = excelReader.getStringData("Users", 3, 0);
        String password = excelReader.getStringData("Users", 3, 1);
        loginPage.login(username, password);

        productsPage.clickOnAllProductButtons();

        Assert.assertEquals(productsPage.getCartBadgeText(), "6");
    }

    //TC-28
    @Test(priority = 28)
    public void everyProductCanBeAddedToCart() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        productsPage.clickOnAllProductButtons();

        Assert.assertEquals(productsPage.getAllButtonTexts().size(), 6);
        for (String buttonText : productsPage.getAllButtonTexts()) {
            Assert.assertEquals(buttonText, "Remove");
        }
        Assert.assertEquals(productsPage.getCartBadgeText(), "6");
    }

    //TC-29 - Bug-06
    @Test(priority = 29)
    public void userCanRemoveProductFromCartProblemUser() {
        String username = excelReader.getStringData("Users", 3, 0);
        String password = excelReader.getStringData("Users", 3, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);

        productsPage.clickOnProductButton(backpack);

        Assert.assertEquals(productsPage.getProductButtonText(backpack), "Add to cart");
        Assert.assertEquals(productsPage.getCartBadgeText(), "");
    }

    //TC-30 - Bug-02, Bug-07
    @Test(priority = 30)
    public void pricesAreTheSameAsForStandardUserVisualUser() {
        String username = excelReader.getStringData("Users", 6, 0);
        String password = excelReader.getStringData("Users", 6, 1);
        loginPage.login(username, password);

        List<Double> standardUserPrices = List.of(29.99, 9.99, 15.99, 49.99, 7.99, 15.99);
        Assert.assertEquals(productsPage.getProductPrices(), standardUserPrices);
    }
}
