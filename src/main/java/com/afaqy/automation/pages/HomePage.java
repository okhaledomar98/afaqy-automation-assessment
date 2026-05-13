package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final Logger log = LogManager.getLogger(HomePage.class);

    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By loggedInAsText  = By.cssSelector("a b");
    private final By deleteAccountLink = By.cssSelector("a[href='/delete_account']");
    private final By logoutLink      = By.cssSelector("a[href='/logout']");
    private final By homeSlider      = By.id("slider");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Navigate to Signup/Login page")
    public SignupLoginPage clickSignupLogin() {
        click(signupLoginLink);
        log.info("Clicked Signup/Login link");
        return new SignupLoginPage(driver);
    }

    @Step("Logout from website")
    public SignupLoginPage logout() {
        click(logoutLink);
        log.info("Clicked Logout");
        return new SignupLoginPage(driver);
    }

    public boolean isHomePageLoaded() {
        return isDisplayed(homeSlider);
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInAsText);
    }

    public String getLoggedInUsername() {
        return getText(loggedInAsText);
    }

    public boolean isLogoutLinkVisible() {
        return isDisplayed(logoutLink);
    }
}
