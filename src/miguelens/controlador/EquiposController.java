package miguelens.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import miguelens.Inventario;
import miguelens.Camara;
import miguelens.Lente;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import miguelens.EquipoFotografico;
import javafx.collections.FXCollections;
import javafx.scene.control.cell.PropertyValueFactory;



public class EquiposController {

    @FXML
    private ComboBox<String> cmbTipoEquipo;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtResolucion;

    @FXML
    private ComboBox<String> cmbTipoSensor;

    @FXML
    private TextField txtDistanciaFocal;

    @FXML
    private TextField txtApertura;

    @FXML
    private TableView<EquipoFotografico> tblEquipos;

    @FXML
    private TableColumn<EquipoFotografico, String> colCodigo;

    @FXML
    private TableColumn<EquipoFotografico, String> colTipo;

    @FXML
    private TableColumn<EquipoFotografico, String> colMarca;

    @FXML
    private TableColumn<EquipoFotografico, String> colModelo;

    @FXML
    private TableColumn<EquipoFotografico, String> colEstado;

    private Inventario inventario = new Inventario();

    @FXML
    public void initialize() {
        cmbTipoEquipo.getItems().addAll("Cámara", "Lente");

        cmbTipoSensor.getItems().addAll(
                "APS-C",
                "Full Frame",
                "Micro Cuatro Tercios"
        );
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colTipo.setCellValueFactory(datos -> {
            EquipoFotografico equipo = datos.getValue();

            String tipo = equipo instanceof Camara ? "Cámara" : "Lente";

            return new javafx.beans.property.SimpleStringProperty(tipo);
        });

        cambiarTipoEquipo();
    }
    private void actualizarTabla() {
        tblEquipos.setItems(
                FXCollections.observableArrayList(inventario.getEquipos())
        );
    }

    @FXML
    public void cambiarTipoEquipo() {
        boolean esCamara = "Cámara".equals(cmbTipoEquipo.getValue());
        boolean esLente = "Lente".equals(cmbTipoEquipo.getValue());

        txtResolucion.setVisible(esCamara);
        txtResolucion.setManaged(esCamara);

        cmbTipoSensor.setVisible(esCamara);
        cmbTipoSensor.setManaged(esCamara);

        txtDistanciaFocal.setVisible(esLente);
        txtDistanciaFocal.setManaged(esLente);

        txtApertura.setVisible(esLente);
        txtApertura.setManaged(esLente);
    }

    @FXML
    public void registrarEquipo() {
        String tipo = cmbTipoEquipo.getValue();
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        String tipoSensor = cmbTipoSensor.getValue();

        if (tipo == null) {
            mostrarError("Debes seleccionar el tipo de equipo.");
            return;
        }

        if (marca.isBlank() || modelo.isBlank()) {
            mostrarError("Debes ingresar la marca y el modelo.");
            return;
        }

        if ("Cámara".equals(tipo)) {

            if (tipoSensor == null) {
                mostrarError("Debes seleccionar el tipo de sensor.");
                return;
            }

            if (txtResolucion.getText().isBlank()) {
                mostrarError("Debes ingresar la resolución de la cámara.");
                return;
            }

            int resolucion;

            try {
                resolucion = Integer.parseInt(txtResolucion.getText());
            } catch (NumberFormatException e) {
                mostrarError("La resolución debe ser un número entero.");
                return;
            }
            if (resolucion < 12 || resolucion > 60) {
                mostrarError("La resolución debe estar entre 12 y 60 megapíxeles.");
                return;
            }


            Camara camara = new Camara(marca, modelo, resolucion, tipoSensor);
            inventario.agregarEquipo(camara);
            actualizarTabla();
            mostrarMensaje("Cámara registrada correctamente.");
            limpiarFormulario();

        } else if ("Lente".equals(tipo)) {

            if (txtDistanciaFocal.getText().isBlank()) {
                mostrarError("Debes ingresar la distancia focal del lente.");
                return;
            }

            int distanciaFocal;

            try {
                distanciaFocal = Integer.parseInt(txtDistanciaFocal.getText());
            } catch (NumberFormatException e) {
                mostrarError("La distancia focal debe ser un número entero.");
                return;
            }

            if (distanciaFocal < 10 || distanciaFocal > 600) {
                mostrarError("La distancia focal debe estar entre 10 y 600 mm.");
                return;
            }
            if (txtApertura.getText().isBlank()) {
                mostrarError("Debes ingresar la apertura máxima del lente.");
                return;
            }

            double apertura;

            try {
                apertura = Double.parseDouble(txtApertura.getText());
            } catch (NumberFormatException e) {
                mostrarError("La apertura debe ser un número válido.");
                return;
            }

            if (apertura < 1.2 || apertura > 6.3) {
                mostrarError("La apertura debe estar entre 1.2 y 6.3.");
                return;
            }

            Lente lente = new Lente(marca, modelo, distanciaFocal, apertura);
            inventario.agregarEquipo(lente);
            actualizarTabla();
            mostrarMensaje("Lente registrado correctamente.");
            limpiarFormulario();

        }
    }
    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Miguelens");
        alerta.setHeaderText("Registro exitoso");
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Miguelens");
        alerta.setHeaderText("Error de registro");
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
    private void limpiarFormulario() {
        cmbTipoEquipo.setValue(null);
        txtMarca.clear();
        txtModelo.clear();
        txtResolucion.clear();
        cmbTipoSensor.setValue(null);
        txtDistanciaFocal.clear();
        txtApertura.clear();

        cambiarTipoEquipo();
    }

    @FXML
    public void eliminarEquipo() {
        EquipoFotografico equipoSeleccionado = tblEquipos.getSelectionModel().getSelectedItem();

        if (equipoSeleccionado == null) {
            mostrarError("Selecciona un equipo de la tabla para eliminarlo");
            return;
        }

        inventario.eliminarPorCodigo(equipoSeleccionado.getCodigo());
        actualizarTabla();
        mostrarMensaje("Equipo eliminado correctamente");
    }
}