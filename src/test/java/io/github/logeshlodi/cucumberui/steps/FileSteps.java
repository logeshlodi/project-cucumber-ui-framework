package io.github.logeshlodi.cucumberui.steps;

import io.github.logeshlodi.cucumberui.pages.practice.FilesPage;
import io.github.logeshlodi.cucumberui.support.TestContext;
import io.github.logeshlodi.cucumberui.driver.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;

public class FileSteps {
    private final TestContext context;
    private String chosenFile;
    private Path downloaded;

    public FileSteps(TestContext context) {
        this.context = context;
    }

    @When("the user chooses the test data file {string}")
    public void theUserChoosesTheTestDataFile(String fileName) throws URISyntaxException {
        Path file = Path.of(getClass().getResource("/test-data/" + fileName).toURI());
        chosenFile = context.page(FilesPage::new).chooseFile(file);
    }

    @Then("the file input holds {string}")
    public void theFileInputHolds(String expected) {
        Assertions.assertEquals(expected, chosenFile);
    }

    @When("the user downloads {string} with the {string} link")
    public void theUserDownloads(String fileName, String linkText) throws IOException {
        Files.createDirectories(DriverManager.downloadDirectory());
        Files.deleteIfExists(DriverManager.downloadDirectory().resolve(fileName));
        downloaded = context.page(FilesPage::new).download(DriverManager.downloadDirectory(), fileName, linkText);
    }

    @Then("the downloaded file contains {string}")
    public void theDownloadedFileContains(String expected) throws IOException {
        Assertions.assertTrue(Files.readString(downloaded).contains(expected),
                "Downloaded file " + downloaded + " should contain " + expected);
    }
}
