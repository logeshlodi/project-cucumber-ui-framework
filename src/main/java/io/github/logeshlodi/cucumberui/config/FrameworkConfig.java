package io.github.logeshlodi.cucumberui.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.time.Duration;
import java.util.Optional;
import java.util.Properties;

/**
 * Immutable run configuration. Values come from config.properties and can be overridden by a
 * system property (-Dbrowser=firefox) or an environment variable (BROWSER=firefox). Secrets are
 * never stored in config.properties; they come only from the environment or an ignored .env.local.
 * The OrangeHRM default login there is the public demo login the demo site prints for everyone.
 */
public record FrameworkConfig(
        URI appUrl,
        Browser browser,
        boolean headless,
        Duration timeout,
        boolean highlightElements,
        Optional<URI> remoteUrl,
        String practiceSiteHost,
        PracticeSiteMode practiceSite,
        String username,
        String password,
        String openAiModel) {

    public static FrameworkConfig load() {
        Properties properties = loadProperties();
        return new FrameworkConfig(
                URI.create(resolve(properties, "app.url", "APP_URL")),
                Browser.from(resolve(properties, "browser", "BROWSER")),
                Boolean.parseBoolean(resolve(properties, "headless", "HEADLESS")),
                Duration.ofSeconds(Long.parseLong(resolve(properties, "timeout.seconds", "TIMEOUT_SECONDS"))),
                Boolean.parseBoolean(resolve(properties, "highlight.elements", "HIGHLIGHT_ELEMENTS")),
                Optional.of(LocalEnvironment.resolve("remote.url", "REMOTE_URL", ""))
                        .filter(url -> !url.isBlank())
                        .map(URI::create),
                resolve(properties, "practice.site.host", "PRACTICE_SITE_HOST"),
                PracticeSiteMode.from(resolve(properties, "practice.site", "PRACTICE_SITE")),
                // Dec 2026: falls back to the public demo login that the OrangeHRM demo prints on its
                // login page, so the live scenario runs without repository secrets.
                LocalEnvironment.resolve("orangehrm.username", "ORANGEHRM_USERNAME",
                        properties.getProperty("orangehrm.demo.username", "")),
                LocalEnvironment.resolve("orangehrm.password", "ORANGEHRM_PASSWORD",
                        properties.getProperty("orangehrm.demo.password", "")),
                resolve(properties, "openai.model", "OPENAI_MODEL"));
    }

    /** True when browsers should be created on a Selenium Grid instead of this machine. */
    public boolean isRemote() {
        return remoteUrl.isPresent();
    }

    /** True when lessons open the public practice sites instead of the local copies. */
    public boolean usesLivePracticeSites() {
        return practiceSite == PracticeSiteMode.LIVE;
    }

    public boolean hasUiCredentials() {
        return !username.isBlank() && !password.isBlank();
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = FrameworkConfig.class.getResourceAsStream("/config.properties")) {
            if (input == null) {
                throw new IllegalStateException("Missing config.properties on the classpath.");
            }
            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load framework configuration.", exception);
        }
    }

    private static String resolve(Properties properties, String propertyName, String environmentName) {
        String fallback = properties.getProperty(propertyName);
        if (fallback == null || fallback.isBlank()) {
            throw new IllegalStateException("Missing required property: " + propertyName);
        }
        return LocalEnvironment.resolve(propertyName, environmentName, fallback);
    }
}
