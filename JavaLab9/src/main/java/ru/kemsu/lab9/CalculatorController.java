package ru.kemsu.lab9;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {

    @FXML
    private TextField display;

    private double firstNumber = 0;
    private String operation = "";
    private boolean startNewNumber = true;

    @FXML
    public void initialize() {
        display.setText("0");
    }

    @FXML
    private void numberClick(javafx.event.ActionEvent event) {
        Button button = (Button) event.getSource();
        String number = button.getText();

        if (startNewNumber || display.getText().equals("0")) {
            display.setText(number);
            startNewNumber = false;
        } else {
            display.appendText(number);
        }
    }

    @FXML
    private void decimalClick() {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.appendText(".");
        }
    }

    @FXML
    private void operationClick(javafx.event.ActionEvent event) {
        Button button = (Button) event.getSource();

        try {
            if (!operation.isEmpty() && !startNewNumber) {
                calculate();
            }

            firstNumber = Double.parseDouble(display.getText());
            operation = button.getText();
            startNewNumber = true;

        } catch (NumberFormatException e) {
            showError("Некорректное число!");
        }
    }

    @FXML
    private void equalsClick() {
        if (operation.isEmpty()) {
            return;
        }

        try {
            calculate();
            operation = "";
            startNewNumber = true;
        } catch (NumberFormatException e) {
            showError("Некорректное число!");
        }
    }

    private void calculate() {
        double secondNumber = Double.parseDouble(display.getText());
        double result;

        switch (operation) {
            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber == 0) {
                    showError("На ноль делить нельзя!");
                    clearClick();
                    return;
                }
                result = firstNumber / secondNumber;
                break;

            default:
                return;
        }

        if (!Double.isFinite(result)) {
            showError("Результат выходит за допустимые пределы!");
            clearClick();
            return;
        }

        display.setText(formatResult(result));
        firstNumber = result;
    }

    @FXML
    private void signClick() {
        double number = Double.parseDouble(display.getText());
        display.setText(formatResult(-number));
    }

    @FXML
    private void clearClick() {
        display.setText("0");
        firstNumber = 0;
        operation = "";
        startNewNumber = true;
    }

    @FXML
    private void handleKeyPressed(KeyEvent event) {
        KeyCode code = event.getCode();

        if (code.isDigitKey() || code.isKeypadKey()) {
            String value = event.getText();
            if (value != null && value.matches("[0-9]")) {
                if (startNewNumber || display.getText().equals("0")) {
                    display.setText(value);
                    startNewNumber = false;
                } else {
                    display.appendText(value);
                }
            }
        } else if (code == KeyCode.PERIOD || code == KeyCode.COMMA) {
            decimalClick();
        } else if (code == KeyCode.ADD || code == KeyCode.PLUS) {
            setOperation("+");
        } else if (code == KeyCode.SUBTRACT || code == KeyCode.MINUS) {
            setOperation("-");
        } else if (code == KeyCode.MULTIPLY) {
            setOperation("*");
        } else if (code == KeyCode.DIVIDE || code == KeyCode.SLASH) {
            setOperation("/");
        } else if (code == KeyCode.ENTER) {
            equalsClick();
        } else if (code == KeyCode.ESCAPE) {
            clearClick();
        } else if (code == KeyCode.BACK_SPACE) {
            String text = display.getText();
            if (text.length() > 1) {
                display.setText(text.substring(0, text.length() - 1));
            } else {
                display.setText("0");
            }
        }

        event.consume();
    }

    private void setOperation(String value) {
        if (!operation.isEmpty() && !startNewNumber) {
            calculate();
        }

        firstNumber = Double.parseDouble(display.getText());
        operation = value;
        startNewNumber = true;
    }

    private String formatResult(double number) {
        if (number == Math.floor(number)
                && Math.abs(number) < 1e15) {
            return String.valueOf((long) number);
        }
        return String.valueOf(number);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText("Ошибка калькулятора");
        alert.setContentText(message);
        alert.showAndWait();
    }
}