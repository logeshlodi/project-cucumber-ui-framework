package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.OrangeHrmDirectoryPage;
import io.github.logeshlodi.cucumberui.pages.OrangeHrmMenuPage;
import io.github.logeshlodi.cucumberui.pages.OrangeHrmTimesheetPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/**
 * The two 2022 flows (Directory search and Employee Timesheets) on the live OrangeHRM 5 demo.
 * The demo's people and timesheets change every day, so these steps check that each flow works,
 * not a particular name: the local copy in 14-forms-dropdowns and 06-waits checks the names.
 */
public class OrangeHrmMenuSteps {
    private final TestContext context;

    public OrangeHrmMenuSteps(TestContext context) {
        this.context = context;
    }

    @When("the user opens {string} from the OrangeHRM menu")
    public void theUserOpensFromTheOrangeHrmMenu(String menuItem) {
        menu().open(menuItem);
    }

    @Then("the OrangeHRM page header is {string}")
    public void theOrangeHrmPageHeaderIs(String expected) {
        Assertions.assertEquals(expected, menu().header());
    }

    @When("the user picks the OrangeHRM job title {string}")
    public void theUserPicksTheOrangeHrmJobTitle(String jobTitle) {
        OrangeHrmDirectoryPage directory = directory().selectJobTitle(jobTitle);
        Assertions.assertEquals(jobTitle, directory.selectedJobTitle());
    }

    @When("the user searches the OrangeHRM directory")
    public void theUserSearchesTheOrangeHrmDirectory() {
        directory().search();
    }

    @Then("the OrangeHRM directory says how many records were found")
    public void theOrangeHrmDirectorySaysHowManyRecordsWereFound() {
        String found = directory().recordsFound();
        Assertions.assertTrue(found.matches("(\\(\\d+\\) Records? Found|No Records Found)"),
                () -> "Expected '(n) Records Found' or 'No Records Found' but the page shows '" + found + "'");
    }

    @When("the user views the timesheets of {string} without picking a suggestion")
    public void theUserViewsTheTimesheetsWithoutPickingASuggestion(String name) {
        timesheets().enterEmployeeName(name).clickView();
    }

    @Then("OrangeHRM rejects the employee name with {string}")
    public void orangeHrmRejectsTheEmployeeNameWith(String expected) {
        Assertions.assertEquals(expected, timesheets().employeeNameError());
    }

    private OrangeHrmMenuPage menu() {
        return new OrangeHrmMenuPage(context.driver(), context.config().timeout());
    }

    private OrangeHrmDirectoryPage directory() {
        return new OrangeHrmDirectoryPage(context.driver(), context.config().timeout());
    }

    private OrangeHrmTimesheetPage timesheets() {
        return new OrangeHrmTimesheetPage(context.driver(), context.config().timeout());
    }
}
