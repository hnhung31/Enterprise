package pages;

import models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }

    private By txt_username = By.id("user-name");
    private By txt_password = By.id("password");
    private By btn_login= By.id("login-button");

    public HomePage performLoginSuccessful(User user){
        wait.until(ExpectedConditions.visibilityOfElementLocated(txt_username));
        driver.findElement(txt_username).sendKeys(user.getUsername());
        driver.findElement(txt_password).sendKeys(user.getPassword());
        driver.findElement(btn_login).click();
        return new HomePage(driver);
    }

    public void performLoginUnsuccessful(User user){
        wait.until(ExpectedConditions.visibilityOfElementLocated(txt_username));
        driver.findElement(txt_username).sendKeys(user.getUsername());
        driver.findElement(txt_password).sendKeys(user.getPassword());
        driver.findElement(btn_login).click();
    }
}
