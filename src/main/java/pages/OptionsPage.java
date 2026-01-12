package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OptionsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By othersOption = By.xpath("//div[contains(text(),'Others')]");

    public OptionsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void selectOthers() {
        wait.until(ExpectedConditions.elementToBeClickable(othersOption)).click();
    }
}
