package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.WindowsPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class WindowSteps {
    private final TestContext context;
    private WindowsPage windows;
    private String newWindowHeading;

    public WindowSteps(TestContext context) {
        this.context = context;
    }

    @When("the user follows the link into a new tab")
    public void theUserFollowsTheLinkIntoANewTab() {
        windows = context.page(WindowsPage::new);
        newWindowHeading = windows.openNewWindowAndReadHeading();
    }

    @Then("the new tab shows {string}")
    public void theNewTabShows(String expected) {
        Assertions.assertEquals(expected, newWindowHeading);
    }

    @Then("closing it returns to the page titled {string}")
    public void closingItReturnsToThePageTitled(String expected) {
        Assertions.assertEquals(expected, windows.closeNewWindowAndReturn());
    }

    @Then("opening a blank tab gives {int} open windows")
    public void openingABlankTabGivesOpenWindows(int expected) {
        Assertions.assertEquals(expected, context.page(WindowsPage::new).openBlankTabAndCountWindows());
    }
}
