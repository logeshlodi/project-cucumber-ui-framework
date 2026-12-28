package io.github.logeshlodi.cucumberui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * The Directory search of the live OrangeHRM 5 demo: the 2022 "Verify CEO name" flow on today's
 * site. Job Title is a drop-down built from divs, so Selenium's Select class cannot drive it:
 * click it open, then click the option (role="option") with the wanted text.
 */
public final class OrangeHrmDirectoryPage extends BasePage {
    private static final By JOB_TITLE = By.xpath(
            "//label[normalize-space()='Job Title']/ancestor::div[contains(@class,'oxd-input-group')]"
                    + "//div[contains(@class,'oxd-select-text')]");
    private static final By SEARCH = By.cssSelector("button[type='submit']");
    private static final By RECORDS_FOUND = By.xpath("//span[contains(normalize-space(),'Found')]");

    public OrangeHrmDirectoryPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public OrangeHrmDirectoryPage selectJobTitle(String jobTitle) {
        click(JOB_TITLE);
        click(By.xpath("//*[@role='option'][normalize-space()=\"" + jobTitle + "\"]"));
        return this;
    }

    /** The text in the Job Title box, which shows the chosen option. */
    public String selectedJobTitle() {
        return textOf(JOB_TITLE);
    }

    public OrangeHrmDirectoryPage search() {
        click(SEARCH);
        return this;
    }

    /** "(n) Records Found" or "No Records Found": the demo's people change, so the count is not fixed. */
    public String recordsFound() {
        return textOf(RECORDS_FOUND);
    }
}
