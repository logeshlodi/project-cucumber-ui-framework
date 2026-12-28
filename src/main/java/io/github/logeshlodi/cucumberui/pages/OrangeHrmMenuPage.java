package io.github.logeshlodi.cucumberui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The side menu and the page header of the live OrangeHRM 5 demo. */
public final class OrangeHrmMenuPage extends BasePage {
    private static final By HEADER = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");

    public OrangeHrmMenuPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    /** Clicks a main menu item by its text, for example "Directory" or "Time". */
    public void open(String menuItem) {
        click(By.linkText(menuItem));
    }

    /** The module name in the top bar, for example "Directory". */
    public String header() {
        return textOf(HEADER);
    }
}
