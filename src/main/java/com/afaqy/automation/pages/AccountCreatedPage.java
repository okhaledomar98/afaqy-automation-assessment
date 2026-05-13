package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPage extends BasePage {

    private static final Logger log = LogManager.getLogger(AccountCreatedPage.class);

    private final By accountCreatedHeading = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton        = By.cssSelector("a[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreated() {
        return isDisplayed(accountCreatedHeading);
    }

    public String getConfirmationMessage() {
        return getText(accountCreatedHeading);
    }

    @Step("Click Continue after account creation")
    public HomePage clickContinue() {
        click(continueButton);
        log.info("Clicked Continue on Account Created page");
        return new HomePage(driver);
    }
}
