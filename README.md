# Kata 3 · Cliente de servicio web y JSON

Consumir un servicio web que devuelve JSON mediante `java.net.http.HttpClient`, deserializar la respuesta con Gson, transformarla y escribir el resultado en un fichero JSON UTF-8.

## Objetivo

- Realizar peticiones GET con `HttpClient`, URL y timeout configurables.
- Comprobar el código de estado HTTP antes de deserializar la respuesta.
- Distinguir errores HTTP (`HTTP_ERROR`), fallos de conexión o timeout (`CONNECTION_OR_TIMEOUT`) y JSON inválido (`INVALID_JSON`).
- Deserializar la entrada a DTOs (`BookDto`) con Gson y transformar en una clase libre de HTTP y Gson (`CatalogTransformer`).
- Serializar con Gson el resultado (`CatalogSummary`) a un fichero UTF-8.

## Entorno y dependencias

- JDK 17 (`ms-17`).
- Maven 3.9 o compatible.
- `com.google.code.gson:gson:2.14.0`
- `org.junit.jupiter:junit-jupiter:5.11.4` (scope `test`)

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
```

Sin argumentos, `Main` levanta un servidor HTTP local temporal con `/books`, ejecuta el flujo completo y guarda `target/catalog-summary.json`.

Con argumentos (`<url> [rutaSalida] [timeoutMs]`):

```powershell
mvn exec:java -Dexec.args="http://127.0.0.1:8080/books target/catalog-summary.json 3000"
```

Clase principal: `software.ulpgc.katas.Main`.

## Contrato y ejemplo de entrada / salida

Petición: `GET /books` (`Accept: application/json`)

Entrada JSON:

```json
[
  {"id": 1, "title": "The Island", "year": 2020},
  {"id": 2, "title": "Dune", "year": 1965}
]
```

Salida generada en UTF-8:

```json
{
  "titles": [
    "The Island",
    "Dune"
  ],
  "total": 2
}
```

## Estructura

- `src/main/java/software/ulpgc/katas/BookDto.java` — DTO de entrada.
- `src/main/java/software/ulpgc/katas/CatalogSummary.java` — DTO de salida.
- `src/main/java/software/ulpgc/katas/ApiException.java` — errores diferenciados.
- `src/main/java/software/ulpgc/katas/BookApiClient.java` — cliente `HttpClient` + deserialización Gson.
- `src/main/java/software/ulpgc/katas/CatalogTransformer.java` — transformación pura de dominio.
- `src/main/java/software/ulpgc/katas/JsonSummaryWriter.java` — escritura JSON UTF-8 con Gson.
- `src/main/java/software/ulpgc/katas/Main.java` — configuración y ejecución (demo local o URL externa).
- `src/test/java/software/ulpgc/katas/BookApiClientTest.java` — pruebas contra servidor HTTP local efímero.

## Verificación

- `mvn clean test` verifica: respuesta conocida y fichero JSON generado, error HTTP 500, JSON inválido, timeout, fallo de conexión y transformación pura.

## Repeticiones

- Pendiente registrar las tres repeticiones personales en sesiones separadas.

## Vídeo

- Pendiente de grabar y enlazar (máximo 7 minutos).
