package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage extends BaseTest {

    @FindBy(className = "inventory_details_name")
    public WebElement productName;

    @FindBy(className = "inventory_details_price")
    public WebElement productPrice;

    @FindBy(className = "inventory_details_desc")
    public WebElement productDescription;

    @FindBy(id = "back-to-products")
    public WebElement backToProductsButton;

    public ProductDetailsPage() {
        PageFactory.initElements(driver, this);
    }

    //-------------------------------------------------

    public String getProductNameText() {
        return productName.getText();
    }

    public double getProductPriceValue() {
        return Double.parseDouble(productPrice.getText().replace("$", ""));
    }

    public void clickOnBackToProductsButton() {
        backToProductsButton.click();
    }


}