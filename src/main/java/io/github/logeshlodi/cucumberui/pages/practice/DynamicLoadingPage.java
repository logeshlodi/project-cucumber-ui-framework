package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * the-internet's Dynamic Loading pages (Dec 2026, replacing the practice "Employee Timesheets"
 * page). Example 1 hides "Hello World!" until the loading ends; example 2 only adds it then.
 * {@link BasePage#visible} waits for visibility, which covers both: it keeps polling while the
 * element is missing and while it is hidden.
 */
public final class DynamicLoadingPage extends BasePage {
    private static final By START = By.cssSelector("#start button");
    private static final By GREETING = By.cssSelector("#finish h4");
    private static final By LOADING = By.id("loading");
    private final WebDriverWait wait;

    public DynamicLoadingPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    /** findElements never waits and never throws: an empty list means "not in the page". */
    public List<WebElement> greetingsInPage() {
        visible(START);
        return driver.findElements(GREETING);
    }

    public DynamicLoadingPage start() {
        click(START);
        return this;
    }

    public String greetingAfterWaiting() {
        return textOf(GREETING);
    }

    public boolean loadingIndicatorGone() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(LOADING));
    }
}
