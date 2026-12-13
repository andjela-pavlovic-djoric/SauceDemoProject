package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BaseTest {

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "inventory_item")
    public List<WebElement> productItems;

    @FindBy(className ="inventory_item_name")
    public List<WebElement> productNames;

    @FindBy(className ="inventory_item_price")
    public List<WebElement> productPrices;

    @FindBy(css = ".inventory_item button")
    public List<WebElement> productButtons;

    @FindBy(css = ".inventory_item img")
    public List<WebElement> productImages;

    @FindBy(className = "product_sort_container")
    public WebElement sortDropdown;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartIcon;

    public ProductsPage() {

        PageFactory.initElements(driver, this);

    }
     //--------------------

    public String getPageTitleText() {

        return pageTitle.getText();
    }

    public WebElement getProductButton(String productName) {
        for (WebElement item : productItems) {
            String itemName = item.findElement(By.className("inventory_item_name")).getText();
            if (itemName.equals(productName)) {
                return item.findElement(By.tagName("button"));
            }
        }
        return null;
    }

    public void clickOnProductButton(String productName) {

        getProductButton(productName).click();
    }

    public String getProductButtonText(String productName) {

        return getProductButton(productName).getText();
    }

    public void clickOnAllProductButtons() {
        for (WebElement button : productButtons) {
            button.click();
        }
    }

    public List<String> getAllButtonTexts() {
        List<String> texts = new ArrayList<>();
        for (WebElement button : productButtons) {
            texts.add(button.getText());
        }
        return texts;
    }

    public String getCartBadgeText() {
        List<WebElement> badge = driver.findElements(By.className("shopping_cart_badge"));
        if (badge.isEmpty()) {
            return "";
        }
        return badge.get(0).getDomProperty("textContent");
    }

    public void sortBy(String option) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(option);
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement name : productNames) {
            names.add(name.getText());
        }
        return names;
    }


    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement price : productPrices) {
            prices.add(Double.parseDouble(price.getText().replace("$", "")));
        }
        return prices;
    }

    public List<String> getProductImageSources() {
        List<String> sources = new ArrayList<>();
        for (WebElement image : productImages) {
            sources.add(image.getDomAttribute("src"));
        }
        return sources;
    }

    //---------- ProductDetails ----------

    public void clickOnProductName(String productName) {
        int index = getProductNames().indexOf(productName);
        productNames.get(index).click();
    }

    public void clickOnProductImage(String productName) {
        int index = getProductNames().indexOf(productName);
        productImages.get(index).click();
    }

    public double getProductPrice(String productName) {
        int index = getProductNames().indexOf(productName);
        return getProductPrices().get(index);
    }

    //---------------------Cart------------------
    public void clickOnCartIcon() {
        cartIcon.click();
    }

}
