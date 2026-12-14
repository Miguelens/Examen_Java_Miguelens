package miguelens.controlador;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import miguelens.Cliente;
import miguelens.repository.ClienteRepository;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import miguelens.EquipoFotografico;
import miguelens.repository.EquipoRepository;
import miguelens.repository.ClienteEquipoRepository;
import java.util.ArrayList;

public class ClientesController {

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;
    @FXML private TableView<Cliente> tblClientes;
    @FXML private TableColumn<Cliente, String> colRut;
    @FXML private TableColumn<Cliente, String> colNombre;
    @FXML private TableColumn<Cliente, String> colApellido;
    @FXML private TableColumn<Cliente, String> colTelefono;
    @FXML private TableColumn<Cliente, String> colCorreo;
    @FXML private Button btnRegistrar;
    @FXML private ComboBox<String> cmbEquipo;
    @FXML private ListView<String> lstEquiposAsignados;
    @FXML private Label lblTotalDiario;

    private final EquipoRepository equipoRepository = new EquipoRepository();
    private final ClienteEquipoRepository clienteEquipoRepository =
            new ClienteEquipoRepository();

    private final ClienteRepository clienteRepository = new ClienteRepository();

    private Cliente clienteEnEdicion;
    private String rutOriginalEnEdicion;

    @FXML
    public void initialize() {
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correoElectronico"));
        tblClientes.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionado) -> cargarEquiposCliente(seleccionado)
        );

        actualizarEquiposDisponibles();
        recargarTabla();

    }


    @FXML
    private void registrarCliente() {
        try {
            String rut = txtRut.getText().trim();
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (rut.isEmpty() || nombre.isEmpty() || apellido.isEmpty()
                    || telefono.isEmpty() || correo.isEmpty()) {
                mostrarError("Completa todos los campos.");
                return;
            }

            for (Cliente cliente : clienteRepository.listarTodos()) {
                boolean mismoRut = cliente.getRut().equalsIgnoreCase(rut);
                boolean esOtroCliente = clienteEnEdicion == null
                        || !cliente.getRut().equalsIgnoreCase(rutOriginalEnEdicion);

                if (mismoRut && esOtroCliente) {
                    mostrarError("Ya existe un cliente registrado con ese RUT.");
                    return;
                }
            }

            Cliente clienteFormulario = new Cliente(
                    rut, nombre, apellido, telefono, correo
            );

            if (clienteEnEdicion != null) {
                boolean actualizado = clienteRepository.actualizar(
                        rutOriginalEnEdicion, clienteFormulario
                );

                if (!actualizado) {
                    mostrarError("No se pudo actualizar el cliente.");
                    return;
                }

                mostrarMensaje("Cliente actualizado correctamente.");

            } else {
                clienteRepository.registrar(clienteFormulario);
                mostrarMensaje("Cliente registrado correctamente.");
            }

            recargarTabla();
            limpiarFormulario();

        } catch (RuntimeException e) {
            mostrarError("No se pudo guardar el cliente: " + e.getMessage());
        }
    }

    @FXML
    private void editarCliente() {
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Selecciona un cliente para editar.");
            return;
        }

        clienteEnEdicion = seleccionado;
        rutOriginalEnEdicion = seleccionado.getRut();

        txtRut.setText(seleccionado.getRut());
        txtNombre.setText(seleccionado.getNombre());
        txtApellido.setText(seleccionado.getApellido());
        txtTelefono.setText(seleccionado.getTelefono());
        txtCorreo.setText(seleccionado.getCorreoElectronico());

        btnRegistrar.setText("Guardar cambios");
    }

    @FXML
    private void eliminarCliente() {
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Selecciona un cliente para eliminar.");
            return;
        }

        try {
            boolean eliminado = clienteRepository.eliminar(seleccionado.getRut());

            if (eliminado) {
                mostrarMensaje("Cliente eliminado correctamente.");
                recargarTabla();
                limpiarFormulario();
            } else {
                mostrarError("No se pudo encontrar el cliente para eliminar.");
            }

        } catch (RuntimeException e) {
            mostrarError("No se pudo eliminar el cliente: " + e.getMessage());
        }
    }

    @FXML
    private void limpiarFormulario() {
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        clienteEnEdicion = null;
        rutOriginalEnEdicion = null;
        btnRegistrar.setText("Registrar cliente");
        tblClientes.getSelectionModel().clearSelection();
    }

    private void recargarTabla() {
        tblClientes.setItems(
                FXCollections.observableArrayList(clienteRepository.listarTodos())
        );
    }

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Miguelens");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    private void actualizarEquiposDisponibles() {
        cmbEquipo.getItems().clear();

        for (EquipoFotografico equipo : equipoRepository.listarTodos()) {
            if ("Disponible".equals(equipo.getEstado())) {
                cmbEquipo.getItems().add(equipo.getCodigo());
            }
        }
    }

    private void cargarEquiposCliente(Cliente cliente) {
        lstEquiposAsignados.getItems().clear();

        if (cliente == null) {
            lblTotalDiario.setText("Valor diario: $0");
            return;
        }

        // Limpiar la lista temporal del cliente.
        for (EquipoFotografico equipo :
                new ArrayList<>(cliente.getEquipos())) {
            cliente.quitarEquipo(equipo);
        }

        for (String codigo :
                clienteEquipoRepository.listarCodigosPorCliente(cliente.getRut())) {

            for (EquipoFotografico equipo : equipoRepository.listarTodos()) {
                if (codigo.equals(equipo.getCodigo())) {
                    cliente.agregarEquipo(equipo);
                    lstEquiposAsignados.getItems().add(
                            equipo.getCodigo() + " | " +
                                    equipo.getMarca() + " " + equipo.getModelo()
                    );
                    break;
                }
            }
        }

        actualizarTotalDiario(cliente);
    }

    private void actualizarTotalDiario(Cliente cliente) {
        double total = 0;

        for (EquipoFotografico equipo : cliente.getEquipos()) {
            total += cliente.calcularValorConDescuento(equipo);
        }

        lblTotalDiario.setText(
                "Valor diario: $" + String.format("%.0f", total)
        );
    }

    @FXML
    private void asignarEquipo() {
        Cliente cliente = tblClientes.getSelectionModel().getSelectedItem();
        String codigo = cmbEquipo.getValue();

        if (cliente == null || codigo == null) {
            mostrarError("Selecciona un cliente y un equipo.");
            return;
        }

        EquipoFotografico equipo = equipoRepository.listarTodos()
                .stream()
                .filter(e -> e.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);

        if (equipo == null) {
            mostrarError("No se encontró el equipo.");
            return;
        }

        try {
            cliente.agregarEquipo(equipo);

            equipo.setEstado("Arrendado");
            equipoRepository.actualizar(equipo);

            clienteEquipoRepository.asignarEquipo(cliente.getRut(), codigo);

            cargarEquiposCliente(cliente);
            actualizarEquiposDisponibles();
            cmbEquipo.setValue(null);

        } catch (RuntimeException e) {
            cliente.quitarEquipo(equipo);
            equipo.setEstado("Disponible");
            equipoRepository.actualizar(equipo);
            mostrarError("No se pudo asignar el equipo: " + e.getMessage());
        }
    }

    @FXML
    private void quitarEquipo() {
        Cliente cliente = tblClientes.getSelectionModel().getSelectedItem();
        String seleccionado = lstEquiposAsignados.getSelectionModel().getSelectedItem();

        if (cliente == null || seleccionado == null) {
            mostrarError("Selecciona un equipo asignado.");
            return;
        }

        String codigo = seleccionado.split(" \\| ")[0];

        try {
            if (clienteEquipoRepository.quitarEquipo(cliente.getRut(), codigo)) {
                for (EquipoFotografico equipo : equipoRepository.listarTodos()) {
                    if (equipo.getCodigo().equals(codigo)) {
                        equipo.setEstado("Disponible");
                        equipoRepository.actualizar(equipo);
                        break;
                    }
                }

                cargarEquiposCliente(cliente);
                actualizarEquiposDisponibles();
            }
        } catch (RuntimeException e) {
            mostrarError("No se pudo quitar el equipo: " + e.getMessage());
        }
    }
}