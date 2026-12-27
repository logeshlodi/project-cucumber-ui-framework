package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.DropdownPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.github.logeshlodi.cucumberui.utilities.DropdownStrategy;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/**
 * Native drop-down steps. Dec 2026: replaces the "Verify CEO name" Directory steps, whose lesson
 * (Select by text, value and index) moved to the-internet's Dropdown page.
 */
public class DropdownSteps {
    private final TestContext context;

    public DropdownSteps(TestContext context) {
        this.context = context;
    }

    @When("the user selects {string} from the drop-down using {string}")
    public void theUserSelectsFromTheDropDown(String option, String strategy) {
        page().choose(option, DropdownStrategy.from(strategy));
    }

    @Then("the drop-down shows {string}")
    public void theDropDownShows(String expected) {
        Assertions.assertEquals(expected, page().selectedOption());
    }

    @Then("the option {string} cannot be chosen")
    public void theOptionCannotBeChosen(String option) {
        Assertions.assertFalse(page().canChoose(option), option + " should be disabled.");
    }

    private DropdownPage page() {
        return context.page(DropdownPage::new);
    }
}
