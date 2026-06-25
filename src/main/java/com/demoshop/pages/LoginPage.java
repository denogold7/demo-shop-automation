package com.demoshop.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {

    private static final String URL = "/login";

    private static final String EMAIL_INPUT = "input#Email";
    private static final String PASSWORD_INPUT = "input#Password";
    private static final String REMEMBER_ME = "input#RememberMe";
    private static final String LOGIN_BUTTON = "input[value='Log in']";
    private static final String FORGOT_PASSWORD = "a[href='/passwordrecovery']";
    private static final String REGISTER_NEW_USER = "input[value='Register']";
    private static final String LOGIN_ERROR = "div.validation-summary-errors";
    private static final String LOGIN_FAILED_MSG = "//div[contains(@class,'validation-summary-errors')]//span";

    public LoginPage(Page page) {
        super(page);
    }

    @Override
    protected String getPageUrl() {
        return URL;
    }

    @Step("Enter email: {email}")
    public LoginPage enterEmail(String email) {
        actions.fill(EMAIL_INPUT, email);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        actions.fill(PASSWORD_INPUT, password);
        return this;
    }

    @Step("Check Remember Me")
    public LoginPage checkRememberMe() {
        actions.check(REMEMBER_ME);
        return this;
    }

    @Step("Click Login button")
    public HomePage clickLogin() {
        actions.click(LOGIN_BUTTON);
        wait.forPageLoad();
        return new HomePage(page);
    }

    @Step("Login with credentials")
    public HomePage loginAs(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        return clickLogin();
    }

    @Step("Click Register new user link")
    public RegisterPage clickRegisterNewUser() {
        actions.click(REGISTER_NEW_USER);
        wait.forPageLoad();
        return new RegisterPage(page);
    }

    public boolean isLoginErrorVisible() {
        return actions.isVisible(LOGIN_ERROR);
    }

    public String getLoginErrorMessage() {
        if (actions.isVisible(LOGIN_FAILED_MSG)) {
            return actions.getText(LOGIN_FAILED_MSG);
        }
        return "";
    }
}
