package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BaseTest {

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(css = ".cart_item .inventory_item_name")
    public List<WebElement> cartItemNames;

    @FindBy(css = ".cart_item .inventory_item_price")
    public List<WebElement> cartItemPrices;

    @FindBy(className = "cart_quantity")
    public List<WebElement> cartItemQuantities;

    @FindBy(css = ".cart_item button")
    public List<WebElement> removeButtons;

    @FindBy(id = "checkout")
    public WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    public WebElement continueShoppingButton;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartIcon;

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    //-------------------------------------------------

    public String getPageTitleText() {
        return pageTitle.getText();
    }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement name : cartItemNames) {
            names.add(name.getText());
        }
        return names;
    }

    public List<Double> getCartItemPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement price : cartItemPrices) {
            prices.add(Double.parseDouble(price.getText().replace("$", "")));
        }
        return prices;
    }

    public List<String> getCartItemQuantities() {
        List<String> quantities = new ArrayList<>();
        for (WebElement quantity : cartItemQuantities) {
            quantities.add(quantity.getText());
        }
        return quantities;
    }

    public void clickOnRemoveButton(String productName) {
        int index = getCartItemNames().indexOf(productName);
        removeButtons.get(index).click();
    }

    public void clickOnCheckoutButton() {
        checkoutButton.click();
    }

    public void clickOnContinueShoppingButton() {
        continueShoppingButton.click();
    }

    public String getCartBadgeText() {
        return cartIcon.getDomProperty("textContent");
    }
}