package software.ulpgc.katas;

import java.util.Optional;
import software.ulpgc.katas.dtos.User;

public class UserParser {
    public Optional<User> parse(String row) {
        String[] fields = row.split("\t", -1);
        if (fields.length != 2 || fields[0].isBlank() || fields[1].isBlank()) return Optional.empty();
        return Optional.of(new User(fields[0].strip(), fields[1].strip()));
    }
}
