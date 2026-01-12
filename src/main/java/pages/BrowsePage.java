package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowsePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By continueWithoutAccount =
            By.xpath("//div[normalize-space()='Continue without an account']");

    public BrowsePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void continueWithoutAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(continueWithoutAccount)).click();
    }
}
