package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.RegistrationPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;
import org.junit.jupiter.api.Assertions;

/** Data-driven form filling: a Gherkin data table becomes a Map, a Scenario Outline row becomes arguments. */
public class RegistrationSteps {
    private final TestContext context;
    private Map<String, String> received;
    private String loginMessage;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @When("the user fills the web form with:")
    public void theUserFillsTheWebFormWith(Map<String, String> details) {
        received = context.page(RegistrationPage::new)
                .text(details.get("text"))
                .dropdown(details.get("dropdown"))
                .tick(details.get("checkbox"))
                .tick(details.get("radio"))
                .submit();
    }

    @Then("the form is received with:")
    public void theFormIsReceivedWith(Map<String, String> expected) {
        expected.forEach((name, value) -> Assertions.assertEquals(value, received.get(name), name));
    }

    @When("the user logs in as {string} with the password {string}")
    public void theUserLogsIn(String username, String password) {
        loginMessage = context.page(RegistrationPage::new).logIn(username, password);
    }

    @Then("the login page says {string}")
    public void theLoginPageSays(String expected) {
        Assertions.assertEquals(expected, loginMessage);
    }
}
