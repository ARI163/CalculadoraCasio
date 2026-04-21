import javafx.application.Application;
import javafx.stage.Stage;
import ui.CalculatorUI;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        CalculatorUI ui = new CalculatorUI();
        ui.start(stage); // Llama a la interfaz
    }

    public static void main(String[] args) {
        launch(args); // Inicia JavaFX
    }
}
