package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.DynamicLoadingPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

/**
 * Explicit waits for content that loads later. Dec 2026: replaces the "Verify pending timesheet"
 * steps, which moved with their lesson to the-internet's Dynamic Loading pages.
 */
public class WaitSteps {
    private final TestContext context;

    public WaitSteps(TestContext context) {
        this.context = context;
    }

    @Then("the greeting is in the page but hidden")
    public void theGreetingIsInThePageButHidden() {
        List<WebElement> greetings = page().greetingsInPage();
        Assertions.assertEquals(1, greetings.size(), "The greeting should already be in the page.");
        Assertions.assertFalse(greetings.getFirst().isDisplayed(), "The greeting should still be hidden.");
    }

    @Then("the greeting is not in the page yet")
    public void theGreetingIsNotInThePageYet() {
        Assertions.assertTrue(page().greetingsInPage().isEmpty(), "The greeting should not exist before Start.");
    }

    @When("the user clicks Start")
    public void theUserClicksStart() {
        page().start();
    }

    @Then("after waiting the page says {string}")
    public void afterWaitingThePageSays(String expected) {
        Assertions.assertEquals(expected, page().greetingAfterWaiting());
    }

    @Then("the loading indicator is gone")
    public void theLoadingIndicatorIsGone() {
        Assertions.assertTrue(page().loadingIndicatorGone());
    }

    private DynamicLoadingPage page() {
        return context.page(DynamicLoadingPage::new);
    }
}
