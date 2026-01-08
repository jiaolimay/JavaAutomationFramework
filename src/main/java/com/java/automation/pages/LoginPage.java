package com.java.automation.pages;

import com.java.automation.base.BasePage;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    private By errorMsg = By.cssSelector(".error-message-container>h3");
    public By getErrorMsg() { return this.errorMsg; }

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("On the login page, enter username: {0} and password: {1}")
    public void login(String user, String pwd) {
        type(usernameField, user);
        type(passwordField, pwd);
        click(loginButton);
    }

}
