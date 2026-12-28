package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.DirectoryPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.github.logeshlodi.cucumberui.utilities.DropdownStrategy;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/**
 * The original "Verify CEO name" steps, word for word. The 2022 version only logged when the name
 * matched and passed when it did not; these steps assert.
 */
public class DirectorySteps {
    private final TestContext context;

    public DirectorySteps(TestContext context) {
        this.context = context;
    }

    @When("the user selects the job title as {string} from the drop down using {string}")
    public void theUserSelectsTheJobTitleAsFromTheDropDownUsing(String option, String strategy) {
        directory().selectJobTitle(option, DropdownStrategy.from(strategy));
    }

    @When("click the Search button")
    public void clickTheSearchButton() {
        directory().clickSearch();
    }

    @Then("the user should see the CEO name as {string}")
    public void theUserShouldSeeTheCeoNameAs(String expectedName) {
        Assertions.assertEquals(expectedName, directory().personName());
    }

    @Then("the directory shows the message {string}")
    public void theDirectoryShowsTheMessage(String expectedMessage) {
        Assertions.assertEquals(expectedMessage, directory().emptyStateMessage());
    }

    private DirectoryPage directory() {
        return context.page(DirectoryPage::new);
    }
}
