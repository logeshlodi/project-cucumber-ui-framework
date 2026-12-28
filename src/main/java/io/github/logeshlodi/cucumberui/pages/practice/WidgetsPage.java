package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Widgets built from divs and lists, on jQuery UI's demo pages: a date picker, an autocomplete,
 * a select menu, a menu with submenus, a tooltip and a modal dialog.
 *
 * <p>Dec 2026: added for full control coverage. The locators are jQuery UI's own classes and ids
 * ({@code #ui-datepicker-div}, {@code .ui-autocomplete}, {@code #speed-button}, {@code #menu},
 * {@code .ui-tooltip}, {@code .ui-dialog}), which the local copies in practice-site/jqueryui keep.
 */
public final class WidgetsPage extends BasePage {
    private final WebDriverWait wait;

    public WidgetsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    /** Opens the calendar, clicks the day, and returns what the field holds. */
    public String pickDay(int day) {
        click(By.id("datepicker"));
        click(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//a[text()='" + day + "']"));
        return driver.findElement(By.id("datepicker")).getDomProperty("value");
    }

    public String autocomplete(String typed, String suggestion) {
        visible(By.id("tags")).sendKeys(typed);
        click(By.xpath("//ul[contains(@class,'ui-autocomplete')]//div[text()='" + suggestion + "']"));
        return driver.findElement(By.id("tags")).getDomProperty("value");
    }

    /** The real select is hidden; the span and list that replace it are what the user clicks. */
    public String chooseSpeed(String option) {
        click(By.id("speed-button"));
        click(By.xpath("//ul[@id='speed-menu']//div[text()='" + option + "']"));
        return textOf(By.cssSelector("#speed-button .ui-selectmenu-text"));
    }

    public WidgetsPage hoverOverMenuItem(String item) {
        new Actions(driver).moveToElement(visible(menuItem(item))).perform();
        return this;
    }

    public boolean menuItemIsShown(String item) {
        return visible(menuItem(item)).isDisplayed();
    }

    public WidgetsPage hoverOver(By target) {
        new Actions(driver).moveToElement(visible(target)).perform();
        return this;
    }

    /** The mouse may cross another element with a tooltip on its way, so wait for the one with this text. */
    public boolean tooltipIsShown(String text) {
        return wait.until(d -> d.findElements(By.cssSelector(".ui-tooltip")).stream()
                .anyMatch(tip -> tip.isDisplayed() && tip.getText().strip().equals(text)));
    }

    public String dialogTitle() {
        return textOf(By.cssSelector(".ui-dialog .ui-dialog-title"));
    }

    public boolean overlayIsShown() {
        return visible(By.cssSelector(".ui-widget-overlay")).isDisplayed();
    }

    public WidgetsPage pressInDialog(String button) {
        click(By.xpath("//div[contains(@class,'ui-dialog-buttonset')]/button[text()='" + button + "']"));
        return this;
    }

    public boolean dialogIsClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ui-dialog")));
    }

    private static By menuItem(String text) {
        return By.xpath("//ul[@id='menu']//div[@role='menuitem'][normalize-space()='" + text + "']");
    }
}
