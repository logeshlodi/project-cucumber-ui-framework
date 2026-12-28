package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Content that comes and goes: the-internet's Dynamic Controls, Entry Ad and Infinite Scroll pages.
 *
 * <p>Dec 2026: added for full control coverage. Each method waits for the condition the user
 * would wait for (a message, an enabled field, a modal, new paragraphs), never for a fixed time.
 */
public final class DynamicContentPage extends BasePage {
    private static final By CHECKBOX = By.id("checkbox");
    private static final By MESSAGE = By.id("message");
    private static final By TEXT_FIELD = By.cssSelector("#input-example input");
    private static final By MODAL = By.id("modal");
    private static final By PARAGRAPHS = By.cssSelector(".jscroll-added");

    private final WebDriverWait wait;

    public DynamicContentPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    /** Presses Remove and returns the message the page shows once the check box is gone. */
    public String removeCheckbox() {
        click(By.xpath("//form[@id='checkbox-example']/button[normalize-space()='Remove']"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CHECKBOX));
        return textOf(MESSAGE);
    }

    public boolean checkboxIsInPage() {
        return !driver.findElements(CHECKBOX).isEmpty();
    }

    public DynamicContentPage enableTextField() {
        click(By.xpath("//form[@id='input-example']/button[normalize-space()='Enable']"));
        return this;
    }

    /** Waits until the field can be used, types, and returns what it holds. */
    public String typeIntoTextField(String text) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(TEXT_FIELD));
        field.sendKeys(text);
        return field.getDomProperty("value");
    }

    public String modalTitle() {
        return visible(MODAL).findElement(By.cssSelector(".modal-title")).getText().strip();
    }

    /** The modal fades in, so a click while it moves can miss: click again until it is gone. */
    public DynamicContentPage closeModal() {
        wait.until(d -> {
            d.findElement(By.xpath("//div[@id='modal']//div[@class='modal-footer']/p[text()='Close']")).click();
            return !d.findElement(MODAL).isDisplayed();
        });
        return this;
    }

    public boolean modalIsShown() {
        return driver.findElement(MODAL).isDisplayed();
    }

    public int paragraphCount() {
        return driver.findElements(PARAGRAPHS).size();
    }

    /** Scrolls to the end again on every try, because the page only loads more after a scroll near the end. */
    public int scrollUntilMoreThan(int paragraphs) {
        wait.until(d -> {
            ((JavascriptExecutor) d).executeScript("window.scrollTo(0, document.body.scrollHeight)");
            return d.findElements(PARAGRAPHS).size() > paragraphs;
        });
        return paragraphCount();
    }

    public int waitForFirstParagraphs() {
        wait.until(ExpectedConditions.presenceOfElementLocated(PARAGRAPHS));
        return paragraphCount();
    }
}
