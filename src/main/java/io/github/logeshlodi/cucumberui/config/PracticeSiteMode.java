package io.github.logeshlodi.cucumberui.config;

import java.util.Locale;

/**
 * Where the browser lessons open their pages.
 *
 * <p>Dec 2026: the lessons used to run only against pages bundled with the tests. They now open
 * the public practice sites by default, so a learner works with real pages, and keep the local
 * copies (which follow the live pages) for offline runs and the fast CI jobs.
 */
public enum PracticeSiteMode {
    /** The public practice sites: the-internet.herokuapp.com and www.selenium.dev/selenium/web/. */
    LIVE,
    /** The copies under src/test/resources/practice-site, served on this machine. */
    LOCAL;

    public static PracticeSiteMode from(String value) {
        try {
            return valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException | NullPointerException exception) {
            throw new IllegalArgumentException(
                    "Unsupported practice.site '%s'. Supported values: live, local.".formatted(value),
                    exception);
        }
    }
}
