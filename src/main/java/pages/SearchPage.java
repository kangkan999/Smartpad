package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchInput = By.xpath("//input[@placeholder='Search by product name...']");

    public SearchPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void searchDrink(String drinkName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput))
                .sendKeys(drinkName + Keys.ENTER);
    }
}
