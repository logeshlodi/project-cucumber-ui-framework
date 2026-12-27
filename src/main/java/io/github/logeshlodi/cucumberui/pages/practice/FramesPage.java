package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import java.util.Locale;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Switching into an iframe by id, by name or by element, and back out again.
 *
 * <p>Dec 2026: the frames are those of Selenium's iframes.html (id {@code iframe1}, name
 * {@code iframe1-name}, holding a form with an {@code #email} field) and of the-internet's
 * Nested Frames page ({@code frame-top} holding {@code frame-left}, {@code frame-middle} and
 * {@code frame-right}, next to {@code frame-bottom}).
 */
public final class FramesPage extends BasePage {
    private static final By FORM_FRAME = By.id("iframe1");
    private static final By EMAIL = By.id("email");
    private final WebDriverWait wait;

    public FramesPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    public FramesPage switchToFormFrameBy(String how) {
        switch (how.trim().toLowerCase(Locale.ROOT)) {
            case "id" -> wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("iframe1"));
            case "name" -> wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("iframe1-name"));
            case "element" -> wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(FORM_FRAME));
            default -> throw new IllegalArgumentException("Switch to a frame by id, name or element, not '" + how + "'.");
        }
        return this;
    }

    public FramesPage typeEmail(String email) {
        type(EMAIL, email);
        return this;
    }

    public String emailValue() {
        return visible(EMAIL).getDomProperty("value");
    }

    public String mainPageHeadingAfterLeavingFrames() {
        driver.switchTo().defaultContent();
        return textOf(By.id("iframe_page_heading"));
    }

    /** Two switches: into frame-top, then into frame-middle inside it. */
    public String middleFrameText() {
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-top"));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-middle"));
        return textOf(By.id("content"));
    }

    /** parentFrame() goes up one level only: from frame-middle back to frame-top. */
    public String leftFrameTextOneLevelUp() {
        driver.switchTo().parentFrame();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-left"));
        return textOf(By.tagName("body"));
    }

    /** defaultContent() goes all the way back to the page itself, however deep the frames are. */
    public String bottomFrameTextFromTheTop() {
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-bottom"));
        return textOf(By.tagName("body"));
    }
}
