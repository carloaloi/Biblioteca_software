package noorg.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileUtils {

    public static String readAllFile(String filePath) throws IOException {
        Path path = createFile(filePath);

        return new String(Files.readAllBytes(path));
    }

    public static List<String> readAllLines(String filePath) throws IOException {
        Path path = createFile(filePath);

        return Files.readAllLines(path);
    }

    public static void saveToFile(String filePath, String content) throws IOException {
        Path path = createFile(filePath);

        Files.write(path, content.getBytes());
    }

    public static void saveToFile(String filePath, List<String> lines) throws IOException {
        Path path = createFile(filePath);

        Files.write(path, lines);
    }

    private static Path createFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            Files.createFile(path);
        }
        return path;
    }
}