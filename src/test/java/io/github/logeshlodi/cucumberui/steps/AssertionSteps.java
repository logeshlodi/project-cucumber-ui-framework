package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.ProfilePage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import java.util.Map;
import org.assertj.core.api.SoftAssertions;

/**
 * Hard assertions stop at the first failure. Soft assertions collect every failure in the block
 * and report them together, which suits checking many fields of one screen.
 */
public class AssertionSteps {
    private final TestContext context;

    public AssertionSteps(TestContext context) {
        this.context = context;
    }

    @Then("the row for {string} shows:")
    public void theRowShows(String lastName, Map<String, String> expected) {
        ProfilePage person = context.page(ProfilePage::new);
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(person.field(lastName, "first-name")).as("first name").isEqualTo(expected.get("first name"));
            softly.assertThat(person.field(lastName, "email")).as("email").isEqualTo(expected.get("email"));
            softly.assertThat(person.field(lastName, "dues")).as("due").isEqualTo(expected.get("due"));
            softly.assertThat(person.field(lastName, "web-site")).as("web site").isEqualTo(expected.get("web site"));
        });
    }
}
