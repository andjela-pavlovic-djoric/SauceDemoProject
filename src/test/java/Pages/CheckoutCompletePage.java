package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage extends BaseTest {

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "complete-header")
    public WebElement completeHeader;

    @FindBy(id = "back-to-products")
    public WebElement backHomeButton;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartIcon;

    public CheckoutCompletePage() {
        PageFactory.initElements(driver, this);
    }

    //-------------------------------------------------

    public String getPageTitleText() {
        return pageTitle.getText();
    }

    public String getCompleteHeaderText() {
        return completeHeader.getText();
    }

    public void clickOnBackHomeButton() {
        backHomeButton.click();
    }

    // Number on the cart icon. Returns "" when the cart is empty.
    public String getCartBadgeText() {
        return cartIcon.getDomProperty("textContent");
    }
}
