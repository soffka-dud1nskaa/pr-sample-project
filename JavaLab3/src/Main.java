import geometry2d.Figure;
import geometry3d.Cylinder;
import storage.TextFigureStorage;
import storage.BinaryFigureStorage;
import exceptions.InvalidFigureRecordException;
import exceptions.InvalidFigureParameterException;

import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введите путь к текстовому файлу: ");
            Path textPath = Path.of(scanner.nextLine());

            System.out.print("Введите путь к бинарному файлу: ");
            Path binaryPath = Path.of(scanner.nextLine());

            TextFigureStorage textStorage = new TextFigureStorage();
            BinaryFigureStorage binaryStorage = new BinaryFigureStorage();

            List<Figure> figures = textStorage.read(textPath);

            System.out.println("\nПрочитанные фигуры:");

            for (Figure figure : figures) {
                System.out.println(figure);
                System.out.println("Площадь: " + figure.area());
                System.out.println("Периметр: " + figure.perimeter());
                System.out.println();
            }

            if (figures.isEmpty()) {
                System.out.println("Список фигур пуст. Цилиндр не создан.");
            } else {
                Random random = new Random();

                Figure base = figures.get(random.nextInt(figures.size()));

                System.out.print("Введите высоту цилиндра: ");
                double height = Double.parseDouble(scanner.nextLine());

                Cylinder cylinder = new Cylinder(base, height);

                System.out.println("\nСоздан цилиндр:");
                System.out.println(cylinder);
            }

            binaryStorage.write(binaryPath, figures);
            List<Figure> restoredFigures = binaryStorage.read(binaryPath);

            System.out.println("\nФигуры, прочитанные из бинарного файла:");

            for (Figure figure : restoredFigures) {
                System.out.println(figure);
            }

            System.out.println("\nСписок успешно сохранён в бинарный файл.");

        } catch (InvalidFigureRecordException
                 | InvalidFigureParameterException
                 | java.io.IOException
                 | ClassNotFoundException
                 | NumberFormatException e) {

            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}