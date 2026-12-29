package service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

/** Membaca dan menulis file CSV. */
public class FileManager {
    private final Path file;

    public FileManager(String path) { file = Paths.get(path); }

    public List<String> baca() throws IOException {
        return Files.exists(file) ? Files.readAllLines(file, StandardCharsets.UTF_8) : List.of();
    }

    public void tulis(List<String> baris) throws IOException {
        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.write(file, baris, StandardCharsets.UTF_8);
    }
}
