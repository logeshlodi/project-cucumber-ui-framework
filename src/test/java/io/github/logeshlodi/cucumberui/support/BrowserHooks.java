package io.github.logeshlodi.cucumberui.support;

import io.github.logeshlodi.cucumberui.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.junit.jupiter.api.Assumptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Browser lifecycle hooks. Tag expressions decide which scenarios get a browser:
 * {@code @lab} lessons open the public practice sites (or, with {@code practice.site=local},
 * the local copies served by {@link PracticeSiteServer}); {@code @ui} uses the live OrangeHRM demo.
 * Scenarios tagged {@code @framework} never open a browser.
 */
public class BrowserHooks {
    private final TestContext context;

    public BrowserHooks(TestContext context) {
        this.context = context;
    }

    /**
     * Scenarios tagged {@code @local-copy} use pages that only exist in this repository (the
     * original OrangeHRM 4 flows), so the local server starts for them in both modes.
     */
    @Before("@lab")
    public void startLabBrowser(Scenario scenario) {
        if (!context.config().usesLivePracticeSites() || scenario.getSourceTagNames().contains("@local-copy")) {
            context.usePracticeSite(PracticeSiteServer.start(context.config().practiceSiteHost()));
        }
        DriverManager.start(context.config());
    }

    @Before("@ui")
    public void startLiveBrowser() {
        Assumptions.assumeTrue(context.config().hasUiCredentials(),
                "Set ORANGEHRM_USERNAME and ORANGEHRM_PASSWORD, or keep the demo login in config.properties.");
        DriverManager.start(context.config());
    }

    @AfterStep("@lab or @ui")
    public void attachFailureScreenshot(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.hasDriver()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        }
    }

    @After("@lab or @ui")
    public void stopBrowser() {
        DriverManager.quit();
    }

    @AfterAll
    public static void stopPracticeSite() {
        PracticeSiteServer.stop();
    }
}
