package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonParser;

class JsonWriterTest {
    InputStream input(String text) { return new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)); }
    @Test void producesValidJsonAndCountsInvalidRows() throws Exception {
        var batch = new UserReader().read(input("name\tcity\nAna\tMadrid\ninvalid\n"));
        var output = new ByteArrayOutputStream();
        new JsonWriter().write(batch, output);
        var json = JsonParser.parseString(output.toString(StandardCharsets.UTF_8)).getAsJsonObject();
        assertEquals(1, json.getAsJsonArray("users").size());
        assertEquals(1, json.getAsJsonObject("metadata").get("discarded").getAsInt());
    }
    @Test void matchesExpectedExample() throws Exception {
        try (var input = getClass().getResourceAsStream("/users.tsv");
             var expected = getClass().getResourceAsStream("/expected.json")) {
            var output = new ByteArrayOutputStream();
            new JsonWriter().write(new UserReader().read(input), output);
            assertEquals(JsonParser.parseReader(new InputStreamReader(expected, StandardCharsets.UTF_8)),
                    JsonParser.parseString(output.toString(StandardCharsets.UTF_8)));
        }
    }
    @Test void acceptsEmptyDataset() throws Exception {
        assertTrue(new UserReader().read(input("")).users().isEmpty());
    }
}
