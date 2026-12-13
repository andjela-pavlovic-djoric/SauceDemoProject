package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MenuTest extends BaseTest {

    //String validPassword = "secret_sauce";
    String backpack = "Sauce Labs Backpack";
    String onesie = "Sauce Labs Onesie";
    String inventoryUrl = "https://www.saucedemo.com/inventory.html";

    //TC-51
    @Test(priority = 51)
    public void userCanOpenAndCloseMenu() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        menuPage.openMenu();

        Assert.assertTrue(menuPage.isMenuOpen());
        Assert.assertTrue(menuPage.allItemsLink.isDisplayed());
        Assert.assertTrue(menuPage.aboutLink.isDisplayed());
        Assert.assertTrue(menuPage.logoutLink.isDisplayed());
        Assert.assertTrue(menuPage.resetAppStateLink.isDisplayed());

        menuPage.closeMenu();

        Assert.assertFalse(menuPage.isMenuOpen());
    }

    //TC-52
    @Test(priority = 52)
    public void userCanLogOut() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        menuPage.clickOnLogout();

        Assert.assertEquals(driver.getCurrentUrl(), baseUrl);
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    //TC-53
    @Test(priority = 53)
    public void allItemsOpensProductsPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnCartIcon();

        menuPage.clickOnAllItems();

        Assert.assertEquals(driver.getCurrentUrl(), inventoryUrl);
        Assert.assertEquals(productsPage.getPageTitleText(), "Products");
    }

    //TC-57
    @Test(priority = 57)
    public void aboutOpensSauceLabsWebsite() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        menuPage.clickOnAbout();

        Assert.assertTrue(driver.getCurrentUrl().contains("saucelabs.com"));
    }

    //TC-58
    @Test(priority = 58)
    public void resetAppStateEmptiesCart() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnProductButton(onesie);

        menuPage.clickOnResetAppState();

        Assert.assertEquals(productsPage.getCartBadgeText(), "");
    }

    //TC-59 - Bug-14
    @Test(priority = 59)
    public void resetAppStateResetsProductButtons() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnProductButton(onesie);

        menuPage.clickOnResetAppState();

        Assert.assertEquals(productsPage.getProductButtonText(backpack), "Add to cart");
        Assert.assertEquals(productsPage.getProductButtonText(onesie), "Add to cart");
    }
}
