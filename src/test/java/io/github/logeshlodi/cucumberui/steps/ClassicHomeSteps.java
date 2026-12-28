package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.ClassicHomePage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/**
 * Log in and menu steps of the original 2022 scenarios, word for word, on the local OrangeHRM 4
 * copy. The original logged in from a {@code @Before} hook and these Given steps only checked the
 * URL (and passed whatever it was); here the Given step logs in and asserts the Dashboard.
 */
public class ClassicHomeSteps {
    private static final String LOGIN_PAGE = "orangehrm-classic/login.html";
    private static final String PRACTICE_USER = "practice-user";
    private static final String PRACTICE_PASSWORD = "practice-password";

    private final TestContext context;

    public ClassicHomeSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user is logged in successfully and is on Home Page")
    public void theUserIsLoggedInSuccessfullyAndIsOnHomePage() {
        logInToTheDashboard();
    }

    @Given("the user is on the homepage")
    public void theUserIsOnTheHomepage() {
        logInToTheDashboard();
    }

    @When("the user clicks on the directory option from the Menu bar")
    public void theUserClicksOnTheDirectoryOptionFromTheMenuBar() {
        home().clickDirectory();
    }

    @When("the user clicks on the time option from the menu")
    public void theUserClicksOnTheTimeOptionFromTheMenu() {
        home().clickTime();
    }

    /** The local copy accepts any login, so no real user name or password is typed. */
    private void logInToTheDashboard() {
        ClassicHomePage home = home().logIn(context.practicePage(LOGIN_PAGE), PRACTICE_USER, PRACTICE_PASSWORD);
        Assertions.assertEquals("Dashboard", home.heading());
    }

    private ClassicHomePage home() {
        return context.page(ClassicHomePage::new);
    }
}
