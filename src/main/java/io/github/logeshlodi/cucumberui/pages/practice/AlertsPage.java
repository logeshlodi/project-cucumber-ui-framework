package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Native JavaScript alert, confirm and prompt dialogs. Dec 2026: the buttons and the result line
 * are those of the-internet's JavaScript Alerts page; its buttons have no ids, so they are found
 * by their text.
 */
public final class AlertsPage extends BasePage {
    private final WebDriverWait wait;
    private String lastAlertText;

    public AlertsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    public AlertsPage acceptAlert() {
        click(By.xpath("//button[normalize-space()='Click for JS Alert']"));
        handle(Alert::accept);
        return this;
    }

    public AlertsPage answerConfirm(boolean accept) {
        click(By.xpath("//button[normalize-space()='Click for JS Confirm']"));
        handle(accept ? Alert::accept : Alert::dismiss);
        return this;
    }

    public AlertsPage answerPrompt(String answer) {
        click(By.xpath("//button[normalize-space()='Click for JS Prompt']"));
        handle(alert -> {
            alert.sendKeys(answer);
            alert.accept();
        });
        return this;
    }

    public String lastAlertText() {
        return lastAlertText;
    }

    public String result() {
        return textOf(By.id("result"));
    }

    private void handle(java.util.function.Consumer<Alert> action) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        lastAlertText = alert.getText();
        action.accept(alert);
    }
}
