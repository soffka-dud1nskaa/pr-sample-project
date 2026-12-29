package storage;

import geometry2d.Figure;
import exceptions.InvalidFigureRecordException;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BinaryFigureStorage implements FigureStorage {

    @Override
    public List<Figure> read(Path path)
            throws IOException, InvalidFigureRecordException,
            ClassNotFoundException {

        try (ObjectInputStream input = new ObjectInputStream(
                Files.newInputStream(path))) {

            Object object = input.readObject();

            if (!(object instanceof List<?> list)) {
                throw new InvalidFigureRecordException(
                        "В файле не найден список фигур"
                );
            }

            List<Figure> figures = new ArrayList<>();

            for (Object item : list) {
                if (!(item instanceof Figure figure)) {
                    throw new InvalidFigureRecordException(
                            "В списке обнаружен объект, который не является фигурой"
                    );
                }

                figures.add(figure);
            }

            return figures;
        }
    }

    @Override
    public void write(Path path, List<Figure> figures)
            throws IOException {

        try (ObjectOutputStream output = new ObjectOutputStream(
                Files.newOutputStream(path))) {

            output.writeObject(figures);
        }
    }
}
