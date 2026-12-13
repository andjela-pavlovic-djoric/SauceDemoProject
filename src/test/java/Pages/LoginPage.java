package Pages;

import Base.BaseTest;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {

    @FindBy(id = "user-name")
    public WebElement usernameField;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(id = "login-button")
    public WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    public WebElement errorMessage;

    @FindBy(className = "error-button")
    public WebElement errorCloseButton;

    @FindBy(className = "error-message-container")
    public WebElement errorContainer;

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

//-------------------------------------------------
    public void inputUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void inputPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickOnLoginButton() {
        loginButton.click();
    }

    public void pressEnter(){
        passwordField.sendKeys(Keys.ENTER);
    }

    public void login(String username,String password) {
        inputUsername(username);
        inputPassword(password);
        clickOnLoginButton();
    }

    public void closeErrorMessage() {
        errorCloseButton.click();
    }

    public String getErrorMessageText() {
        return errorMessage.getText();
    }
}
