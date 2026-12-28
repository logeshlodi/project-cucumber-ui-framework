package io.github.logeshlodi.cucumberui.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumberui.pages.practice.FormFieldsPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.function.Executable;

/** Lesson 17: the form fields that need more than sendKeys, and a multiple select. */
public class MoreFormFieldSteps {
    private final TestContext context;

    public MoreFormFieldSteps(TestContext context) {
        this.context = context;
    }

    @When("the user fills these web form fields:")
    public void theUserFillsTheseWebFormFields(DataTable fields) {
        FormFieldsPage page = page();
        for (Map<String, String> row : fields.asMaps()) {
            page.fill(row.get("field"), row.get("value"));
        }
    }

    @When("the user moves the range slider {int} steps to the right")
    public void theUserMovesTheRangeSlider(int steps) {
        page().moveRange(steps);
    }

    @Then("the web form fields hold:")
    public void theWebFormFieldsHold(DataTable fields) {
        FormFieldsPage page = page();
        // assertAll checks every row and reports all differences at once.
        Assertions.assertAll(fields.asMaps().stream().map(row ->
                (Executable) () -> Assertions.assertEquals(row.get("value"), page.valueOf(row.get("field")), row.get("field"))));
    }

    @Then("the disabled input is not enabled")
    public void theDisabledInputIsNotEnabled() {
        Assertions.assertFalse(page().disabledInputIsEnabled());
    }

    @Then("the read-only input still holds {string} after the user types into it")
    public void theReadOnlyInputStillHolds(String value) {
        Assertions.assertEquals(value, page().readOnlyValueAfterTyping("changed?"));
    }

    @Then("the cheese list takes more than one choice and starts with {string}")
    public void theCheeseListTakesMoreThanOneChoice(String first) {
        Assertions.assertTrue(page().cheeseListTakesSeveral());
        Assertions.assertEquals(List.of(first), page().chosenCheeses());
    }

    @When("the user picks {string} and {string} from the cheese list")
    public void theUserPicksFromTheCheeseList(String one, String two) {
        page().pickCheeses(List.of(one, two));
    }

    @Then("the cheese list has {string} chosen")
    public void theCheeseListHasChosen(String expected) {
        Assertions.assertEquals(Arrays.asList(expected.split(",\\s*")), page().chosenCheeses());
    }

    @When("the user clears the cheese list")
    public void theUserClearsTheCheeseList() {
        page().clearCheeses();
    }

    @Then("the cheese list has nothing chosen")
    public void theCheeseListHasNothingChosen() {
        Assertions.assertEquals(List.of(), page().chosenCheeses());
    }

    private FormFieldsPage page() {
        return context.page(FormFieldsPage::new);
    }
}
