package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
/*
    String validUsername = "standard_user";
    String validPassword = "secret_sauce";
    String invalidUsername = "standard_user1";
    String invalidPassword = "secret_sauce1";
    String lockedOutUsername = "locked_out_user";
    String problemUser = "problem_user";
    String visualUser = "visual_user";
    String errorUser = "error_user";
    String performanceFlitchUser = "performance_flitch_user";
    String caseSensitiveUser = "Standard_user";
    String caseSensitivePassword = "Secret_sauce";
*/
/*
    int validUsername = 1;
    int lockedOutUser = 2;
    int problemUser = 3;
    int visualUser = 6;
    int errorUser = 5;
    int invalidUsername = 7;
    int invalidPassword = 8;
    int uppercaseUsername = 9;
    int uppercasePassword = 10;

 */
    String productsURL= "https://www.saucedemo.com/inventory.html";
    String invalidMessage = "Epic sadface: Username and password do not match any user in this service";

    //TC-01
    @Test(priority = 1)
    public void userCanLoginWithValidCredentials() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);
        //-----------------------
        Assert.assertEquals(driver.getCurrentUrl(),productsURL);
        Assert.assertEquals(productsPage.getPageTitleText(),"Products");
    }

    //TC-02
    @Test(priority = 2)
    public void userCannotLoginWithInvalidPassword(){
        String username = excelReader.getStringData("Users", 8, 0);
        String password = excelReader.getStringData("Users", 8, 1);
        loginPage.login(username, password);
        //------------------------
        Assert.assertEquals(driver.getCurrentUrl(),baseUrl);
        Assert.assertEquals(loginPage.getErrorMessageText(),invalidMessage);
    }

    //TC-03
    @Test(priority = 3)
    public void userCannotLoginWithInvalidUsername(){
        String username = excelReader.getStringData("Users", 7, 0);
        String password = excelReader.getStringData("Users", 7, 1);
        loginPage.login(username, password);
        //------------------------------
        Assert.assertEquals(driver.getCurrentUrl(),baseUrl);
        Assert.assertEquals(loginPage.getErrorMessageText(),invalidMessage);

    }

    //TC-04
    @Test(priority = 4)
    public void userCannotLoginWithEmptyPassword(){
        String username = excelReader.getStringData("Users", 1, 0);
        loginPage.inputUsername(username);
        loginPage.clickOnLoginButton();
        Assert.assertEquals(loginPage.getErrorMessageText(),"Epic sadface: Password is required");
    }

    //TC-05
    @Test(priority = 5)
    public void userCannotLoginWithEmptyUsername(){
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.inputPassword(password);
        loginPage.clickOnLoginButton();
        Assert.assertEquals(loginPage.getErrorMessageText(),"Epic sadface: Username is required");

    }

    //TC-06
    @Test(priority = 6)
    public void userCannotLogInWithEmptyCredentials() {
        loginPage.clickOnLoginButton();
        Assert.assertEquals(loginPage.getErrorMessageText(),"Epic sadface: Username is required");
    }

    //TC-07
    @Test(priority = 7)
    public void lockedOutUserCannotLogIn(){
        String username = excelReader.getStringData("Users", 2, 0);
        String password = excelReader.getStringData("Users", 2, 1);
        loginPage.login(username, password);
        Assert.assertEquals(loginPage.getErrorMessageText(),"Epic sadface: Sorry, this user has been locked out.");
    }

    //TC-08
    @Test(priority = 8)
    public void problemUserCanLogIn(){
        String username = excelReader.getStringData("Users", 3, 0);
        String password = excelReader.getStringData("Users", 3, 1);
        loginPage.login(username, password);
        Assert.assertEquals(driver.getCurrentUrl(),productsURL);
    }

    //TC-09
    @Test(priority = 9)
    public void userCanLogInByPressingEnter(){
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.pressEnter();
        Assert.assertEquals(driver.getCurrentUrl(),productsURL);
    }

    //TC-10
    @Test(priority = 10)
    public void productsPageCannotBeOpenedWithoutLogin(){
        driver.navigate().to(productsURL);
        Assert.assertEquals(driver.getCurrentUrl(),baseUrl);
        Assert.assertEquals(loginPage.getErrorMessageText(), "Epic sadface: You can only access '/inventory.html' when you are logged in.");
    }

    //TC-11
    @Test(priority = 11)
    public void errorMessageCanBeClosed(){
        String username = excelReader.getStringData("Users", 7, 0);
        String password = excelReader.getStringData("Users", 7, 1);
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.pressEnter();
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        loginPage.closeErrorMessage();
        Assert.assertTrue(loginPage.errorContainer.getText().isEmpty());

    }

    //TC-12
    @Test(priority = 12)
    public void visualUserCanLogin(){
        String username = excelReader.getStringData("Users", 6, 0);
        String password = excelReader.getStringData("Users", 6, 1);
        loginPage.login(username, password);
        Assert.assertEquals(driver.getCurrentUrl(),productsURL);
        Assert.assertEquals(productsPage.getPageTitleText(),"Products");
    }
    /*
    //TC-13 - not automated - result depends on network speed
    @Test(priority = 13)
    public void performanceGlitchlUserCanLogin(){
        loginPage.login(performanceFlitchUser, validPassword);
        Assert.assertEquals(driver.getCurrentUrl(),productsURL);
        Assert.assertEquals(productsPage.getPageTitleText(),"Products");
    }*/

    //TC-14
    @Test(priority = 14)
    public void errorUserCanLogIn(){
        String username = excelReader.getStringData("Users", 5, 0);
        String password = excelReader.getStringData("Users", 5, 1);
        loginPage.login(username, password);
        Assert.assertEquals(driver.getCurrentUrl(),productsURL);
        Assert.assertEquals(productsPage.getPageTitleText(),"Products");
    }

    //TC-15
    @Test(priority = 15)
    public void usernameIsCaseSensitive(){
        String username = excelReader.getStringData("Users", 9, 0);
        String password = excelReader.getStringData("Users", 9, 1);
        loginPage.login(username, password);
        Assert.assertEquals(driver.getCurrentUrl(),baseUrl);
        Assert.assertEquals(loginPage.getErrorMessageText(),invalidMessage);
    }

    //TC-16
    @Test(priority = 16)
    public void passwordIsMasked(){
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.inputPassword(password);
        Assert.assertEquals(loginPage.passwordField.getDomAttribute("type"), "password");
    }


    //TC-17
    @Test(priority = 17)
    public void passwordIsCaseSensitive(){
        String username = excelReader.getStringData("Users", 10, 0);
        String password = excelReader.getStringData("Users", 10, 1);
        loginPage.login(username, password);
        Assert.assertEquals(driver.getCurrentUrl(),baseUrl);
        Assert.assertEquals(loginPage.getErrorMessageText(),invalidMessage);
    }








}
