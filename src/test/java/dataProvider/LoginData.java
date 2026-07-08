package dataProvider;

import models.User;
import org.testng.annotations.DataProvider;

public class LoginData {
    @DataProvider(name ="loginDataSuccessful")
    protected Object[][] getLoginUserSuccessful(){
        return new Object[][]{
                {
                    new User("standard_user","secret_sauce","https://www.saucedemo.com/inventory.html")
                }
        };
    }

    @DataProvider(name ="loginDataUnsuccessful")
    protected Object[][] getLoginUserUnsuccessful(){
        return new Object[][]{
                {
                        new User("standard_user","secret_sauce","https://www.saucedemo.com/inventory.html")
                },
                {
                        new User("locked_out_user","secret_sauce","Epic sadface: Sorry, this user has been locked out.")
                },
                {
                        new User("standard_user","123","Epic sadface: Username and password do not match any user in this service")
                },
                {
                        new User("","secret_sauce","Epic sadface: Username is required")
                },
                {
                        new User("standard_user","","Epic sadface: Password is required")
                }
        };
    }
}
