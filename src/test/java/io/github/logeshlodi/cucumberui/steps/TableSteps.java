package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.TablesPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.cucumber.java.en.Then;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;

public class TableSteps {
    private final TestContext context;

    public TableSteps(TestContext context) {
        this.context = context;
    }

    /** Only the columns the data table names are compared, so an Action column of links does not matter. */
    @Then("the first table contains exactly:")
    public void theFirstTableContainsExactly(List<Map<String, String>> expectedRows) {
        List<String> columns = List.copyOf(expectedRows.getFirst().keySet());
        Assertions.assertEquals(expectedRows, context.page(TablesPage::new).rows(columns));
    }

    @Then("the {string} of {string} is {string}")
    public void theColumnOfRowIs(String column, String name, String expected) {
        Assertions.assertEquals(expected, context.page(TablesPage::new).cell(name, column));
    }

    @Then("{int} people owe {string}")
    public void peopleOwe(int expected, String due) {
        long actual = context.page(TablesPage::new).rows().stream()
                .filter(row -> due.equals(row.get("Due")))
                .count();
        Assertions.assertEquals(expected, actual);
    }
}
