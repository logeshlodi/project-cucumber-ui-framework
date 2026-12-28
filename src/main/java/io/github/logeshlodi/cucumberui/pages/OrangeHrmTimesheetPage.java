package io.github.logeshlodi.cucumberui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Time, Employee Timesheets on the live OrangeHRM 5 demo: the 2022 "Verify pending timesheet"
 * flow on today's site. Employee Name is an autocomplete; a name typed but not picked from the
 * suggestions is rejected with a message under the field.
 */
public final class OrangeHrmTimesheetPage extends BasePage {
    private static final String EMPLOYEE_NAME_GROUP =
            "//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]";
    private static final By EMPLOYEE_NAME = By.xpath(EMPLOYEE_NAME_GROUP + "//input");
    private static final By EMPLOYEE_NAME_ERROR =
            By.xpath(EMPLOYEE_NAME_GROUP + "//span[contains(@class,'oxd-input-field-error-message')]");
    private static final By VIEW = By.cssSelector("button[type='submit']");

    public OrangeHrmTimesheetPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public OrangeHrmTimesheetPage enterEmployeeName(String name) {
        type(EMPLOYEE_NAME, name);
        return this;
    }

    public OrangeHrmTimesheetPage clickView() {
        click(VIEW);
        return this;
    }

    public String employeeNameError() {
        return textOf(EMPLOYEE_NAME_ERROR);
    }
}
