package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Selenium 4's {@code getShadowRoot()} reaches inside an open shadow root. Inside it, only
 * CSS selectors work; XPath does not cross the shadow boundary.
 *
 * <p>Dec 2026: the page is Selenium's shadowRootPage.html. Its {@code custom-checkbox-element}
 * draws a check box from its shadow root.
 */
public final class ShadowDomPage extends BasePage {
    private static final By HOST = By.cssSelector("custom-checkbox-element");
    private static final By CHECK_BOX = By.cssSelector("input[type='checkbox']");

    public ShadowDomPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public int checkBoxesInShadowRoot() {
        return shadowRoot().findElements(CHECK_BOX).size();
    }

    public boolean checkBoxTicked() {
        return checkBox().isSelected();
    }

    public boolean clickCheckBoxAndReadState() {
        checkBox().click();
        return checkBox().isSelected();
    }

    private WebElement checkBox() {
        return shadowRoot().findElement(CHECK_BOX);
    }

    private SearchContext shadowRoot() {
        return visible(HOST).getShadowRoot();
    }
}
