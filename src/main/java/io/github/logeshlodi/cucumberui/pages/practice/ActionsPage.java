package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

/**
 * Mouse and keyboard gestures through Selenium's {@link Actions} builder (a fluent API).
 *
 * <p>Dec 2026: the locators are those of the live practice pages: the-internet's Hovers
 * ({@code .figure}) and Key Presses ({@code #target}, {@code #result}) pages, and Selenium's
 * mouse_interaction.html ({@code #clickable}, {@code #click-status}, {@code #draggable},
 * {@code #droppable}, {@code #drop-status}).
 */
public final class ActionsPage extends BasePage {
    private static final By FIRST_AVATAR = By.cssSelector(".figure img");
    private static final By FIRST_CAPTION = By.cssSelector(".figure .figcaption h5");
    private static final By CLICKABLE = By.id("clickable");
    private static final By CLICK_STATUS = By.id("click-status");
    private static final By DRAGGABLE = By.id("draggable");
    private static final By DROPPABLE = By.id("droppable");
    private static final By DROP_STATUS = By.id("drop-status");
    private static final By KEY_TARGET = By.id("target");
    private static final By KEY_RESULT = By.id("result");

    public ActionsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    /** The caption is hidden by CSS until the mouse is over the picture. */
    public String hoverFirstAvatarAndReadCaption() {
        new Actions(driver).moveToElement(visible(FIRST_AVATAR)).perform();
        return textOf(FIRST_CAPTION);
    }

    public String doubleClickResult() {
        new Actions(driver).doubleClick(visible(CLICKABLE)).perform();
        return textOf(CLICK_STATUS);
    }

    public String rightClickResult() {
        new Actions(driver).contextClick(visible(CLICKABLE)).perform();
        return textOf(CLICK_STATUS);
    }

    public String shiftAResult() {
        new Actions(driver)
                .click(visible(KEY_TARGET))
                .keyDown(Keys.SHIFT).sendKeys("a").keyUp(Keys.SHIFT)
                .perform();
        return textOf(KEY_RESULT);
    }

    public String dragAndDropResult() {
        new Actions(driver).dragAndDrop(visible(DRAGGABLE), visible(DROPPABLE)).perform();
        return textOf(DROP_STATUS);
    }
}
