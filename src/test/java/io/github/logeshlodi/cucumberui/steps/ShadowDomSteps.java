package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.ShadowDomPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class ShadowDomSteps {
    private final TestContext context;

    public ShadowDomSteps(TestContext context) {
        this.context = context;
    }

    @Then("the shadow root of the custom element holds {int} check box")
    public void theShadowRootHoldsCheckBoxes(int expected) {
        Assertions.assertEquals(expected, page().checkBoxesInShadowRoot());
    }

    @Then("the check box inside the shadow root is not ticked")
    public void theCheckBoxInsideTheShadowRootIsNotTicked() {
        Assertions.assertFalse(page().checkBoxTicked());
    }

    @Then("clicking the check box inside the shadow root ticks it")
    public void clickingTheCheckBoxTicksIt() {
        Assertions.assertTrue(page().clickCheckBoxAndReadState());
    }

    private ShadowDomPage page() {
        return context.page(ShadowDomPage::new);
    }
}
