package cl.duoc.zona_sur.controller;

import cl.duoc.zona_sur.model.Cliente;
import cl.duoc.zona_sur.repository.ClienteRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClienteController {

    @FXML
    private TextField textFieldRut;
    @FXML
    private TextField textFieldNombre;
    @FXML
    private TextField textFieldTelefono;
    @FXML
    private TextField textFieldCorreo;

    @FXML
    private Button buttonAgregar;
    @FXML
    private Button buttonBuscar;
    @FXML
    private Button buttonModificar;
    @FXML
    private Button buttonEliminar;

    @FXML
    private TableView<Cliente> tableViewCliente;
    @FXML
    private TableColumn<Cliente, String> tableColumnRut;
    @FXML
    private TableColumn<Cliente, String> tableColumnNombre;
    @FXML
    private TableColumn<Cliente, Integer> tableColumnTelefono;
    @FXML
    private TableColumn<Cliente, String> tableColumnCorreo;

    @FXML
    private Label labelMensaje;

    @FXML
    public void initialize() {
        cargarTabla();
        configurarEstadoBotones(false);
    }

    @FXML
    public void agregarCliente() {
        try {
            String rut = textFieldRut.getText().trim();
            String nombre = textFieldNombre.getText().trim();
            String correo = textFieldCorreo.getText().trim();

            if (rut.isEmpty() || nombre.isEmpty() || textFieldTelefono.getText().trim().isEmpty() || correo.isEmpty()) {
                labelMensaje.setText("Todos los campos son obligatorios.");
                return;
            }

            int telefono = Integer.parseInt(textFieldTelefono.getText().trim());

            Cliente cliente = new Cliente(rut, nombre, telefono, correo);
            boolean resp = new ClienteRepository().agregarCliente(cliente);

            if (resp) {
                cargarTabla();
                mostrarMensaje("Cliente Agregado correctamente.");
                limpiar();
            } else {
                mostrarMensaje("No se pudo agregar el cliente (verifique si el RUT ya existe).");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("El teléfono debe ser un valor numérico válido.");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void buscarCliente() {
        try {
            String rut = textFieldRut.getText().trim();
            if (rut.isEmpty()) {
                labelMensaje.setText("Ingrese un RUT para buscar.");
                return;
            }

            Cliente c = new ClienteRepository().obtenerCliente(rut);
            if (c == null) {
                labelMensaje.setText("No se encontró ningún cliente con ese RUT.");
                return;
            }

            textFieldRut.setText(c.getRut());
            textFieldNombre.setText(c.getNombreCompleto());
            textFieldTelefono.setText(String.valueOf(c.getTelefono()));
            textFieldCorreo.setText(c.getCorreoElectronico());

            configurarEstadoBotones(true);
            labelMensaje.setText("-");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void modificarCliente() {
        try {
            String rut = textFieldRut.getText().trim();
            String nombre = textFieldNombre.getText().trim();
            String correo = textFieldCorreo.getText().trim();

            if (nombre.isEmpty() || textFieldTelefono.getText().trim().isEmpty() || correo.isEmpty()) {
                labelMensaje.setText("Todos los campos son obligatorios.");
                return;
            }

            int telefono = Integer.parseInt(textFieldTelefono.getText().trim());

            Cliente cliente = new Cliente(rut, nombre, telefono, correo);
            boolean resp = new ClienteRepository().modificarCliente(cliente);

            if (resp) {
                cargarTabla();
                mostrarMensaje("Cliente Modificado correctamente.");
                limpiar();
            } else {
                mostrarMensaje("No se pudo modificar el cliente.");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("El teléfono debe ser un valor numérico válido.");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void eliminarCliente() {
        try {
            Cliente seleccionado = tableViewCliente.getSelectionModel().getSelectedItem();
            String rut = (seleccionado != null) ? seleccionado.getRut() : textFieldRut.getText().trim();

            if (rut.isEmpty()) {
                labelMensaje.setText("Debe seleccionar un cliente de la tabla o buscarlo por RUT.");
                return;
            }

            int vehiculosAsociados = new ClienteRepository().contarVehiculosPorCliente(rut);
            if (vehiculosAsociados > 0) {
                mostrarMensaje("No puede eliminar este cliente porque tiene " + vehiculosAsociados + " vehículo(s) registrado(s).");
                return;
            }

            boolean resp = new ClienteRepository().eliminarCliente(rut);
            if (resp) {
                cargarTabla();
                limpiar();
                mostrarMensaje("Cliente Eliminado correctamente.");
            } else {
                mostrarMensaje("No se pudo eliminar el cliente.");
            }
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void limpiar() {
        textFieldRut.clear();
        textFieldNombre.clear();
        textFieldTelefono.clear();
        textFieldCorreo.clear();
        tableViewCliente.getSelectionModel().clearSelection();
        labelMensaje.setText("-");
        configurarEstadoBotones(false);
    }

    public void cargarTabla() {
        try {
            tableColumnRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
            tableColumnTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
            tableColumnCorreo.setCellValueFactory(new PropertyValueFactory<>("correoElectronico"));

            ObservableList<Cliente> data = FXCollections.observableArrayList(new ClienteRepository().obtenerClientes());
            tableViewCliente.setItems(data);
        } catch (Exception ex) {
            mostrarMensaje("Error al cargar clientes: " + ex.getMessage());
        }
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    private void configurarEstadoBotones(boolean modoEdicion) {
        textFieldRut.setDisable(modoEdicion);
        buttonAgregar.setDisable(modoEdicion);
        buttonBuscar.setDisable(modoEdicion);
        buttonModificar.setDisable(!modoEdicion);
        buttonEliminar.setDisable(!modoEdicion);
    }
}