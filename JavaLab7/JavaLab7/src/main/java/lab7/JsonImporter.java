package lab7;

import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class JsonImporter {

    public static LibraryData readJson() throws Exception {

        try (InputStream input = JsonImporter.class
                .getClassLoader()
                .getResourceAsStream("books.json")) {

            if (input == null) {
                throw new IllegalStateException("Файл books.json не найден");
            }

            try (InputStreamReader reader =
                         new InputStreamReader(input, StandardCharsets.UTF_8)) {

                Gson gson = new Gson();
                return gson.fromJson(reader, LibraryData.class);
            }
        }
    }
}
