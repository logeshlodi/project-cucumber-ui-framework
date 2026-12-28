package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import io.github.logeshlodi.cucumberui.utilities.DropdownStrategy;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * The Directory search of the original "Verify CEO name" scenario, on the local OrangeHRM 4 copy
 * ({@code orangehrm-classic/directory.html}). The locators are the original ones:
 * {@code searchDirectory_job_title}, {@code searchBtn} and {@code //ul/li/b} for the name.
 */
public final class DirectoryPage extends BasePage {
    private static final By JOB_TITLE = By.id("searchDirectory_job_title");
    private static final By SEARCH = By.id("searchBtn");
    private static final By NAME = By.xpath("//ul/li/b");
    private static final By EMPTY_STATE = By.id("no-records");

    public DirectoryPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    /** Picks a job title by visible text, value or index, like the original CommonUtils.selectFromDropDown. */
    public DirectoryPage selectJobTitle(String option, DropdownStrategy strategy) {
        select(JOB_TITLE, strategy, option);
        return this;
    }

    public DirectoryPage clickSearch() {
        click(SEARCH);
        return this;
    }

    /** Waits for the search to answer, then returns the first person listed. */
    public String personName() {
        return textOf(NAME);
    }

    public String emptyStateMessage() {
        return textOf(EMPTY_STATE);
    }
}
