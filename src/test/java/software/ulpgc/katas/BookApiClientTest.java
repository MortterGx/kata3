package software.ulpgc.katas;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookApiClientTest {
    @TempDir
    Path temp;

    private HttpServer server;
    private int port;

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        port = server.getAddress().getPort();
        server.createContext("/books", exchange -> respond(exchange, 200,
                "[{\"id\":1,\"title\":\"The Island\",\"year\":2020},{\"id\":2,\"title\":\"Dune\",\"year\":1965}]"));
        server.createContext("/error", exchange -> respond(exchange, 500, "{\"error\":\"boom\"}"));
        server.createContext("/invalid", exchange -> respond(exchange, 200, "{not-valid-json"));
        server.createContext("/slow", exchange -> {
            try {
                Thread.sleep(600);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            respond(exchange, 200, "[]");
        });
        server.start();
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    private void respond(com.sun.net.httpserver.HttpExchange exchange, int code, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(code, bytes.length);
        try (var out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    private URI uri(String path) {
        return URI.create("http://127.0.0.1:" + port + path);
    }

    @Test
    void fetchesTransformsAndWritesExpectedUtf8Json() throws Exception {
        var client = new BookApiClient(Duration.ofSeconds(2));
        var books = client.fetchBooks(uri("/books"));
        var summary = new CatalogTransformer().summarize(books);

        Path output = temp.resolve("summary.json");
        new JsonSummaryWriter().write(summary, output);

        JsonObject json = JsonParser.parseString(Files.readString(output, StandardCharsets.UTF_8)).getAsJsonObject();
        assertEquals(2, json.get("total").getAsInt());
        assertEquals("The Island", json.getAsJsonArray("titles").get(0).getAsString());
        assertEquals("Dune", json.getAsJsonArray("titles").get(1).getAsString());
    }

    @Test
    void reportsHttpErrorDistinctly() {
        var client = new BookApiClient(Duration.ofSeconds(2));
        ApiException ex = assertThrows(ApiException.class, () -> client.fetchBooks(uri("/error")));
        assertEquals(ApiException.Kind.HTTP_ERROR, ex.kind());
        assertEquals(500, ex.statusCode());
    }

    @Test
    void reportsInvalidJsonDistinctly() {
        var client = new BookApiClient(Duration.ofSeconds(2));
        ApiException ex = assertThrows(ApiException.class, () -> client.fetchBooks(uri("/invalid")));
        assertEquals(ApiException.Kind.INVALID_JSON, ex.kind());
    }

    @Test
    void reportsTimeoutDistinctly() {
        var client = new BookApiClient(Duration.ofMillis(150));
        ApiException ex = assertThrows(ApiException.class, () -> client.fetchBooks(uri("/slow")));
        assertEquals(ApiException.Kind.CONNECTION_OR_TIMEOUT, ex.kind());
    }

    @Test
    void reportsConnectionFailureDistinctly() {
        int closedPort = port;
        server.stop(0);
        server = null;

        var client = new BookApiClient(Duration.ofMillis(500));
        ApiException ex = assertThrows(ApiException.class,
                () -> client.fetchBooks(URI.create("http://127.0.0.1:" + closedPort + "/books")));
        assertEquals(ApiException.Kind.CONNECTION_OR_TIMEOUT, ex.kind());
    }

    @Test
    void transformerIgnoresBlankTitles() {
        var summary = new CatalogTransformer().summarize(List.of(
                new BookDto(1, "The Island", 2020),
                new BookDto(2, "   ", 2021)
        ));
        assertEquals(new CatalogSummary(List.of("The Island"), 1), summary);
    }
}
