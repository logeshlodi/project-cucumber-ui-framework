package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * The Employee Timesheets lookup of the original "Verify pending timesheet" scenario, on the local
 * OrangeHRM 4 copy ({@code orangehrm-classic/timesheet.html}). The locators are the original ones.
 */
public final class TimesheetPage extends BasePage {
    private static final By EMPLOYEE_NAME = By.xpath("//input[@placeholder='Type for hints...']");
    private static final By VIEW = By.xpath("//button[@type='submit'][contains(.,'View')]");
    private static final By MESSAGE = By.xpath("//div[@class='message warning']");
    private static final By PENDING_PERIOD = By.cssSelector("#pending-timesheets tbody tr td.period");

    public TimesheetPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public TimesheetPage enterEmployeeName(String name) {
        type(EMPLOYEE_NAME, name);
        return this;
    }

    public TimesheetPage clickView() {
        click(VIEW);
        return this;
    }

    /** Waits for the answer (it comes after a short delay), then returns the warning text. */
    public String message() {
        return textOf(MESSAGE);
    }

    public String firstPendingPeriod() {
        return textOf(PENDING_PERIOD);
    }
}
