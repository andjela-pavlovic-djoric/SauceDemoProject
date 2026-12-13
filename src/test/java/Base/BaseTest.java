package Base;


import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.io.IOException;

import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    public String baseUrl = "https://www.saucedemo.com/";
    public ExcelReader excelReader;
    public LoginPage loginPage;
    public ProductsPage productsPage;
    public ProductDetailsPage productDetailsPage;
    public CartPage cartPage;
    public CheckoutInformationPage checkoutInformationPage;
    public CheckoutOverviewPage checkoutOverviewPage;
    public CheckoutCompletePage checkoutCompletePage;
    public MenuPage menuPage;
    public FooterPage footerPage;


    @BeforeMethod
    public void setUp() throws IOException {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        excelReader = new ExcelReader("src/test/resources/Sauce Demo - Test Documentation.xlsx");
        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        productDetailsPage = new ProductDetailsPage();
        cartPage = new CartPage();
        checkoutInformationPage = new CheckoutInformationPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        checkoutCompletePage = new CheckoutCompletePage();
        menuPage = new MenuPage();
        footerPage = new FooterPage();
        driver.get(baseUrl);

    }

    /*public String getUsername(int row) {
        return excelReader.getStringData("Users", row, 0);
    }*/

    /*public String getPassword(int row) {
        return excelReader.getStringData("Users", row, 1);
    }*/

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
