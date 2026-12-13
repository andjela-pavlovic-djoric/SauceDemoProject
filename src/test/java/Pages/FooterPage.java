package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FooterPage extends BaseTest {

    @FindBy(css = "[data-test='social-x']")
    public WebElement xLink;

    @FindBy(css = "[data-test='social-facebook']")
    public WebElement facebookLink;

    @FindBy(css = "[data-test='social-linkedin']")
    public WebElement linkedInLink;

    public FooterPage() {
        PageFactory.initElements(driver, this);
    }

    //-------------------------------------------------

    // Address the link leads to
    public String getLinkAddress(WebElement link) {
        return link.getDomAttribute("href");
    }

    // "_blank" means the link opens in a new tab
    public String getLinkTarget(WebElement link) {
        return link.getDomAttribute("target");
    }
}
