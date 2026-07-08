package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage( WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By card_Product = By.cssSelector("div[class='inventory_item']");
    public int countProduct(){
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(card_Product));
        List<WebElement> list = driver.findElements(card_Product);
        return list.size();
    }

}
