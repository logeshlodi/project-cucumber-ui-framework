package io.github.logeshlodi.cucumberui.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumberui.pages.practice.DynamicContentPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import java.util.Locale;
import org.junit.jupiter.api.Assertions;

/** Lesson 18: controls that leave or become usable later, a modal that opens by itself, endless scroll. */
public class DynamicContentSteps {
    private final TestContext context;
    private String message;
    private int paragraphsBefore;
    private int paragraphsAfter;

    public DynamicContentSteps(TestContext context) {
        this.context = context;
    }

    @When("the user removes the check box")
    public void theUserRemovesTheCheckBox() {
        message = page().removeCheckbox();
    }

    @Then("the page says {string} and the check box is no longer in the page")
    public void thePageSaysAndTheCheckBoxIsGone(String expected) {
        Assertions.assertEquals(expected, message);
        Assertions.assertFalse(page().checkboxIsInPage());
    }

    @When("the user enables the text field")
    public void theUserEnablesTheTextField() {
        page().enableTextField();
    }

    @Then("the user can type {string} into it")
    public void theUserCanTypeIntoIt(String text) {
        Assertions.assertEquals(text, page().typeIntoTextField(text));
    }

    @Then("a modal titled {string} opens")
    public void aModalTitledOpens(String title) {
        // getText() returns the text as shown, and the live page's CSS shows this title in capitals.
        Assertions.assertEquals(title.toUpperCase(Locale.ROOT), page().modalTitle().toUpperCase(Locale.ROOT));
    }

    @When("the user closes the modal")
    public void theUserClosesTheModal() {
        page().closeModal();
    }

    @Then("the modal is no longer shown")
    public void theModalIsNoLongerShown() {
        Assertions.assertFalse(page().modalIsShown());
    }

    @When("the user scrolls to the end of the page")
    public void theUserScrollsToTheEndOfThePage() {
        paragraphsBefore = page().waitForFirstParagraphs();
        paragraphsAfter = page().scrollUntilMoreThan(paragraphsBefore);
    }

    @Then("more paragraphs have been loaded")
    public void moreParagraphsHaveBeenLoaded() {
        Assertions.assertTrue(paragraphsAfter > paragraphsBefore,
                "paragraphs before: " + paragraphsBefore + ", after: " + paragraphsAfter);
    }

    private DynamicContentPage page() {
        return context.page(DynamicContentPage::new);
    }
}
