package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Log in and the main menu of the local OrangeHRM 4 copy ({@code orangehrm-classic/}), as in the
 * original 2022 framework: its LoginPage typed into {@code txtUsername} / {@code txtPassword} and
 * its HomePage clicked {@code //a[contains(.,'Directory')]} and {@code //a[contains(.,'Time')]}.
 */
public final class ClassicHomePage extends BasePage {
    private static final By USERNAME = By.id("txtUsername");
    private static final By PASSWORD = By.id("txtPassword");
    private static final By LOGIN_BUTTON = By.id("btnLogin");
    private static final By HEADING = By.id("page-heading");
    private static final By DIRECTORY = By.xpath("//a[contains(.,'Directory')]");
    private static final By TIME = By.xpath("//a[contains(.,'Time')]");

    public ClassicHomePage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    /** Opens the login page, signs in and waits for the Dashboard. */
    public ClassicHomePage logIn(URI loginPage, String username, String password) {
        driver.navigate().to(loginPage.toString());
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
        return this;
    }

    public String heading() {
        return textOf(HEADING);
    }

    public void clickDirectory() {
        click(DIRECTORY);
    }

    public void clickTime() {
        click(TIME);
    }
}
