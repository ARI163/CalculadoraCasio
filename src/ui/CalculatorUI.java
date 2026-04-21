package ui;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import logic.CalculatorLogic;

public class CalculatorUI {

    private TextField display = new TextField();
    private boolean shift = false;

    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setStyle("-fx-background-color: #1e1e1e; -fx-padding: 10;");

        // 🔲 DISPLAY tipo LCD
        display.setPrefHeight(60);
        display.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-background-color: #cfe3cf;" +
            "-fx-text-fill: black;" +
            "-fx-border-color: black;"
        );

        grid.add(display, 0, 0, 5, 1);

        String[][] botones = {
            {"SHIFT", "(", ")", "DEL", "AC"},
            {"sin", "cos", "tan", "log", "ln"},
            {"7", "8", "9", "/", "^"},
            {"4", "5", "6", "*", "√"},
            {"1", "2", "3", "-", "="},
            {"0", ".", "+", "", ""}
        };

        for (int i = 0; i < botones.length; i++) {
            for (int j = 0; j < botones[i].length; j++) {

                String texto = botones[i][j];
                if (texto.isEmpty()) continue;

                Button btn = new Button(texto);
                estiloBoton(btn, texto);

                btn.setOnAction(e -> manejarEntrada(texto));

                grid.add(btn, j, i + 1);
            }
        }

        Scene scene = new Scene(grid, 340, 380);
        stage.setTitle("Calculadora Científica");
        stage.setScene(scene);
        stage.show();
    }

    // 🎨 ESTILO DE BOTONES
    private void estiloBoton(Button btn, String texto) {

        if (texto.matches("[0-9.]")) {
            btn.setStyle("-fx-background-color: #2b2b2b; -fx-text-fill: white;");
        } else if (texto.equals("=")) {
            btn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");
        } else if (texto.equals("SHIFT")) {
            btn.setStyle("-fx-background-color: #f1c40f; -fx-text-fill: black;");
        } else if (texto.equals("sin") || texto.equals("cos") || texto.equals("tan")
                || texto.equals("log") || texto.equals("ln") || texto.equals("√")) {
            btn.setStyle("-fx-background-color: #555; -fx-text-fill: white;");
        } else {
            btn.setStyle("-fx-background-color: #444; -fx-text-fill: white;");
        }

        btn.setPrefSize(60, 45);
    }

    // 🧠 MANEJO DE ENTRADA
    private void manejarEntrada(String valor) {

        switch (valor) {

            case "SHIFT":
                shift = !shift;
                break;

            case "AC":
                display.clear();
                break;

            case "DEL":
                if (!display.getText().isEmpty()) {
                    display.setText(display.getText().substring(0, display.getText().length() - 1));
                }
                break;

            case "=":
                try {
                    String expr = display.getText();
                    double result = CalculatorLogic.evaluar(expr);
                    display.setText(String.valueOf(result));
                } catch (Exception e) {
                    display.setText("Error");
                }
                break;

            case "sin":
                display.appendText(shift ? "asin(" : "sin(");
                break;

            case "cos":
                display.appendText(shift ? "acos(" : "cos(");
                break;

            case "tan":
                display.appendText(shift ? "atan(" : "tan(");
                break;

            case "log":
                display.appendText("log(");
                break;

            case "ln":
                display.appendText("log("); // exp4j usa log
                break;

            case "√":
                display.appendText("sqrt(");
                break;

            default:
                display.appendText(valor);
        }
    }
}