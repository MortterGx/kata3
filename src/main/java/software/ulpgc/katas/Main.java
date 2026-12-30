package software.ulpgc.katas;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;

public class Main {
    private static final String DEMO_BOOKS_JSON = """
            [
              {"id": 1, "title": "The Island", "year": 2020},
              {"id": 2, "title": "Dune", "year": 1965}
            ]
            """;

    public static void main(String[] args) {
        try {
            if (args.length == 0) {
                runLocalDemo();
                return;
            }
            URI uri = URI.create(args[0]);
            Path output = Path.of(args.length >= 2 ? args[1] : "target/catalog-summary.json");
            long timeoutMs = args.length >= 3 ? Long.parseLong(args[2]) : 3000L;
            execute(uri, output, Duration.ofMillis(timeoutMs));
        } catch (ApiException e) {
            System.err.println("[" + e.kind() + "] " + e.getMessage());
            System.exit(1);
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error de ejecución: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void runLocalDemo() throws IOException, ApiException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/books", exchange -> {
            byte[] body = DEMO_BOOKS_JSON.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            exchange.sendResponseHeaders(200, body.length);
            try (var out = exchange.getResponseBody()) {
                out.write(body);
            }
        });
        server.start();
        try {
            int port = server.getAddress().getPort();
            URI uri = URI.create("http://127.0.0.1:" + port + "/books");
            execute(uri, Path.of("target/catalog-summary.json"), Duration.ofSeconds(3));
        } finally {
            server.stop(0);
        }
    }

    private static void execute(URI uri, Path output, Duration timeout) throws ApiException, IOException {
        var client = new BookApiClient(timeout);
        var transformer = new CatalogTransformer();
        var writer = new JsonSummaryWriter();

        var books = client.fetchBooks(uri);
        var summary = transformer.summarize(books);
        writer.write(summary, output);

        System.out.println("Salida guardada en: " + output);
        System.out.println(writer.toJson(summary));
    }
}
