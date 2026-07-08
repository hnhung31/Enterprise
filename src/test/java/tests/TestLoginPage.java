package tests;

import bases.BaseTest;
import dataProvider.LoginData;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class TestLoginPage extends BaseTest {

    @Test(dataProvider = "loginDataSuccessful", dataProviderClass = LoginData.class)
    public void verifyLoginSuccessful(User user){
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage= loginPage.performLoginSuccessful(user);
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl,"https://www.saucedemo.com/inventory.html","Khong chuyen toi trang home duoc");
    }
}
