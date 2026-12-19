package lab7;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class MusicService {


    public static void showAllMusic() throws Exception {
        String sql = "SELECT * FROM study.music";

        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            System.out.println("\nВсе музыкальные композиции:");

            while (resultSet.next()) {
                System.out.println(
                        resultSet.getInt("id") + ". " +
                                resultSet.getString("name")
                );
            }
        }
    }


    public static void showFilteredMusic() throws Exception {
        String sql = """
            SELECT * FROM study.music
            WHERE LOWER(name) NOT LIKE '%m%'
            AND LOWER(name) NOT LIKE '%t%'
            """;

        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            System.out.println("\nКомпозиции без букв m и t:");

            while (resultSet.next()) {
                System.out.println(resultSet.getString("name"));
            }
        }
    }


    public static void addFavoriteMusic(int id, String name) throws Exception {

        String sql = """
        MERGE INTO study.music (id, name)
        KEY (id)
        VALUES (?, ?)
        """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.setString(2, name);
            statement.executeUpdate();

            System.out.println("\nЛюбимая композиция добавлена: " + name);
        }
    }
}