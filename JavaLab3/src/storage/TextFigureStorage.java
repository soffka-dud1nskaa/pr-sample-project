package storage;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import exceptions.InvalidFigureParameterException;
import exceptions.InvalidFigureRecordException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TextFigureStorage implements FigureStorage {

    @Override
    public List<Figure> read(Path path)
            throws IOException, InvalidFigureRecordException {

        List<Figure> figures = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                try {
                    String[] parts = line.split(";");

                    if (parts[0].equals("CIRCLE") && parts.length == 2) {
                        double radius = Double.parseDouble(parts[1]);
                        figures.add(new Circle(radius));

                    } else if (parts[0].equals("RECTANGLE") && parts.length == 3) {
                        double width = Double.parseDouble(parts[1]);
                        double height = Double.parseDouble(parts[2]);
                        figures.add(new Rectangle(width, height));

                    } else {
                        throw new IllegalArgumentException(
                                "Неизвестный тип фигуры или неправильное количество параметров"
                        );
                    }

                } catch (InvalidFigureParameterException | IllegalArgumentException e) {
                    throw new InvalidFigureRecordException(
                            "Ошибка в строке " + lineNumber + ": " + e.getMessage(),
                            e
                    );
                }
            }
        }

        return figures;
    }

    @Override
    public void write(Path path, List<Figure> figures) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                path, StandardCharsets.UTF_8)) {

            for (Figure figure : figures) {

                if (figure instanceof Circle circle) {
                    writer.write("CIRCLE;" + circle.getRadius());

                } else if (figure instanceof Rectangle rectangle) {
                    writer.write("RECTANGLE;"
                            + rectangle.getWidth() + ";"
                            + rectangle.getHeight());
                }

                writer.newLine();
            }
        }
    }
}