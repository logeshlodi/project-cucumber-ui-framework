package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Window handles: follow a link into a new tab, work there, then return to the original.
 * Dec 2026: the page is the-internet's Multiple Windows page; its "Click Here" link opens
 * /windows/new, whose heading is "New Window".
 */
public final class WindowsPage extends BasePage {
    private final WebDriverWait wait;
    private String originalWindow;

    public WindowsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    public String openNewWindowAndReadHeading() {
        originalWindow = driver.getWindowHandle();
        click(By.linkText("Click Here"));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        String newWindow = driver.getWindowHandles().stream()
                .filter(handle -> !handle.equals(originalWindow))
                .findFirst()
                .orElseThrow();
        driver.switchTo().window(newWindow);
        return textOf(By.tagName("h3"));
    }

    public String closeNewWindowAndReturn() {
        driver.close();
        driver.switchTo().window(originalWindow);
        return driver.getTitle();
    }

    /** Selenium 4 can open and focus a blank tab directly. */
    public int openBlankTabAndCountWindows() {
        driver.switchTo().newWindow(WindowType.TAB);
        return driver.getWindowHandles().size();
    }
}
