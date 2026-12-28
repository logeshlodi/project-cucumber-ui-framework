package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.TimesheetPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/** The original "Verify pending timesheet" steps, word for word, now with real assertions. */
public class TimesheetSteps {
    private final TestContext context;

    public TimesheetSteps(TestContext context) {
        this.context = context;
    }

    @When("the user enters the name as {string}")
    public void theUserEntersTheNameAs(String name) {
        timesheets().enterEmployeeName(name);
    }

    @When("clicks on the View button")
    public void clicksOnTheViewButton() {
        timesheets().clickView();
    }

    @Then("the user should see the message as {string}")
    public void theUserShouldSeeTheMessageAs(String expectedMessage) {
        Assertions.assertEquals(expectedMessage, timesheets().message());
    }

    @Then("the pending timesheet period is {string}")
    public void thePendingTimesheetPeriodIs(String expectedPeriod) {
        Assertions.assertEquals(expectedPeriod, timesheets().firstPendingPeriod());
    }

    private TimesheetPage timesheets() {
        return context.page(TimesheetPage::new);
    }
}
