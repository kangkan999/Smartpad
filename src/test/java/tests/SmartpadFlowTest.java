package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.*;
import utils.DriverFactory;

public class SmartpadFlowTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver = DriverFactory.initDriver();
        wait = DriverFactory.getWait();
        driver.get("https://smartpad-customer-feedback.vercel.app");
    }

    @Test
    public void testSmartpadFlow() {

        HomePage homePage = new HomePage(driver, wait);
        OptionsPage optionsPage = new OptionsPage(driver, wait);
        BrowsePage browsePage = new BrowsePage(driver, wait);
        SearchPage searchPage = new SearchPage(driver, wait);

        homePage.clickGetStarted();
        optionsPage.selectOthers();
        browsePage.continueWithoutAccount();
        searchPage.searchDrink("wine");
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
