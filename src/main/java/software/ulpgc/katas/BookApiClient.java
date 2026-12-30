package software.ulpgc.katas;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;

public class BookApiClient {
    private static final Type BOOK_LIST_TYPE = new TypeToken<List<BookDto>>() {}.getType();

    private final HttpClient httpClient;
    private final Gson gson;
    private final Duration timeout;

    public BookApiClient(Duration timeout) {
        this.timeout = timeout;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();
        this.gson = new Gson();
    }

    public List<BookDto> fetchBooks(URI uri) throws ApiException {
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(timeout)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException(ApiException.Kind.CONNECTION_OR_TIMEOUT,
                    "Petición interrumpida al conectar con " + uri, e);
        } catch (IOException e) {
            throw new ApiException(ApiException.Kind.CONNECTION_OR_TIMEOUT,
                    "Fallo de conexión o tiempo de espera agotado al consultar " + uri + ": " + e.getMessage(), e);
        }

        int status = response.statusCode();
        if (status < 200 || status >= 300) {
            throw new ApiException(ApiException.Kind.HTTP_ERROR,
                    "Error HTTP " + status + " al consultar " + uri, status);
        }

        try {
            List<BookDto> books = gson.fromJson(response.body(), BOOK_LIST_TYPE);
            if (books == null) {
                throw new ApiException(ApiException.Kind.INVALID_JSON,
                        "Respuesta JSON vacía o nula recibida de " + uri, status);
            }
            return List.copyOf(books);
        } catch (JsonParseException e) {
            throw new ApiException(ApiException.Kind.INVALID_JSON,
                    "Respuesta JSON inválida recibida de " + uri + ": " + e.getMessage(), status, e);
        }
    }
}
