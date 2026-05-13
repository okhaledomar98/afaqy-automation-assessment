package com.afaqy.automation.tests.signup;

import com.afaqy.automation.core.BaseTest;
import com.afaqy.automation.data.SignupUser;
import com.afaqy.automation.data.UserDataGenerator;
import com.afaqy.automation.listeners.RetryAnalyzer;
import com.afaqy.automation.listeners.TestListener;
import com.afaqy.automation.pages.AccountCreatedPage;
import com.afaqy.automation.pages.AccountInfoPage;
import com.afaqy.automation.pages.SignupLoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
@Epic("User Account Management")
@Feature("Sign-up & Sign-out")
public class SignupTests extends BaseTest {

    // ── Data Provider ────────────────────────────────────────────
    // Generates 3 unique random users per suite run — no hard-coded values.
    @DataProvider(name = "randomUsers")
    public Object[][] randomUsers() {
        return UserDataGenerator.generateMultiple(3);
    }

    // ── TC01 — Full Sign-up then Sign-out (data-driven) ──────────

    @Test(
            dataProvider = "randomUsers",
            description  = "Register a new user and sign out successfully",
            retryAnalyzer = RetryAnalyzer.class
    )
    @Story("Successful Registration and Logout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Opens automationexercise.com, signs up with randomly generated user data, verifies account creation, then logs out.")
    public void tc01_signupAndSignout(SignupUser user) {

        Allure.parameter("User Name",  user.getName());
        Allure.parameter("User Email", user.getEmail());

        // ── Step 1: Open site & go to Signup/Login ───────────────
        Assert.assertTrue(homePage.isHomePageLoaded(),
                "Home page should be loaded");

        SignupLoginPage signupLoginPage = homePage.clickSignupLogin();
        Assert.assertTrue(signupLoginPage.isPageLoaded(),
                "Signup/Login page should be loaded");

        // ── Step 2: Enter name + email, click Signup ─────────────
        AccountInfoPage accountInfoPage = signupLoginPage
                .enterSignupName(user.getName())
                .enterSignupEmail(user.getEmail())
                .clickSignup();

        Assert.assertTrue(accountInfoPage.isPageLoaded(),
                "Account Information page should be loaded after entering name/email");

        // ── Step 3: Fill account & address information ────────────
        AccountCreatedPage accountCreatedPage = accountInfoPage.fillFormAndSubmit(user);

        Assert.assertTrue(accountCreatedPage.isAccountCreated(),
                "Account Created confirmation page should be displayed");

        String confirmation = accountCreatedPage.getConfirmationMessage();
        Assert.assertTrue(
                confirmation.toUpperCase().contains("ACCOUNT CREATED"),
                "Confirmation message should say 'ACCOUNT CREATED'. Actual: " + confirmation
        );

        // ── Step 4: Continue to home page ────────────────────────
        homePage = accountCreatedPage.clickContinue();

        Assert.assertTrue(homePage.isLoggedIn(),
                "User should be logged in after account creation");

        Assert.assertTrue(
                homePage.getLoggedInUsername().contains(user.getName()),
                "Logged-in username should match registered name. Actual: " + homePage.getLoggedInUsername()
        );

        // ── Step 5: Sign out ─────────────────────────────────────
        signupLoginPage = homePage.logout();

        Assert.assertTrue(signupLoginPage.isPageLoaded(),
                "User should be redirected to Signup/Login page after logout");
    }

    // ── TC02 — Signup with already-registered email ──────────────

    @Test(
            description  = "Signup with an already registered email shows error",
            retryAnalyzer = RetryAnalyzer.class
    )
    @Story("Registration Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Attempt to sign up twice with the same email and verify the duplicate-email error is shown.")
    public void tc02_duplicateEmailShowsError() {

        SignupUser user = UserDataGenerator.generate();

        // ── First registration ───────────────────────────────────
        SignupLoginPage signupPage = homePage.clickSignupLogin();
        AccountInfoPage infoPage   = signupPage
                .enterSignupName(user.getName())
                .enterSignupEmail(user.getEmail())
                .clickSignup();

        AccountCreatedPage createdPage = infoPage.fillFormAndSubmit(user);
        Assert.assertTrue(createdPage.isAccountCreated(), "First signup should succeed");

        homePage = createdPage.clickContinue();
        homePage.logout();

        // ── Second registration with same email ──────────────────
        SignupLoginPage signupPage2 = homePage.clickSignupLogin();
        signupPage2
                .enterSignupName(user.getName())
                .enterSignupEmail(user.getEmail())
                .clickSignup();

        Assert.assertTrue(
                signupPage2.isEmailAlreadyRegisteredErrorVisible(),
                "Error message should appear for duplicate email"
        );

        String errorText = signupPage2.getEmailExistError();
        Assert.assertTrue(
                errorText.toLowerCase().contains("email address already exist"),
                "Error message text mismatch. Actual: " + errorText
        );
    }
}
