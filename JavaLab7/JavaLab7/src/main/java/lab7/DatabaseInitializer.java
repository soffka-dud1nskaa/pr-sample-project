package lab7;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() throws Exception {

        try (InputStream input = DatabaseInitializer.class
                .getClassLoader()
                .getResourceAsStream("music-create.sql")) {

            if (input == null) {
                throw new IllegalStateException("Файл music-create.sql не найден");
            }

            String sql = new String(input.readAllBytes(), StandardCharsets.UTF_8);

            try (Connection connection = Database.getConnection();
                 Statement statement = connection.createStatement()) {

                for (String command : sql.split(";")) {
                    if (!command.isBlank()) {
                        statement.execute(command);
                    }
                }
            }
        }
    }
}