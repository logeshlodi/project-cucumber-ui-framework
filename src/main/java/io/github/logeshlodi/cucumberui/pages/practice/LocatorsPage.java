package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

/**
 * Selenium's web form (www.selenium.dev/selenium/web/web-form.html). Dec 2026: the anchor field
 * is the form's Text input; the field below it is the Password input.
 */
public final class LocatorsPage extends BasePage {
    private static final By TEXT_INPUT = By.id("my-text-id");

    public LocatorsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public WebElement find(By locator) {
        return visible(locator);
    }

    /** Selenium 4 relative locator: the nearest input element that sits below the Text input field. */
    public WebElement inputBelowTextInput() {
        visible(TEXT_INPUT);
        return driver.findElement(RelativeLocator.with(By.tagName("input")).below(TEXT_INPUT));
    }
}
