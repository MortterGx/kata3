package software.ulpgc.katas;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonSummaryWriter {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public String toJson(CatalogSummary summary) {
        return gson.toJson(summary);
    }

    public void write(CatalogSummary summary, Path destination) throws IOException {
        Path parent = destination.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(destination, toJson(summary) + "\n", StandardCharsets.UTF_8);
    }

    public void write(CatalogSummary summary, OutputStream out) throws IOException {
        out.write((toJson(summary) + "\n").getBytes(StandardCharsets.UTF_8));
        out.flush();
    }
}
