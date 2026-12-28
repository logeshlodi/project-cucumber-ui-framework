package io.github.logeshlodi.cucumberui.pages.practice;

import io.github.logeshlodi.cucumberui.pages.BasePage;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Checks beyond the controls: broken pictures, links that answer an error, the page's location
 * question and the browser's login popup, on the-internet's Broken Images, Status Codes,
 * Geolocation and Basic Auth pages.
 *
 * <p>Dec 2026: added for full control coverage.
 */
public final class PageHealthPage extends BasePage {
    public PageHealthPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public int pictureCount() {
        return pictures().size();
    }

    /** A picture that failed to load has a naturalWidth of 0. */
    public long brokenPictureCount() {
        return pictures().stream().filter(img -> "0".equals(img.getDomProperty("naturalWidth"))).count();
    }

    /** A broken link is one whose address answers an error: ask for it without a browser and without following redirects. */
    public static int statusOf(URI link) {
        try (HttpClient http = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NEVER).build()) {
            return http.send(HttpRequest.newBuilder(link).build(), HttpResponse.BodyHandlers.discarding()).statusCode();
        } catch (IOException exception) {
            throw new IllegalStateException("Could not reach " + link, exception);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while asking " + link, exception);
        }
    }

    /** The permission popup is the browser's, so the page's location API gets a fixed answer instead. */
    public PageHealthPage reportLocation(double latitude, double longitude) {
        ((JavascriptExecutor) driver).executeScript(
                "const [lat, lon] = arguments;"
                        + "navigator.geolocation.getCurrentPosition = (ok) => ok({ coords: { latitude: lat, longitude: lon } });",
                latitude, longitude);
        return this;
    }

    public PageHealthPage askWhereAmI() {
        click(By.xpath("//button[normalize-space()='Where am I?']"));
        return this;
    }

    public String latitude() {
        return textOf(By.id("lat-value"));
    }

    public String longitude() {
        return textOf(By.id("long-value"));
    }

    /** The login popup is the browser's, not the page's: the login goes into the address instead. */
    public PageHealthPage openWithLogin(URI page, String user, String password) {
        URI withLogin = URI.create(page.getScheme() + "://" + user + ":" + password + "@" + page.getRawAuthority() + page.getRawPath());
        driver.navigate().to(withLogin.toString());
        return this;
    }

    public String bodyText() {
        return visible(By.tagName("body")).getText();
    }

    private List<WebElement> pictures() {
        return driver.findElements(By.cssSelector(".example img"));
    }
}
