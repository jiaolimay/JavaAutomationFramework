package com.java.automation.pages;

import com.java.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");


    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public void login(String user, String pwd) {
        type(usernameField, user);
        type(passwordField, pwd);
        click(loginButton);
    }
}
