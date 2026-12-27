package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * One person's details, read field by field. Dec 2026: the fields are the cells of one row in
 * the second table of the-internet's Data Tables page, which marks each cell with a class.
 */
public final class ProfilePage extends BasePage {
    private static final By ROWS = By.cssSelector("#table2 tbody tr");

    public ProfilePage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    /** The value in the cell with this class (first-name, email, dues, web-site) of the person's row. */
    public String field(String lastName, String cellClass) {
        visible(ROWS);
        WebElement row = driver.findElements(ROWS).stream()
                .filter(candidate -> lastName.equals(candidate.findElement(By.cssSelector("td.last-name")).getText().strip()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No row for " + lastName));
        return row.findElement(By.cssSelector("td." + cellClass)).getText().strip();
    }
}
