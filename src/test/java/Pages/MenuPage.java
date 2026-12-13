package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MenuPage extends BaseTest {

    @FindBy(id = "react-burger-menu-btn")
    public WebElement menuButton;

    @FindBy(id = "react-burger-cross-btn")
    public WebElement closeMenuButton;

    @FindBy(className = "bm-menu-wrap")
    public WebElement menuWrapper;

    @FindBy(id = "inventory_sidebar_link")
    public WebElement allItemsLink;

    @FindBy(id = "about_sidebar_link")
    public WebElement aboutLink;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutLink;

    @FindBy(id = "reset_sidebar_link")
    public WebElement resetAppStateLink;

    public MenuPage() {
        PageFactory.initElements(driver, this);
    }

    //-------------------------------------------------

    public void openMenu() {
        menuButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeToBe(menuWrapper, "aria-hidden", "false"));
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
    }

    public void closeMenu() {
        closeMenuButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeToBe(menuWrapper, "aria-hidden", "true"));
    }

    //The menu stays in the page all the time; "aria-hidden" tells if it is open or closed
    public boolean isMenuOpen() {
        return menuWrapper.getDomAttribute("aria-hidden").equals("false");
    }

    public void clickOnAllItems() {
        openMenu();
        allItemsLink.click();
    }

    public void clickOnAbout() {
        openMenu();
        aboutLink.click();
    }

    public void clickOnLogout() {
        openMenu();
        logoutLink.click();
    }

    public void clickOnResetAppState() {
        openMenu();
        resetAppStateLink.click();
        closeMenu();
    }
}
