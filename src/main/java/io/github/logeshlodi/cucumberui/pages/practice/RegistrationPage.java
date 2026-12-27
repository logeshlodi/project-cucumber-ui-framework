package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import io.github.logeshlodi.cucumberui.utilities.DropdownStrategy;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Text box, drop-down, radio button and check box filled through a fluent API, and a login form.
 *
 * <p>Dec 2026: the form is Selenium's web form (names {@code my-text}, {@code my-select},
 * {@code my-check}, {@code my-radio}). It submits with GET, so the next page's address carries
 * what was sent. The login form is the-internet's Login Page ({@code #username},
 * {@code #password}, the message in {@code #flash}).
 */
public final class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public RegistrationPage text(String text) {
        type(By.name("my-text"), text);
        return this;
    }

    public RegistrationPage dropdown(String option) {
        select(By.name("my-select"), DropdownStrategy.TEXT, option);
        return this;
    }

    /** Ticks the check box or radio button whose label reads this text. */
    public RegistrationPage tick(String label) {
        WebElement input = visible(By.xpath(
                "//label[normalize-space()='%s']//input".formatted(label)));
        if (!input.isSelected()) {
            input.click();
        }
        return this;
    }

    /** Submits the form and returns the values the next page received, from its address. */
    public Map<String, String> submit() {
        click(By.cssSelector("button[type='submit']"));
        visible(By.id("message"));
        String query = URI.create(driver.getCurrentUrl()).getRawQuery();
        Map<String, String> received = new LinkedHashMap<>();
        for (String pair : query == null ? new String[0] : query.split("&")) {
            int equals = pair.indexOf('=');
            String name = URLDecoder.decode(equals < 0 ? pair : pair.substring(0, equals), StandardCharsets.UTF_8);
            String value = equals < 0 ? "" : URLDecoder.decode(pair.substring(equals + 1), StandardCharsets.UTF_8);
            received.putIfAbsent(name, value);
        }
        return received;
    }

    /** Logs in and returns the message the page shows, without the close button's "×". */
    public String logIn(String username, String password) {
        fill(By.id("username"), username);
        fill(By.id("password"), password);
        click(By.cssSelector("button[type='submit']"));
        return textOf(By.id("flash")).replace("×", "").strip();
    }

    /** Like type(), but leaves the field empty for an empty value (the "missing details" rows). */
    private void fill(By field, String value) {
        if (value.isEmpty()) {
            visible(field).clear();
        } else {
            type(field, value);
        }
    }
}
