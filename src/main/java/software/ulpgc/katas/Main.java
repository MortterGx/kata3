package software.ulpgc.katas;

import java.io.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) {
        try (InputStream input = args.length == 0 ? Main.class.getResourceAsStream("/users.tsv")
                : Files.newInputStream(Path.of(args[0]))) {
            if (input == null) throw new IOException("Recurso ausente");
            new JsonWriter().write(new UserReader().read(input), System.out);
            System.out.println();
        } catch (IOException e) {
            System.err.println("No se pudieron transformar los datos: " + e.getMessage());
        }
    }
}
