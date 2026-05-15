package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object — Account Created Confirmation Page
 *
 * Displayed after a successful account creation.
 * Verifies the "ACCOUNT CREATED!" heading and navigates to the home page.
 */
public class AccountCreatedPage extends BasePage {

    private static final Logger log = LogManager.getLogger(AccountCreatedPage.class);

    // ── Locators ──────────────────────────────────────────────────
    private final By confirmationHeading = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton      = By.cssSelector("a[data-qa='continue-button']");

    // ── Constructor ───────────────────────────────────────────────
    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    // ── Verification ──────────────────────────────────────────────

    public boolean isAccountCreated() {
        return isDisplayed(confirmationHeading);
    }

    public String getConfirmationMessage() {
        return getText(confirmationHeading);
    }

    // ── Actions ───────────────────────────────────────────────────

    @Step("Click Continue — go to Home page")
    public HomePage clickContinue() {
        clickWithJs(continueButton);
        log.info("Clicked Continue — navigating to Home page as logged-in user");
        return new HomePage(driver);
    }
}
