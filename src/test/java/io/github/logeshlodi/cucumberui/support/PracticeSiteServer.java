package io.github.logeshlodi.cucumberui.support;

import com.sun.net.httpserver.BasicAuthenticator;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.SimpleFileServer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/**
 * Serves src/test/resources/practice-site over HTTP on a free local port.
 *
 * <p>Public demo sites go down, change their markup and rate-limit CI runners. Bundling the
 * practice pages makes every browser lesson repeatable, offline and fast. It uses the JDK's
 * built-in {@link SimpleFileServer} (Java 18+), so no extra dependency is needed.
 */
public final class PracticeSiteServer {
    private static HttpServer server;

    private PracticeSiteServer() {
    }

    /**
     * Starts the server once per test run. When the browser runs on this machine the server only
     * listens on the loopback address. When a browser in Docker needs to reach it (for example
     * through host.docker.internal), it listens on all interfaces instead.
     */
    public static synchronized URI start(String advertisedHost) {
        boolean loopbackOnly = "127.0.0.1".equals(advertisedHost) || "localhost".equals(advertisedHost);
        if (server == null) {
            InetSocketAddress address = loopbackOnly
                    ? new InetSocketAddress(InetAddress.getLoopbackAddress(), 0)
                    : new InetSocketAddress(0);
            server = SimpleFileServer.createFileServer(
                    address,
                    siteRoot(),
                    SimpleFileServer.OutputLevel.NONE);
            addBasicAuthPage(server);
            server.start();
        }
        return URI.create("http://%s:%d/".formatted(advertisedHost, server.getAddress().getPort()));
    }

    public static synchronized void stop() {
        if (server != null) {
            server.stop(0);
            server = null;
        }
    }

    /**
     * Dec 2026: the local copy of the-internet's Basic Auth page (lesson 20). A file cannot ask for
     * a login, so this one page is served by code behind HTTP Basic auth, with the login the live
     * page documents for everyone (admin/admin).
     */
    private static void addBasicAuthPage(HttpServer httpServer) {
        HttpContext page = httpServer.createContext("/the-internet/basic_auth.html", exchange -> {
            byte[] body = ("<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"utf-8\"><title>The Internet</title></head>"
                    + "<body><div class=\"example\"><h3>Basic Auth</h3>"
                    + "<p>Congratulations! You must have the proper credentials.</p></div></body></html>")
                    .getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            try (var out = exchange.getResponseBody()) {
                out.write(body);
            }
        });
        page.setAuthenticator(new BasicAuthenticator("practice") {
            @Override
            public boolean checkCredentials(String user, String password) {
                return "admin".equals(user) && "admin".equals(password);
            }
        });
    }

    private static Path siteRoot() {
        URL root = PracticeSiteServer.class.getResource("/practice-site");
        if (root == null) {
            throw new IllegalStateException("practice-site resources are missing from the test classpath.");
        }
        try {
            return Path.of(root.toURI());
        } catch (URISyntaxException exception) {
            throw new IllegalStateException("Unable to locate the practice-site folder.", exception);
        }
    }
}
