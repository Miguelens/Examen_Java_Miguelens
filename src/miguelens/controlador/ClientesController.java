package miguelens.controlador;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import miguelens.Cliente;

public class ClientesController {


    @FXML
    private TextField txtRut;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TableView<Cliente> tblClientes;

    @FXML
    private TableColumn<Cliente, String> colRut;

    @FXML
    private TableColumn<Cliente, String> colNombre;

    @FXML
    private TableColumn<Cliente, String> colApellido;

    @FXML
    private TableColumn<Cliente, String> colTelefono;

    @FXML
    private TableColumn<Cliente, String> colCorreo;


    private ObservableList<Cliente> clientes =
            FXCollections.observableArrayList();

    @FXML
    private javafx.scene.control.Button btnRegistrar;

    private Cliente clienteEnEdicion;

    @FXML
    public void initialize() {

        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correoElectronico"));

        tblClientes.setItems(clientes);
    }

    @FXML
    public void registrarCliente() {

        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (rut.isBlank() || nombre.isBlank() || apellido.isBlank()
                || telefono.isBlank() || correo.isBlank()) {
            mostrarError("Debes completar todos los campos.");
            return;
        }

        for (Cliente cliente : clientes) {
            if (cliente != clienteEnEdicion
                    && cliente.getRut().equalsIgnoreCase(rut)) {
                mostrarError("Ya existe un cliente registrado con ese RUT.");
                return;
            }
        }

        try {

            if (clienteEnEdicion != null) {

                clienteEnEdicion.setRut(rut);
                clienteEnEdicion.setNombre(nombre);
                clienteEnEdicion.setApellido(apellido);
                clienteEnEdicion.setTelefono(telefono);
                clienteEnEdicion.setCorreoElectronico(correo);

                tblClientes.refresh();
                mostrarMensaje("Cliente actualizado correctamente.");

            } else {

                Cliente nuevoCliente = new Cliente(
                        rut, nombre, apellido, telefono, correo
                );

                clientes.add(nuevoCliente);
                mostrarMensaje("Cliente registrado correctamente.");
            }

            limpiarFormulario();

        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }


    }

    @FXML
    public void editarCliente() {
        clienteEnEdicion = tblClientes.getSelectionModel().getSelectedItem();
        if (clienteEnEdicion == null) {
            mostrarError("Selecciona un cliente de la tabla para editarlo.");
            return;


        }


        txtRut.setText(clienteEnEdicion.getRut());
        txtNombre.setText(clienteEnEdicion.getNombre());
        txtApellido.setText(clienteEnEdicion.getApellido());
        txtTelefono.setText(clienteEnEdicion.getTelefono());
        txtCorreo.setText(clienteEnEdicion.getCorreoElectronico());
        btnRegistrar.setText("Guardar cambios");
    }

    @FXML
    public void eliminarCliente() {

        Cliente clienteSeleccionado =
                tblClientes.getSelectionModel().getSelectedItem();

        if (clienteSeleccionado == null) {
            mostrarError("Selecciona un cliente de la tabla para eliminarlo.");
            return;
        }

        clientes.remove(clienteSeleccionado);

        if (clienteEnEdicion == clienteSeleccionado) {
            limpiarFormulario();
        } else {
            tblClientes.getSelectionModel().clearSelection();
        }

        mostrarMensaje("Cliente eliminado correctamente.");
    }

    @FXML
    private void limpiarFormulario() {
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        tblClientes.getSelectionModel().clearSelection();
        clienteEnEdicion = null;
        btnRegistrar.setText("Registrar cliente");
    }

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Miguelens");
        alerta.setHeaderText("Operación exitosa");
        alerta.setContentText(mensaje);
        alerta.showAndWait();

    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Miguelens");
        alerta.setHeaderText("Error");
        alerta.setContentText(mensaje);
        alerta.showAndWait();

    }
}