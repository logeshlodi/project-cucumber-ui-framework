package io.github.logeshlodi.cucumberui.support;

import io.github.logeshlodi.cucumberui.config.FrameworkConfig;
import io.github.logeshlodi.cucumberui.driver.DriverManager;
import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.WebDriver;

/**
 * Per-scenario shared state, injected by cucumber-picocontainer into every step class and hook
 * that asks for it in its constructor.
 *
 * <p>Before this, each step method called {@code FrameworkConfig.load()} again and kept its own
 * copy in a field. Dependency injection gives every class in one scenario the same objects, and
 * a fresh set for the next scenario, which keeps scenarios isolated.
 */
public class TestContext {
    private final FrameworkConfig configuration = FrameworkConfig.load();
    private URI localPracticeSiteUrl;

    public FrameworkConfig config() {
        return configuration;
    }

    /** Constructor shape shared by every practice page object, so {@link #page} can build any of them. */
    @FunctionalInterface
    public interface PageConstructor<T> {
        T create(WebDriver driver, Duration timeout, boolean highlight);
    }

    /** Small factory: {@code context.page(TablesPage::new)} wires the driver and settings in once. */
    public <T> T page(PageConstructor<T> constructor) {
        return constructor.create(driver(), configuration.timeout(), configuration.highlightElements());
    }

    public WebDriver driver() {
        return DriverManager.getDriver();
    }

    void usePracticeSite(URI baseUrl) {
        this.localPracticeSiteUrl = baseUrl;
    }

    /** Opens a lesson page, for example {@code openPracticePage("the-internet/javascript_alerts")}. */
    public void openPracticePage(String path) {
        driver().navigate().to(practicePage(path).toString());
    }

    /**
     * Resolves a lesson page. Dec 2026: pages are named after the live practice site they come
     * from ({@code the-internet/...} or {@code selenium/...}, see {@link PracticeSiteUrls}). With
     * {@code practice.site=live} (the default) that is the public page; with
     * {@code practice.site=local} it is the copy under src/test/resources/practice-site with the
     * same path (".html" is added when the live address has no extension). Pages of a local-only
     * site ({@code orangehrm-classic/...}) always come from the local copy.
     */
    public URI practicePage(String path) {
        if (configuration.usesLivePracticeSites() && !PracticeSiteUrls.isLocalOnly(path)) {
            return PracticeSiteUrls.live(path);
        }
        if (localPracticeSiteUrl == null) {
            throw new IllegalStateException("The local practice site only runs for scenarios tagged @lab"
                    + " (with practice.site=local, or tagged @local-copy).");
        }
        return localPracticeSiteUrl.resolve(PracticeSiteUrls.localPath(path));
    }
}
