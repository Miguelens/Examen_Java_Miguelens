import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage escenario) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/vista/inicio.fxml")
        );

        Scene escena = new Scene(loader.load());

        escenario.setTitle("Miguelens");
        escenario.setScene(escena);
        escenario.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}