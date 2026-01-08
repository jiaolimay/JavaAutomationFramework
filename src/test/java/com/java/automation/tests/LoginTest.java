package com.java.automation.tests;

import com.java.automation.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.java.automation.pages.LoginPage;
import com.java.automation.utils.ConfigReader;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testMultipleLogins(String user, String pwd) throws InterruptedException {
        String url = ConfigReader.getProperty("url");
        driver.get(url);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user, pwd);
        System.out.println("testing: " + user);
        Thread.sleep(5000);

        if (user.equals("standard_user")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html2"));
        } else if (user.equals("locked_out_user")) {
            String error = loginPage.get_text(loginPage.getErrorMsg());
            Assert.assertTrue(error.contains("this user has been locked out"));
        }
    }
}
