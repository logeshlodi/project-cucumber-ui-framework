package io.github.logeshlodi.cucumberui.support;

import java.net.URI;
import java.util.Map;
import java.util.Set;

/**
 * The public practice sites the browser lessons use, and how a lesson page name maps to a live
 * address or to its local copy.
 *
 * <p>Dec 2026: every lesson used to open a page that only existed in this repository. The lessons
 * now open well-known practice pages that are kept for exactly this purpose: the-internet (kept by
 * Sauce Labs) and the test pages the Selenium project uses for its own documentation. A page name
 * is the site's key followed by the path on that site, for example
 * {@code the-internet/dynamic_loading/1} or {@code selenium/web-form.html}.
 *
 * <p>One site has no live address: {@code orangehrm-classic} is a small copy of the OrangeHRM 4
 * screens (log in, Directory, Time) that the original 2022 scenarios used. The OrangeHRM 4 demo
 * is gone, so those pages are always served from src/test/resources/practice-site, also when
 * {@code practice.site=live}.
 */
public final class PracticeSiteUrls {
    private static final Map<String, URI> LIVE_ROOTS = Map.of(
            "the-internet", URI.create("https://the-internet.herokuapp.com/"),
            "selenium", URI.create("https://www.selenium.dev/selenium/web/"),
            // Dec 2026: jQuery UI's own demo pages, for the widgets lesson (19).
            "jqueryui", URI.create("https://jqueryui.com/resources/demos/"));
    private static final Set<String> LOCAL_ONLY_SITES = Set.of("orangehrm-classic");

    private PracticeSiteUrls() {
    }

    /** The live address of a lesson page, for example https://the-internet.herokuapp.com/tables. */
    public static URI live(String page) {
        int slash = page.indexOf('/');
        URI root = slash > 0 ? LIVE_ROOTS.get(page.substring(0, slash)) : null;
        if (root == null) {
            if (isLocalOnly(page)) {
                throw new IllegalArgumentException("'" + page + "' has no live address; it is only served locally.");
            }
            throw new IllegalArgumentException("Lesson pages start with one of " + LIVE_ROOTS.keySet()
                    + " or " + LOCAL_ONLY_SITES + " followed by a path, not '" + page + "'.");
        }
        return root.resolve(page.substring(slash + 1));
    }

    /** True for pages that only exist in this repository, for example {@code orangehrm-classic/login.html}. */
    public static boolean isLocalOnly(String page) {
        int slash = page.indexOf('/');
        return slash > 0 && slash < page.length() - 1 && LOCAL_ONLY_SITES.contains(page.substring(0, slash));
    }

    /** The path of the local copy: the same path, with ".html" added when the live one has no extension. */
    public static String localPath(String page) {
        if (!isLocalOnly(page)) {
            live(page);
        }
        String lastSegment = page.substring(page.lastIndexOf('/') + 1);
        return lastSegment.contains(".") ? page : page + ".html";
    }
}
