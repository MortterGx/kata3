package software.ulpgc.katas;

import com.google.gson.Gson;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import software.ulpgc.katas.dtos.User;

public class JsonWriter {
    public record Metadata(int accepted, int discarded) {}
    public record Result(List<User> users, Metadata metadata) {}
    public void write(UserReader.Batch batch, OutputStream output) throws IOException {
        var result = new Result(batch.users(), new Metadata(batch.users().size(), batch.discarded()));
        output.write(new Gson().toJson(result).getBytes(StandardCharsets.UTF_8));
    }
}
