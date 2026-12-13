package miguelens.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class EquiposController {


    @FXML
    private ComboBox<String> cmbTipoEquipo;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    public void initialize() {
        cmbTipoEquipo.getItems().addAll("Cámara", "Lente");
    }

    @FXML
    public void registrarEquipo() {
        System.out.println("Botón Registrar equipo presionado");
    }
}

