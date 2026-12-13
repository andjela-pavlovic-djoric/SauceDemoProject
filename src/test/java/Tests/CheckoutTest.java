package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

   //String password = "secret_sauce";
    String backpack = "Sauce Labs Backpack";
    String bikeLight = "Sauce Labs Bike Light";

    String firstName = "Andjela";
    String lastName = "Pavlovic";
    String postalCode = "18205";

    String inventoryUrl = "https://www.saucedemo.com/inventory.html";
    String cartUrl = "https://www.saucedemo.com/cart.html";
    String checkoutInformationUrl = "https://www.saucedemo.com/checkout-step-one.html";
    String checkoutCompleteUrl = "https://www.saucedemo.com/checkout-complete.html";


    /*public void goToCheckoutInformation(String username) {
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnCartIcon();
        cartPage.clickOnCheckoutButton();
    }*/

    public void goToCheckoutInformation(int userRow) {
        String username = excelReader.getStringData("Users", userRow, 0);
        String password = excelReader.getStringData("Users", userRow, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnCartIcon();
        cartPage.clickOnCheckoutButton();
    }

    //TC-40
    @Test(priority = 40)
    public void userCanCompleteCheckoutWithValidData() {
        goToCheckoutInformation(1);

        checkoutInformationPage.fillInformation(firstName, lastName, postalCode);
        checkoutInformationPage.clickOnContinueButton();
        checkoutOverviewPage.clickOnFinishButton();

        Assert.assertEquals(driver.getCurrentUrl(), checkoutCompleteUrl);
        Assert.assertEquals(checkoutCompletePage.getPageTitleText(), "Checkout: Complete!");
        Assert.assertEquals(checkoutCompletePage.getCompleteHeaderText(), "Thank you for your order!");
        Assert.assertEquals(checkoutCompletePage.getCartBadgeText(), "");
    }

    //TC-41
    @Test(priority = 41)
    public void checkoutWithEmptyFirstName() {
        goToCheckoutInformation(1);

        checkoutInformationPage.inputLastName(lastName);
        checkoutInformationPage.inputPostalCode(postalCode);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(checkoutInformationPage.getErrorMessageText(), "Error: First Name is required");
    }

    //TC-42
    @Test(priority = 42)
    public void checkoutWithEmptyLastName() {
        goToCheckoutInformation(1);

        checkoutInformationPage.inputFirstName(firstName);
        checkoutInformationPage.inputPostalCode(postalCode);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(checkoutInformationPage.getErrorMessageText(), "Error: Last Name is required");
    }

    //TC-43
    @Test(priority = 43)
    public void checkoutWithEmptyPostalCode() {
        goToCheckoutInformation(1);

        checkoutInformationPage.inputFirstName(firstName);
        checkoutInformationPage.inputLastName(lastName);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(checkoutInformationPage.getErrorMessageText(), "Error: Postal Code is required");
    }

    //TC-44
    @Test(priority = 44)
    public void itemTotalTaxAndTotalAreCorrect() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        productsPage.clickOnProductButton(backpack);
        productsPage.clickOnProductButton(bikeLight);
        productsPage.clickOnCartIcon();
        cartPage.clickOnCheckoutButton();

        checkoutInformationPage.fillInformation(firstName, lastName, postalCode);
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(checkoutOverviewPage.getItemTotal(), 39.98);   //29.99 + 9.99
        Assert.assertEquals(checkoutOverviewPage.getTax(), 3.20);          //8% of 39.98
        Assert.assertEquals(checkoutOverviewPage.getTotal(), 43.18);       //39.98 + 3.20
    }

    //TC-45
    @Test(priority = 45)
    public void cancelOnCheckoutInformationReturnsToCart() {
        goToCheckoutInformation(1);

        checkoutInformationPage.clickOnCancelButton();

        Assert.assertEquals(driver.getCurrentUrl(), cartUrl);
        Assert.assertEquals(cartPage.getCartItemNames().size(), 1);
    }

    //TC-46
    @Test(priority = 46)
    public void cancelOnCheckoutOverviewReturnsToProducts() {
        goToCheckoutInformation(1);
        checkoutInformationPage.fillInformation(firstName, lastName, postalCode);
        checkoutInformationPage.clickOnContinueButton();

        checkoutOverviewPage.clickOnCancelButton();

        Assert.assertEquals(driver.getCurrentUrl(), inventoryUrl);
        Assert.assertEquals(productsPage.getCartBadgeText(), "1");
    }

    //TC-47
    @Test(priority = 47)
    public void backHomeAfterCompletedOrder() {
        goToCheckoutInformation(1);
        checkoutInformationPage.fillInformation(firstName, lastName, postalCode);
        checkoutInformationPage.clickOnContinueButton();
        checkoutOverviewPage.clickOnFinishButton();

        checkoutCompletePage.clickOnBackHomeButton();

        Assert.assertEquals(driver.getCurrentUrl(), inventoryUrl);
        Assert.assertEquals(productsPage.getCartBadgeText(), "");
    }

    //TC-48 - Bug-11
    @Test(priority = 48)
    public void postalCodeDoesNotAcceptLettersAndSpecialCharacters() {
        goToCheckoutInformation(1);

        checkoutInformationPage.fillInformation(firstName, lastName, "@ndja!");
        checkoutInformationPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), checkoutInformationUrl);
    }

    //TC-49 - Bug-12
    @Test(priority = 49)
    public void lastNameCanBeEnteredProblemUser() {
        goToCheckoutInformation(3);

        checkoutInformationPage.inputFirstName(firstName);
        checkoutInformationPage.inputLastName(lastName);

        Assert.assertEquals(checkoutInformationPage.getFirstNameValue(), firstName);
        Assert.assertEquals(checkoutInformationPage.getLastNameValue(), lastName);
    }

    //TC-50 - Bug-13
    @Test(priority = 50)
    public void lastNameCanBeEnteredErrorUser() {
        goToCheckoutInformation(5);

        checkoutInformationPage.inputFirstName(firstName);
        checkoutInformationPage.inputLastName(lastName);

        Assert.assertEquals(checkoutInformationPage.getFirstNameValue(), firstName);
        Assert.assertEquals(checkoutInformationPage.getLastNameValue(), lastName);
    }
}
