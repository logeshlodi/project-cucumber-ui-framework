package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * JavascriptExecutor for the few things WebDriver does not do directly. Prefer real user
 * actions: a JavaScript click skips the checks a user's click goes through (visibility,
 * overlapping elements), so it can pass a test that a real user would fail.
 *
 * <p>Dec 2026: the page is Selenium's web form. Its Submit button opens submitted-form.html,
 * which says "Received!" in {@code #message}; its read-only field is {@code my-readonly}.
 */
public final class JavaScriptPage extends BasePage {
    private static final By SUBMIT = By.cssSelector("button[type='submit']");

    public JavaScriptPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public JavaScriptPage scrollToSubmitAndClickIt() {
        WebElement submit = driver.findElement(SUBMIT);
        javaScriptExecutor().executeScript("arguments[0].scrollIntoView({block: 'center'});", submit);
        click(SUBMIT);
        return this;
    }

    public String submittedMessage() {
        return textOf(By.id("message"));
    }

    public String readOnlyValueReadByJavaScript() {
        return (String) javaScriptExecutor().executeScript("return document.querySelector(\"input[name='my-readonly']\").value;");
    }

    public String pageTitleReadByJavaScript() {
        return (String) javaScriptExecutor().executeScript("return document.title;");
    }

    private JavascriptExecutor javaScriptExecutor() {
        return (JavascriptExecutor) driver;
    }
}
