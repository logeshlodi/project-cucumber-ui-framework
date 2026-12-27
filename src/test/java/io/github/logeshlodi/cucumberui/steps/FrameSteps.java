package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.FramesPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class FrameSteps {
    private final TestContext context;
    private FramesPage frames;

    public FrameSteps(TestContext context) {
        this.context = context;
    }

    @When("the user switches into the form frame by {string} and types {string} into Email")
    public void theUserSwitchesIntoTheFormFrame(String how, String email) {
        frames = context.page(FramesPage::new).switchToFormFrameBy(how).typeEmail(email);
    }

    @Then("the Email field in the frame holds {string}")
    public void theEmailFieldInTheFrameHolds(String expected) {
        Assertions.assertEquals(expected, frames.emailValue());
    }

    @Then("after leaving the frame the main page says {string}")
    public void afterLeavingTheFrameTheMainPageSays(String expected) {
        Assertions.assertEquals(expected, frames.mainPageHeadingAfterLeavingFrames());
    }

    @Then("the middle frame inside the top frame says {string}")
    public void theMiddleFrameSays(String expected) {
        frames = context.page(FramesPage::new);
        Assertions.assertEquals(expected, frames.middleFrameText());
    }

    @Then("one level up, the left frame says {string}")
    public void oneLevelUpTheLeftFrameSays(String expected) {
        Assertions.assertEquals(expected, frames.leftFrameTextOneLevelUp());
    }

    @Then("back at the top of the page, the bottom frame says {string}")
    public void backAtTheTopTheBottomFrameSays(String expected) {
        Assertions.assertEquals(expected, frames.bottomFrameTextFromTheTop());
    }
}
