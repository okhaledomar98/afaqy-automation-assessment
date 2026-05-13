package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupLoginPage extends BasePage {

    private static final Logger log = LogManager.getLogger(SignupLoginPage.class);

    // ── New User Signup section ──────────────────────────────────
    private final By signupHeading  = By.cssSelector("div.signup-form h2");
    private final By signupName     = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail    = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton   = By.cssSelector("button[data-qa='signup-button']");

    // ── Error ────────────────────────────────────────────────────
    private final By emailExistError = By.cssSelector("p[style='color: red;']");

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return isDisplayed(signupHeading);
    }

    @Step("Enter signup name: {name}")
    public SignupLoginPage enterSignupName(String name) {
        type(signupName, name);
        log.info("Entered signup name: {}", name);
        return this;
    }

    @Step("Enter signup email: {email}")
    public SignupLoginPage enterSignupEmail(String email) {
        type(signupEmail, email);
        log.info("Entered signup email: {}", email);
        return this;
    }

    @Step("Click Signup button")
    public AccountInfoPage clickSignup() {
        click(signupButton);
        log.info("Clicked Signup button");
        return new AccountInfoPage(driver);
    }

    public boolean isEmailAlreadyRegisteredErrorVisible() {
        return isDisplayed(emailExistError);
    }

    public String getEmailExistError() {
        return getText(emailExistError);
    }
}
