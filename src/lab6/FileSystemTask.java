package lab6;

import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;

public class FileSystemTask {

    public static void main(String[] args) throws IOException {

        Path root = Paths.get("Dudinskaya");
        Files.createDirectories(root);

        Path originalFile = root.resolve("Sofia.txt");
        Files.writeString(originalFile, "Лабораторная работа № 6");

        Path dir1 = root.resolve("dir1");
        Path dir2 = dir1.resolve("dir2");
        Path dir3 = dir2.resolve("dir3");

        Files.createDirectories(dir3);

        Files.copy(originalFile, dir3.resolve("Sofia.txt"),
                StandardCopyOption.REPLACE_EXISTING);

        Files.createFile(dir1.resolve("file1.txt"));

        Files.createFile(dir2.resolve("file2.txt"));

        System.out.println("Содержимое папки Dudinskaya:");
        printTree(root);

        deleteDirectory(dir1);

        System.out.println("\nПосле удаления dir1:");
        printTree(root);
    }

    public static void printTree(Path path) throws IOException {

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
            for (Path item : stream) {

                if (Files.isDirectory(item)) {
                    System.out.println("D: " + item);
                    printTree(item);
                } else {
                    System.out.println("F: " + item);
                }
            }
        }
    }

    public static void deleteDirectory(Path path) throws IOException {

        if (!Files.exists(path)) {
            return;
        }

        try (var walk = Files.walk(path)) {
            for (Path item : walk.sorted(Comparator.reverseOrder()).toList()) {
                Files.delete(item);
            }
        }
    }
}