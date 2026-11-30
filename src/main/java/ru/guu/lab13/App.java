package ru.guu.lab13;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField firstField = new TextField();
    private final TextField secondField = new TextField();
    private final Label resultLabel = new Label();
    private final Label errorLabel = new Label();

    @Override
    public void start(Stage stage) {
        Label title = new Label("Сумма двух чисел");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        firstField.setPromptText("Первое число, например 2");
        secondField.setPromptText("Второе число, например 3.5");

        Button calculateButton = new Button("Вычислить");
        calculateButton.setDefaultButton(true);
        calculateButton.setOnAction(event -> calculate());

        // Кнопка «Очистить» очищает поля, результат и сообщение об ошибке.
        Button clearButton = new Button("Очистить");
        clearButton.setOnAction(event -> clearForm());

        HBox buttons = new HBox(10, calculateButton, clearButton);

        resultLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #1b5e20;");
        errorLabel.setStyle("-fx-text-fill: #b00020;");
        errorLabel.setWrapText(true);
        errorLabel.setMinHeight(40);

        VBox root = new VBox(10,
                title,
                new Label("Первое число:"), firstField,
                new Label("Второе число:"), secondField,
                buttons,
                resultLabel,
                errorLabel);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_LEFT);
        root.setPrefWidth(380);

        // Enter во втором поле запускает тот же расчёт, что и кнопка.
        secondField.setOnAction(event -> calculate());

        Scene scene = new Scene(root, 400, 360);
        stage.setTitle("ЛЗ13 — калькулятор суммы");
        stage.setScene(scene);
        stage.setMinWidth(360);
        stage.setMinHeight(320);
        stage.show();
        firstField.requestFocus();
    }

    /** Читает поля, проверяет ввод и показывает сумму либо понятную ошибку. */
    private void calculate() {
        errorLabel.setText("");
        String firstText = firstField.getText() == null ? "" : firstField.getText().trim();
        String secondText = secondField.getText() == null ? "" : secondField.getText().trim();

        if (firstText.isEmpty() || secondText.isEmpty()) {
            resultLabel.setText("");
            errorLabel.setText("Введите оба числа: пустое поле не является числом.");
            return;
        }

        double first;
        double second;
        try {
            first = Double.parseDouble(firstText);
            second = Double.parseDouble(secondText);
        } catch (NumberFormatException e) {
            resultLabel.setText("");
            errorLabel.setText("Некорректное число. Используйте цифры и точку как разделитель, "
                    + "например 3.5.");
            return;
        }

        // Double.parseDouble принимает Infinity и NaN — для суммы они не подходят.
        if (!Double.isFinite(first) || !Double.isFinite(second)) {
            resultLabel.setText("");
            errorLabel.setText("Числа должны быть конечными (без Infinity и NaN).");
            return;
        }

        double sum = first + second;
        resultLabel.setText("Сумма: " + format(sum));
        errorLabel.setText("");
    }

    /** Целое значение показываем без «.0», дробное — с точкой. */
    private String format(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    /** Очищает форму и возвращает фокус в первое поле. */
    private void clearForm() {
        firstField.clear();
        secondField.clear();
        resultLabel.setText("");
        errorLabel.setText("");
        firstField.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
