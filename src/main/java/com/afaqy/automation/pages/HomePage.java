package com.afaqy.automation.pages;

import com.afaqy.automation.core.BasePage;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object — Home Page (https://automationexercise.com)
 *
 * Entry point of the application.
 * Provides navigation to Signup/Login and Logout actions.
 */
public class HomePage extends BasePage {

    private static final Logger log = LogManager.getLogger(HomePage.class);

    // ── Locators ──────────────────────────────────────────────────
    private final By homeSlider      = By.id("slider");
    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By logoutLink      = By.cssSelector("a[href='/logout']");
    private final By loggedInAsText  = By.cssSelector("li a b");

    // ── Constructor ───────────────────────────────────────────────
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ── Verification ──────────────────────────────────────────────

    public boolean isHomePageLoaded() {
        return isDisplayed(homeSlider);
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInAsText);
    }

    public boolean isLogoutLinkVisible() {
        return isDisplayed(logoutLink);
    }

    public String getLoggedInUsername() {
        return getText(loggedInAsText);
    }

    // ── Actions ───────────────────────────────────────────────────

    @Step("Click Signup / Login")
    public SignupLoginPage clickSignupLogin() {
        click(signupLoginLink);
        log.info("Navigated to Signup/Login page");
        return new SignupLoginPage(driver);
    }

    @Step("Click Logout")
    public SignupLoginPage logout() {
        click(logoutLink);
        log.info("User logged out successfully");
        return new SignupLoginPage(driver);
    }
}
