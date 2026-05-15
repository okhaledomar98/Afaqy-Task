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

/**
 * Test Class — Sign-up & Sign-out Scenarios
 *
 * TC01: Full signup flow + logout — runs 3 times with different random users.
 * TC02: Duplicate email validation — registers once, tries again with same email.
 */
@Listeners(TestListener.class)
@Epic("User Account Management")
@Feature("Sign-up & Sign-out")
public class SignupTests extends BaseTest {

    // ── Data Provider ─────────────────────────────────────────────
    // Returns 3 unique random users per suite run — no hard-coded values.
    @DataProvider(name = "randomUsers")
    public Object[][] randomUsers() {
        return UserDataGenerator.generateMultiple(3);
    }

    // ─────────────────────────────────────────────────────────────
    // TC01 — Successful Signup + Signout  (runs 3x with diff data)
    // ─────────────────────────────────────────────────────────────
    @Test(
            dataProvider  = "randomUsers",
            description   = "Register a new random user and sign out successfully",
            retryAnalyzer = RetryAnalyzer.class
    )
    @Story("Successful Registration and Logout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Full end-to-end signup + signout flow:
            1. Open automationexercise.com
            2. Click Signup / Login
            3. Enter randomly generated name + email → click Signup
            4. Fill account information (title, password, DOB)
            5. Fill address information (name, company, address, country, mobile)
            6. Verify ACCOUNT CREATED confirmation
            7. Continue to home — verify logged-in username
            8. Logout — verify redirect to Signup/Login page
            """)
    public void tc01_signupAndSignout(SignupUser user) {

        Allure.parameter("Name",  user.getName());
        Allure.parameter("Email", user.getEmail());

        // Step 1 — Verify home page
        Assert.assertTrue(homePage.isHomePageLoaded(),
                "Home page should be visible on launch");

        // Step 2 — Navigate to Signup/Login
        SignupLoginPage signupLoginPage = homePage.clickSignupLogin();
        Assert.assertTrue(signupLoginPage.isPageLoaded(),
                "Signup/Login page should be loaded");

        // Step 3 — Enter name + email, click Signup
        AccountInfoPage accountInfoPage = signupLoginPage
                .enterName(user.getName())
                .enterEmail(user.getEmail())
                .clickSignup();

        Assert.assertTrue(accountInfoPage.isPageLoaded(),
                "Account Information page should appear after entering name/email");

        // Step 4 & 5 — Fill full form and submit
        AccountCreatedPage accountCreatedPage = accountInfoPage.fillFormAndSubmit(user);

        // Step 6 — Verify account created
        Assert.assertTrue(accountCreatedPage.isAccountCreated(),
                "ACCOUNT CREATED confirmation page should be displayed");
        Assert.assertTrue(
                accountCreatedPage.getConfirmationMessage().toUpperCase().contains("ACCOUNT CREATED"),
                "Confirmation heading mismatch. Actual: " + accountCreatedPage.getConfirmationMessage()
        );

        // Step 7 — Continue to home, verify logged-in
        homePage = accountCreatedPage.clickContinue();
        Assert.assertTrue(homePage.isLoggedIn(),
                "User should be logged in after account creation");
        Assert.assertTrue(
                homePage.getLoggedInUsername().contains(user.getName()),
                "Logged-in name mismatch. Actual: " + homePage.getLoggedInUsername()
        );

        // Step 8 — Logout
        SignupLoginPage afterLogout = homePage.logout();
        Assert.assertTrue(afterLogout.isPageLoaded(),
                "User should land on Signup/Login page after logout");
    }

    // ─────────────────────────────────────────────────────────────
    // TC02 — Duplicate Email Validation
    // ─────────────────────────────────────────────────────────────
    @Test(
            description   = "Signup with already-registered email shows error",
            retryAnalyzer = RetryAnalyzer.class
    )
    @Story("Registration Validation — Duplicate Email")
    @Severity(SeverityLevel.NORMAL)
    @Description("Register a user, log out, then try to register again with the same email. Expect a duplicate-email error.")
    public void tc02_duplicateEmailShowsError() {

        SignupUser user = UserDataGenerator.generate();
        Allure.parameter("Email", user.getEmail());

        // ── First registration (should succeed) ───────────────────
        SignupLoginPage signupPage = homePage.clickSignupLogin();
        AccountInfoPage infoPage   = signupPage
                .enterName(user.getName())
                .enterEmail(user.getEmail())
                .clickSignup();

        AccountCreatedPage createdPage = infoPage.fillFormAndSubmit(user);
        Assert.assertTrue(createdPage.isAccountCreated(), "First signup should succeed");

        homePage = createdPage.clickContinue();
        homePage.logout();

        // ── Second registration with same email (should fail) ─────
        SignupLoginPage signupPage2 = homePage.clickSignupLogin();
        signupPage2
                .enterName(user.getName())
                .enterEmail(user.getEmail())
                .clickSignup();

        Assert.assertTrue(
                signupPage2.isEmailAlreadyRegisteredErrorVisible(),
                "Duplicate email error should be visible"
        );
        Assert.assertTrue(
                signupPage2.getEmailExistError().toLowerCase().contains("email address already exist"),
                "Error text mismatch. Actual: " + signupPage2.getEmailExistError()
        );
    }
}
