package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object — Signup / Login Page
 *
 * Handles the "New User Signup!" section on the login page.
 * Navigated to via HomePage.clickSignupLogin().
 */
public class SignupLoginPage extends BasePage {

    private static final Logger log = LogManager.getLogger(SignupLoginPage.class);

    // ── Locators — Signup section ─────────────────────────────────
    private final By signupHeading       = By.cssSelector("div.signup-form h2");
    private final By nameInput           = By.cssSelector("input[data-qa='signup-name']");
    private final By emailInput          = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton        = By.cssSelector("button[data-qa='signup-button']");

    // ── Locators — Errors ─────────────────────────────────────────
    private final By duplicateEmailError = By.cssSelector("p[style='color: red;']");

    // ── Constructor ───────────────────────────────────────────────
    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    // ── Verification ──────────────────────────────────────────────

    public boolean isPageLoaded() {
        return isDisplayed(signupHeading);
    }

    public boolean isEmailAlreadyRegisteredErrorVisible() {
        return isDisplayed(duplicateEmailError);
    }

    public String getEmailExistError() {
        return getText(duplicateEmailError);
    }

    // ── Actions ───────────────────────────────────────────────────

    @Step("Enter signup name: {name}")
    public SignupLoginPage enterName(String name) {
        type(nameInput, name);
        log.info("Entered name: {}", name);
        return this;
    }

    @Step("Enter signup email: {email}")
    public SignupLoginPage enterEmail(String email) {
        type(emailInput, email);
        log.info("Entered email: {}", email);
        return this;
    }

    @Step("Click Signup button")
    public AccountInfoPage clickSignup() {
        click(signupButton);
        log.info("Signup button clicked — moving to Account Info page");
        return new AccountInfoPage(driver);
    }
}
