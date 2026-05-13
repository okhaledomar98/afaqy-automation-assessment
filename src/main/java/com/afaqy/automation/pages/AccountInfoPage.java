package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import com.afaqy.automation.data.SignupUser;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountInfoPage extends BasePage {

    private static final Logger log = LogManager.getLogger(AccountInfoPage.class);

    // ── Account Information ──────────────────────────────────────
    private final By pageHeading      = By.cssSelector("h2.title b");
    private final By titleMr          = By.id("id_gender1");
    private final By titleMrs         = By.id("id_gender2");
    private final By passwordInput    = By.id("password");
    private final By dayDropdown      = By.id("days");
    private final By monthDropdown    = By.id("months");
    private final By yearDropdown     = By.id("years");
    private final By newsletterCheck  = By.id("newsletter");
    private final By specialOffersChk = By.id("optin");

    // ── Address Information ──────────────────────────────────────
    private final By firstNameInput   = By.id("first_name");
    private final By lastNameInput    = By.id("last_name");
    private final By companyInput     = By.id("company");
    private final By address1Input    = By.id("address1");
    private final By address2Input    = By.id("address2");
    private final By countryDropdown  = By.id("country");
    private final By stateInput       = By.id("state");
    private final By cityInput        = By.id("city");
    private final By zipcodeInput     = By.id("zipcode");
    private final By mobileInput      = By.id("mobile_number");

    // ── Submit ───────────────────────────────────────────────────
    private final By createAccountBtn = By.cssSelector("button[data-qa='create-account']");

    public AccountInfoPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return isDisplayed(pageHeading);
    }

    @Step("Fill full registration form")
    public AccountCreatedPage fillFormAndSubmit(SignupUser user) {
        selectTitle(user.getTitle());
        type(passwordInput, user.getPassword());
        selectByValue(dayDropdown, user.getDay());
        selectByVisibleText(monthDropdown, user.getMonth());
        selectByValue(yearDropdown, user.getYear());

        if (user.isNewsletter()     && !isSelected(newsletterCheck))  clickWithJs(newsletterCheck);
        if (user.isSpecialOffers()  && !isSelected(specialOffersChk)) clickWithJs(specialOffersChk);

        type(firstNameInput,  user.getFirstName());
        type(lastNameInput,   user.getLastName());
        type(companyInput,    user.getCompany());
        type(address1Input,   user.getAddress1());
        type(address2Input,   user.getAddress2());
        selectByVisibleText(countryDropdown, user.getCountry());
        type(stateInput,      user.getState());
        type(cityInput,       user.getCity());
        type(zipcodeInput,    user.getZipcode());
        type(mobileInput,     user.getMobileNumber());

        log.info("Form filled — submitting account creation");
        scrollToElement(createAccountBtn);
        click(createAccountBtn);
        return new AccountCreatedPage(driver);
    }

    private void selectTitle(String title) {
        if ("Mrs".equalsIgnoreCase(title)) {
            clickWithJs(titleMrs);
        } else {
            clickWithJs(titleMr);
        }
        log.info("Selected title: {}", title);
    }
}
