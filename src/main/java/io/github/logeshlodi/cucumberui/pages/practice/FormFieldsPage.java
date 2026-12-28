package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * The fields of Selenium's web form that need more than {@code sendKeys}, and the multiple
 * select on Selenium's selectPage.html.
 *
 * <p>Dec 2026: added for full control coverage. Locators are the live pages' own: the web form's
 * field names ({@code my-password}, {@code my-textarea}, {@code my-datalist}, {@code my-colors},
 * {@code my-date}, {@code my-range}, {@code my-disabled}, {@code my-readonly}) and the
 * multiple select {@code #selectWithMultipleEqualsMultiple}.
 */
public final class FormFieldsPage extends BasePage {
    private static final Map<String, String> FIELD_NAMES = Map.of(
            "password", "my-password",
            "text area", "my-textarea",
            "datalist", "my-datalist",
            "colour", "my-colors",
            "date", "my-date",
            "range", "my-range");
    private static final By CHEESES = By.id("selectWithMultipleEqualsMultiple");

    public FormFieldsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public FormFieldsPage fill(String field, String value) {
        By locator = By.name(nameOf(field));
        switch (field) {
            // The colour dialog belongs to the browser, not the page: set the value and fire the events.
            case "colour" -> ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1];"
                            + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                            + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                    visible(locator), value);
            case "date" -> {
                type(locator, value);
                // The live page's calendar pops up over the form; Escape closes it.
                visible(locator).sendKeys(Keys.ESCAPE);
            }
            // A datalist only suggests values: typing one is what a user does.
            default -> type(locator, value);
        }
        return this;
    }

    /** A range input moves with the arrow keys, one step per press. */
    public FormFieldsPage moveRange(int steps) {
        WebElement slider = visible(By.name("my-range"));
        for (int i = 0; i < steps; i++) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }
        return this;
    }

    /** What the field holds now ({@code getDomProperty}), not what the HTML said ({@code getDomAttribute}). */
    public String valueOf(String field) {
        return driver.findElement(By.name(nameOf(field))).getDomProperty("value");
    }

    public boolean disabledInputIsEnabled() {
        return visible(By.name("my-disabled")).isEnabled();
    }

    /** Types into the read-only input and returns what it holds afterwards. */
    public String readOnlyValueAfterTyping(String text) {
        WebElement readOnly = visible(By.name("my-readonly"));
        readOnly.sendKeys(text);
        return readOnly.getDomProperty("value");
    }

    public boolean cheeseListTakesSeveral() {
        return cheeses().isMultiple();
    }

    public FormFieldsPage pickCheeses(List<String> names) {
        Select list = cheeses();
        names.forEach(list::selectByVisibleText);
        return this;
    }

    public FormFieldsPage clearCheeses() {
        // deselectAll() only works on a list that takes several choices; on a single select it throws.
        cheeses().deselectAll();
        return this;
    }

    public List<String> chosenCheeses() {
        return cheeses().getAllSelectedOptions().stream().map(WebElement::getText).map(String::strip).toList();
    }

    private Select cheeses() {
        return new Select(visible(CHEESES));
    }

    private static String nameOf(String field) {
        String name = FIELD_NAMES.get(field);
        if (name == null) {
            throw new IllegalArgumentException("No such field in this lesson: " + field + ". Use one of " + FIELD_NAMES.keySet());
        }
        return name;
    }
}
