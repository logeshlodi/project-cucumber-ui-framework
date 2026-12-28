package io.github.logeshlodi.cucumberui.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumberui.pages.practice.PageHealthPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import org.junit.jupiter.api.Assertions;

/** Lesson 20: broken pictures and links, the page's location question and the browser's login popup. */
public class PageHealthSteps {
    private final TestContext context;

    public PageHealthSteps(TestContext context) {
        this.context = context;
    }

    @Then("{int} of the {int} pictures are broken")
    public void picturesAreBroken(int broken, int total) {
        Assertions.assertEquals(total, page().pictureCount());
        Assertions.assertEquals(broken, page().brokenPictureCount());
    }

    @Then("the link to the practice page {string} answers {int}")
    public void theLinkToThePracticePageAnswers(String practicePage, int status) {
        Assertions.assertEquals(status, PageHealthPage.statusOf(context.practicePage(practicePage)), practicePage);
    }

    @Given("the browser reports the location {double}, {double}")
    public void theBrowserReportsTheLocation(double latitude, double longitude) {
        page().reportLocation(latitude, longitude);
    }

    @When("the user asks the page where they are")
    public void theUserAsksThePageWhereTheyAre() {
        page().askWhereAmI();
    }

    @Then("the page shows latitude {string} and longitude {string}")
    public void thePageShowsLatitudeAndLongitude(String latitude, String longitude) {
        Assertions.assertEquals(latitude, page().latitude());
        Assertions.assertEquals(longitude, page().longitude());
    }

    @When("the user opens the practice page {string} as {string} with the password {string}")
    public void theUserOpensThePracticePageAs(String practicePage, String user, String password) {
        page().openWithLogin(context.practicePage(practicePage), user, password);
    }

    @Then("the page body says {string}")
    public void thePageBodySays(String text) {
        Assertions.assertTrue(page().bodyText().contains(text), "the page does not say: " + text);
    }

    private PageHealthPage page() {
        return context.page(PageHealthPage::new);
    }
}
