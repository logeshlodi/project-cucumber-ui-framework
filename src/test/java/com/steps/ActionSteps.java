package com.steps;

import com.page_objects.practice.ActionsPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class ActionSteps {
    private final TestContext context;
    private String result;

    public ActionSteps(TestContext context) {
        this.context = context;
    }

    @Then("hovering over the first avatar reveals {string}")
    public void hoveringOverTheFirstAvatarReveals(String expected) {
        Assertions.assertEquals(expected, context.page(ActionsPage::new).hoverFirstAvatarAndReadCaption());
    }

    @When("the user performs a {string}")
    public void theUserPerformsA(String gesture) {
        ActionsPage page = context.page(ActionsPage::new);
        result = switch (gesture) {
            case "double-click" -> page.doubleClickResult();
            case "right-click" -> page.rightClickResult();
            case "Shift+A shortcut" -> page.shiftAResult();
            case "drag and drop" -> page.dragAndDropResult();
            default -> throw new IllegalArgumentException("Unknown gesture: " + gesture);
        };
    }

    @Then("the page reports {string}")
    public void thePageReports(String expected) {
        Assertions.assertEquals(expected, result);
    }
}
