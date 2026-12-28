package io.github.logeshlodi.cucumberui.steps;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumberui.pages.practice.BrowserStatePage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;

/** Lesson 21: cookies, local storage and screenshots attached to the Cucumber report. */
public class BrowserStateSteps {
    private final TestContext context;
    private Scenario scenario;
    private int attached;

    public BrowserStateSteps(TestContext context) {
        this.context = context;
    }

    @Before("@browser-state")
    public void rememberScenario(Scenario current) {
        this.scenario = current;
    }

    @When("the user adds the cookie {string} with the value {string}")
    public void theUserAddsTheCookie(String name, String value) {
        page().addCookie(name, value);
    }

    @Then("the browser holds the cookie {string} with the value {string}")
    public void theBrowserHoldsTheCookie(String name, String value) {
        Assertions.assertEquals(Optional.of(value), page().cookie(name));
    }

    @When("the user deletes the cookie {string}")
    public void theUserDeletesTheCookie(String name) {
        page().deleteCookie(name);
    }

    @Then("the browser holds no cookie {string}")
    public void theBrowserHoldsNoCookie(String name) {
        Assertions.assertEquals(Optional.empty(), page().cookie(name));
    }

    @When("the user stores {string} under {string} in local storage")
    public void theUserStoresInLocalStorage(String value, String key) {
        page().store(key, value);
    }

    @When("the user reloads the page")
    public void theUserReloadsThePage() {
        page().reload();
    }

    @Then("local storage still holds {string} under {string}")
    public void localStorageStillHolds(String value, String key) {
        Assertions.assertEquals(value, page().stored(key));
    }

    @When("the user attaches a screenshot of the page and of the text input")
    public void theUserAttachesScreenshots() {
        scenario.attach(page().pageScreenshot(), "image/png", "the web form");
        attached++;
        scenario.attach(page().textInputScreenshot(), "image/png", "the text input");
        attached++;
    }

    @Then("{int} screenshots are attached to this scenario")
    public void screenshotsAreAttached(int count) {
        Assertions.assertEquals(count, attached);
    }

    private BrowserStatePage page() {
        return context.page(BrowserStatePage::new);
    }
}
