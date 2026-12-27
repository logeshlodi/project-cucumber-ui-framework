package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import io.github.logeshlodi.cucumberui.utilities.DropdownStrategy;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * A native {@code <select>} driven through Selenium's {@link Select}. Dec 2026: the page is
 * the-internet's Dropdown page ({@code #dropdown}), replacing the practice Directory search.
 */
public final class DropdownPage extends BasePage {
    private static final By DROPDOWN = By.id("dropdown");

    public DropdownPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public DropdownPage choose(String option, DropdownStrategy strategy) {
        select(DROPDOWN, strategy, option);
        return this;
    }

    public String selectedOption() {
        return new Select(visible(DROPDOWN)).getFirstSelectedOption().getText().strip();
    }

    public boolean canChoose(String optionText) {
        return new Select(visible(DROPDOWN)).getOptions().stream()
                .filter(option -> optionText.equals(option.getText().strip()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No option " + optionText))
                .isEnabled();
    }
}
