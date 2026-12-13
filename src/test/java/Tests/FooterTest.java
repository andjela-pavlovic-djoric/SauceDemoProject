package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FooterTest extends BaseTest {

    //String validPassword = "secret_sauce";

    //TC-60
    @Test(priority = 60)
    public void xLinkLeadsToSauceLabsXPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        Assert.assertEquals(footerPage.getLinkAddress(footerPage.xLink), "https://x.com/saucelabs");
        Assert.assertEquals(footerPage.getLinkTarget(footerPage.xLink), "_blank");
    }

    //TC-61
    @Test(priority = 61)
    public void facebookLinkLeadsToSauceLabsFacebookPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        Assert.assertEquals(footerPage.getLinkAddress(footerPage.facebookLink), "https://www.facebook.com/saucelabs");
        Assert.assertEquals(footerPage.getLinkTarget(footerPage.facebookLink), "_blank");
    }

    //TC-62
    @Test(priority = 62)
    public void linkedInLinkLeadsToSauceLabsLinkedInPage() {
        String username = excelReader.getStringData("Users", 1, 0);
        String password = excelReader.getStringData("Users", 1, 1);
        loginPage.login(username, password);

        Assert.assertEquals(footerPage.getLinkAddress(footerPage.linkedInLink), "https://www.linkedin.com/company/sauce-labs/");
        Assert.assertEquals(footerPage.getLinkTarget(footerPage.linkedInLink), "_blank");
    }
}
