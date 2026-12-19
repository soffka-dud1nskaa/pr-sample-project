package lab7;

public class Main {

    public static void main(String[] args) throws Exception {

        DatabaseInitializer.initialize();

        // 1. Вывод всех композиций
        MusicService.showAllMusic();

        // 2. Фильтрация композиций
        MusicService.showFilteredMusic();

        // 3. Добавление любимой композиции
        MusicService.addFavoriteMusic(11, "It's My Life — Bon Jovi");

        //4. Загрузка данных из JSON
        LibraryService.createTables();

        LibraryData data = JsonImporter.readJson();

        LibraryService.importBooks(data);

        LibraryService.importVisitors(data);

        LibraryService.showBooksSortedByYear();

        LibraryService.showBooksBefore2000();

        LibraryService.addMyself();

        LibraryService.addFavoriteBooks();

        LibraryService.showMyFavoriteBooks();

        LibraryService.deleteTables();

    }
}
