package software.ulpgc.katas;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import software.ulpgc.katas.dtos.User;

public class UserReader {
    public record Batch(List<User> users, int discarded) {}
    public Batch read(InputStream input) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        String header = reader.readLine();
        if (header == null) return new Batch(List.of(), 0);
        if (!header.equals("name\tcity")) throw new IOException("Cabecera incorrecta");
        List<User> users = new ArrayList<>();
        int discarded = 0;
        String row;
        var parser = new UserParser();
        while ((row = reader.readLine()) != null) {
            var user = parser.parse(row);
            if (user.isPresent()) users.add(user.get()); else discarded++;
        }
        return new Batch(List.copyOf(users), discarded);
    }
}
