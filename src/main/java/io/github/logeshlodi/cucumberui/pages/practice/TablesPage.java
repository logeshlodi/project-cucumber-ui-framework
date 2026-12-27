package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Reads an HTML table into a list of rows keyed by column header. Dec 2026: the table is the
 * first one on the-internet's Data Tables page ({@code #table1}); a row is named by its
 * "Last Name" cell.
 */
public final class TablesPage extends BasePage {
    private static final By TABLE = By.id("table1");
    private static final String ROW_NAME_COLUMN = "Last Name";

    public TablesPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public List<Map<String, String>> rows() {
        WebElement table = visible(TABLE);
        List<String> headers = table.findElements(By.cssSelector("thead th")).stream()
                .map(header -> header.getText().strip())
                .toList();
        return table.findElements(By.cssSelector("tbody tr")).stream()
                .map(row -> {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    Map<String, String> values = new LinkedHashMap<>();
                    for (int i = 0; i < headers.size(); i++) {
                        values.put(headers.get(i), cells.get(i).getText().strip());
                    }
                    return values;
                })
                .toList();
    }

    /** The rows, keeping only the named columns, in the table's order. */
    public List<Map<String, String>> rows(List<String> columns) {
        return rows().stream()
                .map(row -> {
                    Map<String, String> kept = new LinkedHashMap<>();
                    columns.forEach(column -> kept.put(column, row.get(column)));
                    return kept;
                })
                .toList();
    }

    public String cell(String rowName, String column) {
        return rows().stream()
                .filter(row -> rowName.equals(row.get(ROW_NAME_COLUMN)))
                .map(row -> row.get(column))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No row named " + rowName));
    }
}
