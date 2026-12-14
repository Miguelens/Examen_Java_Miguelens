package miguelens.controlador;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Platform;

public class InicioController {

    public void salir(){
        Platform.exit();
    }

    public void abrirEquipos() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/vista/equipos.fxml"));

            Scene escena = new Scene(loader.load());

            Stage ventana = new Stage();
            ventana.setTitle("Miguelens - Aministracion de equipos");
            ventana.setScene(escena);
            ventana.show();
    } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void abrirClientes() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/vista/clientes.fxml")
            );

            Scene escena = new Scene(loader.load());

            Stage ventana = new Stage();
            ventana.setTitle("Miguelens - Administración de clientes");
            ventana.setScene(escena);
            ventana.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
