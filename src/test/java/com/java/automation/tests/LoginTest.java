package com.java.automation.tests;

import com.java.automatio.base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.java.automation.pages.LoginPage;
import com.java.automation.utils.ConfigReader;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"wrong_user", "wrong_password"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testMultipleLogins(String user, String pwd) throws InterruptedException {
        String url = ConfigReader.getProperty("url");
        driver.get(url);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user, pwd);

        System.out.println("testing: " + user);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
