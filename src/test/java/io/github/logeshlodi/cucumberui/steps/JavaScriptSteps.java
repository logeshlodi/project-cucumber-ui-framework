package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.JavaScriptPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class JavaScriptSteps {
    private final TestContext context;

    public JavaScriptSteps(TestContext context) {
        this.context = context;
    }

    @When("the user scrolls the Submit button into view and clicks it")
    public void theUserScrollsTheSubmitButtonIntoViewAndClicksIt() {
        context.page(JavaScriptPage::new).scrollToSubmitAndClickIt();
    }

    @Then("the next page says {string}")
    public void theNextPageSays(String expected) {
        Assertions.assertEquals(expected, context.page(JavaScriptPage::new).submittedMessage());
    }

    @Then("JavaScript reads the read-only field as {string}")
    public void javascriptReadsTheReadOnlyFieldAs(String expected) {
        Assertions.assertEquals(expected, context.page(JavaScriptPage::new).readOnlyValueReadByJavaScript());
    }

    @Then("JavaScript reads the page title as {string}")
    public void javascriptReadsThePageTitleAs(String expected) {
        Assertions.assertEquals(expected, context.page(JavaScriptPage::new).pageTitleReadByJavaScript());
    }
}
