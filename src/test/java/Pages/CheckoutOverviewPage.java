package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends BaseTest {

    @FindBy(className = "summary_subtotal_label")
    public WebElement itemTotalLabel;

    @FindBy(className = "summary_tax_label")
    public WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    public WebElement totalLabel;

    @FindBy(id = "finish")
    public WebElement finishButton;

    @FindBy(id = "cancel")
    public WebElement cancelButton;

    public CheckoutOverviewPage() {
        PageFactory.initElements(driver, this);
    }

    //-------------------------------------------------

    private double getNumber(WebElement label) {
        return Double.parseDouble(label.getText().replaceAll("[^0-9.]", ""));
    }

    public double getItemTotal() {
        return getNumber(itemTotalLabel);
    }

    public double getTax() {
        return getNumber(taxLabel);
    }

    public double getTotal() {
        return getNumber(totalLabel);
    }

    public void clickOnFinishButton() {
        finishButton.click();
    }

    public void clickOnCancelButton() {
        cancelButton.click();
    }
}