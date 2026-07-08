package tests;

import bases.BaseTest;
import dataProvider.LoginData;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class TestHomePage extends BaseTest {

    @Test(dataProvider = "loginDataSuccessful", dataProviderClass = LoginData.class)
    public void countProduct(User user){
        LoginPage loginPage = new LoginPage(driver);
        pages.HomePage homePage= loginPage.performLoginSuccessful(user);
        int count = homePage.countProduct();
        Assert.assertEquals(count,6,"Dem khong dung");
    }
}
