package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

/**
 * File upload is plain {@code sendKeys} of an absolute path into an {@code input type=file}.
 * Downloads need the browser told where to save files (see DriverManager), and a wait for the
 * file to finish arriving on disk, not just to appear.
 *
 * <p>Dec 2026: the pages are Selenium's web form (file input {@code my-file}; the browser reports
 * the chosen file as {@code C:\fakepath\<name>}) and its Downloads page (links "File 1", "File 2").
 */
public final class FilesPage extends BasePage {
    private final Duration timeout;

    public FilesPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.timeout = timeout;
    }

    /** Chooses the file without submitting the form, and returns the file name the input now holds. */
    public String chooseFile(Path file) {
        By fileInput = By.cssSelector("input[type='file'][name='my-file']");
        driver.findElement(fileInput).sendKeys(file.toAbsolutePath().toString());
        String value = driver.findElement(fileInput).getDomProperty("value");
        return value == null ? "" : value.substring(Math.max(value.lastIndexOf('\\'), value.lastIndexOf('/')) + 1);
    }

    public Path download(Path downloadDirectory, String expectedFileName, String linkText) {
        Path expected = downloadDirectory.resolve(expectedFileName);
        click(By.linkText(linkText));
        return new FluentWait<>(expected)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(250))
                .withMessage("Waiting for " + expected + " to download")
                .until(path -> isCompleteDownload(path) ? path : null);
    }

    /**
     * A file can exist before it is finished: Firefox creates the final name early and writes
     * into a ".part" file, Chrome and Edge write into ".crdownload". Wait until neither
     * temporary file exists and the real file has content.
     */
    private static boolean isCompleteDownload(Path file) {
        try {
            return Files.isRegularFile(file)
                    && Files.size(file) > 0
                    && Files.notExists(file.resolveSibling(file.getFileName() + ".part"))
                    && Files.notExists(file.resolveSibling(file.getFileName() + ".crdownload"));
        } catch (IOException exception) {
            return false;
        }
    }
}
