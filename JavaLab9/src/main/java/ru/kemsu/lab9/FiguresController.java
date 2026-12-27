package ru.kemsu.lab9;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;

import javafx.fxml.FXML;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Shape;

import java.util.Random;

public class FiguresController {

    @FXML
    private Pane canvas;

    private final Random random = new Random();

    private double mouseOffsetX;
    private double mouseOffsetY;

    @FXML
    public void addCircle() {
        double radius = 25 + random.nextInt(36);

        Figure figure = new Circle(radius);

        Ellipse circle = new Ellipse(radius, radius);
        circle.setFill(randomColor());
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(1.5);

        circle.setLayoutX(randomPosition(canvas.getWidth(), radius));
        circle.setLayoutY(randomPosition(canvas.getHeight(), radius));

        circle.setUserData(figure);

        configureShape(circle);
        canvas.getChildren().add(circle);
    }

    @FXML
    public void addRectangle() {
        double width = 50 + random.nextInt(81);
        double height = 40 + random.nextInt(71);

        Figure figure = new Rectangle(width, height);

        javafx.scene.shape.Rectangle rectangle =
                new javafx.scene.shape.Rectangle(width, height);

        rectangle.setFill(randomColor());
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(1.5);

        rectangle.setLayoutX(randomPosition(canvas.getWidth(), width));
        rectangle.setLayoutY(randomPosition(canvas.getHeight(), height));

        rectangle.setUserData(figure);

        configureShape(rectangle);
        canvas.getChildren().add(rectangle);
    }

    private void configureShape(Shape shape) {

        shape.setOnMousePressed(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                mouseOffsetX = event.getX();
                mouseOffsetY = event.getY();

                shape.toFront();
                event.consume();
            }

            if (event.getButton() == MouseButton.SECONDARY) {
                shape.setFill(randomColor());
                event.consume();
            }
        });

        shape.setOnMouseDragged(event -> {
            if (event.isPrimaryButtonDown()) {
                double newX = event.getSceneX()
                        - canvas.localToScene(0, 0).getX()
                        - mouseOffsetX;

                double newY = event.getSceneY()
                        - canvas.localToScene(0, 0).getY()
                        - mouseOffsetY;

                shape.setLayoutX(Math.max(0,
                        Math.min(newX, canvas.getWidth() - shape.getBoundsInLocal().getWidth())));

                shape.setLayoutY(Math.max(0,
                        Math.min(newY, canvas.getHeight() - shape.getBoundsInLocal().getHeight())));

                event.consume();
            }
        });
    }

    private Color randomColor() {
        return Color.color(
                random.nextDouble(),
                random.nextDouble(),
                random.nextDouble()
        );
    }

    private double randomPosition(double available, double size) {
        if (available <= size) {
            return 5;
        }

        return 5 + random.nextDouble() * (available - size - 10);
    }
}