package io.github.logeshlodi.cucumberui.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumberui.pages.practice.WidgetsPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

/** Lesson 19: jQuery UI widgets that are built from divs and lists, not native controls. */
public class WidgetSteps {
    private final TestContext context;
    private String result;

    public WidgetSteps(TestContext context) {
        this.context = context;
    }

    @When("the user picks day {int} in the date picker")
    public void theUserPicksDayInTheDatePicker(int day) {
        result = page().pickDay(day);
    }

    @Then("the date field holds a date on the 15th")
    public void theDateFieldHoldsADateOnThe15th() {
        Assertions.assertTrue(result != null && result.matches("\\d{2}/15/\\d{4}"), "the date field holds " + result);
    }

    @When("the user types {string} and picks {string} from the suggestions")
    public void theUserTypesAndPicksFromTheSuggestions(String typed, String suggestion) {
        result = page().autocomplete(typed, suggestion);
    }

    @Then("the tags field holds {string}")
    public void theTagsFieldHolds(String expected) {
        Assertions.assertEquals(expected, result);
    }

    @When("the user picks {string} from the speed menu")
    public void theUserPicksFromTheSpeedMenu(String option) {
        result = page().chooseSpeed(option);
    }

    @Then("the speed menu shows {string}")
    public void theSpeedMenuShows(String expected) {
        Assertions.assertEquals(expected, result);
    }

    @When("the user hovers over the menu item {string}")
    public void theUserHoversOverTheMenuItem(String item) {
        page().hoverOverMenuItem(item);
    }

    @Then("the menu item {string} is shown")
    public void theMenuItemIsShown(String item) {
        Assertions.assertTrue(page().menuItemIsShown(item));
    }

    @When("the user hovers over the age field")
    public void theUserHoversOverTheAgeField() {
        page().hoverOver(By.id("age"));
    }

    @Then("the tooltip says {string}")
    public void theTooltipSays(String expected) {
        Assertions.assertTrue(page().tooltipIsShown(expected), "no tooltip says: " + expected);
    }

    @Then("a modal dialog titled {string} covers the page")
    public void aModalDialogTitledCoversThePage(String title) {
        Assertions.assertEquals(title, page().dialogTitle());
        Assertions.assertTrue(page().overlayIsShown(), "a modal dialog keeps the page behind it out of reach");
    }

    @When("the user presses {string} in the dialog")
    public void theUserPressesInTheDialog(String button) {
        page().pressInDialog(button);
    }

    @Then("the dialog is closed")
    public void theDialogIsClosed() {
        Assertions.assertTrue(page().dialogIsClosed());
    }

    private WidgetsPage page() {
        return context.page(WidgetsPage::new);
    }
}
