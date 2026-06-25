package com.demoshop.pages;

import com.demoshop.domain.User;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class RegisterPage extends BasePage {

    private static final String URL = "/register";

    private static final String GENDER_MALE = "input#gender-male";
    private static final String GENDER_FEMALE = "input#gender-female";
    private static final String FIRST_NAME = "input#FirstName";
    private static final String LAST_NAME = "input#LastName";
    private static final String EMAIL = "input#Email";
    private static final String PASSWORD = "input#Password";
    private static final String CONFIRM_PASSWORD = "input#ConfirmPassword";
    private static final String REGISTER_BUTTON = "input#register-button";
    private static final String RESULT = "div.result";
    private static final String CONTINUE_BUTTON = "input[value='Continue']";
    private static final String VALIDATION_ERROR = "span.field-validation-error";
    private static final String SUMMARY_ERROR = "div.validation-summary-errors";

    public RegisterPage(Page page) {
        super(page);
    }

    @Override
    protected String getPageUrl() {
        return URL;
    }

    @Step("Select gender: {gender}")
    public RegisterPage selectGender(User.Gender gender) {
        if (gender == User.Gender.MALE) {
            actions.check(GENDER_MALE);
        } else {
            actions.check(GENDER_FEMALE);
        }
        return this;
    }

    @Step("Enter first name: {firstName}")
    public RegisterPage enterFirstName(String firstName) {
        actions.fill(FIRST_NAME, firstName);
        return this;
    }

    @Step("Enter last name: {lastName}")
    public RegisterPage enterLastName(String lastName) {
        actions.fill(LAST_NAME, lastName);
        return this;
    }

    @Step("Enter email: {email}")
    public RegisterPage enterEmail(String email) {
        actions.fill(EMAIL, email);
        return this;
    }

    @Step("Enter password")
    public RegisterPage enterPassword(String password) {
        actions.fill(PASSWORD, password);
        actions.fill(CONFIRM_PASSWORD, password);
        return this;
    }

    @Step("Click Register button")
    public RegisterPage clickRegister() {
        actions.click(REGISTER_BUTTON);
        return this;
    }

    @Step("Register a new user")
    public RegisterPage registerUser(User user) {
        selectGender(user.getGender());
        enterFirstName(user.getFirstName());
        enterLastName(user.getLastName());
        enterEmail(user.getEmail());
        enterPassword(user.getPassword());
        return clickRegister();
    }

    public String getSuccessMessage() {
        wait.forElementVisible(RESULT);
        return page.textContent(RESULT).trim();
    }

    @Step("Click Continue after registration")
    public HomePage clickContinue() {
        actions.click(CONTINUE_BUTTON);
        wait.forPageLoad();
        return new HomePage(page);
    }

    public boolean isValidationErrorVisible() {
        return actions.isVisible(VALIDATION_ERROR) || actions.isVisible(SUMMARY_ERROR);
    }

    public String getValidationError() {
        if (actions.isVisible(VALIDATION_ERROR)) {
            return actions.getText(VALIDATION_ERROR);
        }
        if (actions.isVisible(SUMMARY_ERROR)) {
            return actions.getText(SUMMARY_ERROR);
        }
        return "";
    }
}
