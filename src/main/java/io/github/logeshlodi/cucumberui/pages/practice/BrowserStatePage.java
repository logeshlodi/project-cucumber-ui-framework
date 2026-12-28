package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import java.util.Optional;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * What the browser keeps for a site: cookies (Selenium's {@code manage()} commands), local
 * storage (no Selenium command, so a short script), and screenshots of the page and of one element.
 *
 * <p>Dec 2026: added for full control coverage. Any page works; the lesson uses Selenium's web form.
 */
public final class BrowserStatePage extends BasePage {
    public BrowserStatePage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public BrowserStatePage addCookie(String name, String value) {
        driver.manage().addCookie(new Cookie(name, value));
        return this;
    }

    public Optional<String> cookie(String name) {
        return Optional.ofNullable(driver.manage().getCookieNamed(name)).map(Cookie::getValue);
    }

    public BrowserStatePage deleteCookie(String name) {
        driver.manage().deleteCookieNamed(name);
        return this;
    }

    public BrowserStatePage store(String key, String value) {
        ((JavascriptExecutor) driver).executeScript("localStorage.setItem(arguments[0], arguments[1])", key, value);
        return this;
    }

    public Object stored(String key) {
        return ((JavascriptExecutor) driver).executeScript("return localStorage.getItem(arguments[0])", key);
    }

    public BrowserStatePage reload() {
        driver.navigate().refresh();
        visible(By.tagName("body"));
        return this;
    }

    public byte[] pageScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    /** A WebElement can take a picture of itself. */
    public byte[] textInputScreenshot() {
        return visible(By.name("my-text")).getScreenshotAs(OutputType.BYTES);
    }
}
