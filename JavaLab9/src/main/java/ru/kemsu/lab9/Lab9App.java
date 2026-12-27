package ru.kemsu.lab9;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Lab9App extends Application {

    @Override
    public void start(Stage stage) {

        Button calculatorButton = new Button("Калькулятор");
        Button figuresButton = new Button("Геометрические фигуры");

        calculatorButton.setMaxWidth(Double.MAX_VALUE);
        figuresButton.setMaxWidth(Double.MAX_VALUE);

        calculatorButton.setOnAction(event ->
                openWindow("calculator.fxml", "Калькулятор"));

        figuresButton.setOnAction(event ->
                openWindow("figures.fxml", "Геометрические фигуры"));

        VBox root = new VBox(15, calculatorButton, figuresButton);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");

        stage.setTitle("Лабораторная работа № 9");
        stage.setScene(new Scene(root, 350, 200));
        stage.setMinWidth(350);
        stage.setMinHeight(200);
        stage.show();
    }

    private void openWindow(String file, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ru/kemsu/lab9/" + file)
            );

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.initStyle(javafx.stage.StageStyle.DECORATED);
            stage.setResizable(true);
            stage.setTitle(title);
            stage.setScene(new Scene(root, 800, 600));
            stage.setResizable(true);
            stage.setMinWidth(400);
            stage.setMinHeight(350);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
