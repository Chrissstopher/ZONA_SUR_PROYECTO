package cl.duoc.zona_sur.controller;

import cl.duoc.zona_sur.model.Cliente;
import cl.duoc.zona_sur.repository.ClienteRepository;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import cl.duoc.zona_sur.model.Automovil;
import cl.duoc.zona_sur.model.Camioneta;
import cl.duoc.zona_sur.model.Vehiculo;
import cl.duoc.zona_sur.repository.VehiculoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class VehiculoController {


    @FXML
    private ComboBox<String> comboBoxEstado;
    @FXML
    private TableColumn<Vehiculo, String> tableColumnPatente;
    @FXML
    private TableColumn<Vehiculo, String> tableColumnMarca;
    @FXML
    private TableColumn<Vehiculo, String> tableColumnModelo;
    @FXML
    private TableColumn<Vehiculo, Integer> tableColumnAnio;
    @FXML
    private TableColumn<Vehiculo, LocalDate> tableColumnFechaIngreso;
    @FXML
    private TableColumn<Vehiculo, String> tableColumnEstado;
    @FXML
    private TableColumn<Vehiculo, String> tableColumnCliente;
    @FXML
    private TableColumn<Vehiculo, Double> tableColumnCostoTotal;
    @FXML
    private Button buttonAgregar;
    @FXML
    private Button buttonEliminar;
    @FXML
    private Button buttonModificar;
    @FXML
    private Button buttonBuscar;
    @FXML
    private ComboBox<String> comboBoxTipo;
    @FXML
    private Label labelTipoVehiculo;
    @FXML
    private Label labelMensaje;
    @FXML
    private Label labelPatente;
    @FXML
    private Label labelMarca;
    @FXML
    private Label labelModelo;
    @FXML
    private Label labelAnio;
    @FXML
    private Label labelKilometraje;
    @FXML
    private Label labelHorasObra;
    @FXML
    private Label labelDescripcionServicio;
    @FXML
    private Label labelFechaIngreso;
    @FXML
    private Label labelEstado;
    @FXML
    private Label labelNumeroPuertas;
    @FXML
    private Label labelTransmision;
    @FXML
    private Label labelTraccion;
    @FXML
    private Label labelCapacidadCarga;
    @FXML
    private TextField textFieldPatente;
    @FXML
    private TextField textFieldKilometraje;
    @FXML
    private TextField textFieldAnio;
    @FXML
    private TextField textFieldMarca;
    @FXML
    private TextField textFieldModelo;
    @FXML
    private DatePicker datePickerFechaIngreso;
    @FXML
    private TextField textFieldTraccion;
    @FXML
    private TextField textFiedCapacidadCarga;
    @FXML
    private TextField textFieldTransmision;
    @FXML
    private TextField textFieldNumeroPuertas;
    @FXML
    private TextField textFieldHorasObra;
    @FXML
    private TextField textFieldDescripcionServicio;
    @FXML
    private TableView<Vehiculo> tableViewVehiculo;
    @FXML
    private ComboBox<Cliente> comboBoxCliente;
    @FXML
    private Button buttonNuevoCliente;

    private static final int CAPACIDAD_MAX_AUTOMOVIL = 10;
    private static final int CAPACIDAD_MAX_CAMIONETA = 6;

    private static final java.util.List<String> ESTADOS_TALLER = java.util.List.of(
            "Recibido",
            "En diagnóstico",
            "En reparación",
            "Listo para entrega",
            "Entregado"
    );

    private String estadoActualVehiculo = null;

    @FXML
    public void initialize() {
        cargarTabla();
        configurarEstilosFilas();
        cargarClientes();
        comboBoxTipo.getItems().addAll("Automovil", "Camioneta");
        configurarEstadoBotones(false);

        comboBoxEstado.getItems().addAll(ESTADOS_TALLER);
        comboBoxEstado.setValue("Recibido");
        comboBoxEstado.setDisable(true);

        comboBoxTipo.setOnAction(event -> {
            String tipoSeleccionado = comboBoxTipo.getValue();
            boolean esAuto = "Automovil".equals(tipoSeleccionado);
            boolean esCamioneta = "Camioneta".equals(tipoSeleccionado);

            textFieldNumeroPuertas.setDisable(!esAuto);
            textFieldTransmision.setDisable(!esAuto);
            textFieldTraccion.setDisable(!esCamioneta);
            textFiedCapacidadCarga.setDisable(!esCamioneta);
        });

    }

    @FXML
    public void agregarVehiculo() {
        try {

            String horasTexto = textFieldHorasObra.getText().trim();
            if (horasTexto.isEmpty()) {
                throw new IllegalArgumentException("Las horas de mano de obra no pueden estar vacías.");
            }

            String tipo = comboBoxTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarMensaje("Debe seleccionar un tipo de vehículo.");
                return;
            }

            VehiculoRepository vehiculoRepo = new VehiculoRepository();
            int ocupadosDelTipo = vehiculoRepo.contarVehiculosActivosPorTipo(tipo);
            int capacidadMaxima = tipo.equals("Automovil") ? CAPACIDAD_MAX_AUTOMOVIL : CAPACIDAD_MAX_CAMIONETA;

            if (ocupadosDelTipo >= capacidadMaxima) {
                mostrarMensaje("No se puede ingresar el vehículo: se alcanzó la capacidad máxima en taller para "
                        + tipo + " (" + capacidadMaxima + " cupos activos, sin contar entregados).");
                return;

            }

            Vehiculo vehiculo;


            String patente = textFieldPatente.getText();
            String marca = textFieldMarca.getText();
            String modelo = textFieldModelo.getText();
            int anio = Integer.parseInt(textFieldAnio.getText());
            double kilometraje = Double.parseDouble(textFieldKilometraje.getText());
            String descripcionServicio = textFieldDescripcionServicio.getText();
            double manoObraEstimada = Double.parseDouble(textFieldHorasObra.getText());
            LocalDate fechaIngreso = datePickerFechaIngreso.getValue();
            String estado = comboBoxEstado.getValue().toString();


            if (tipo.equals("Automovil")) {

                int numPuertas = Integer.parseInt(textFieldNumeroPuertas.getText());
                String transmicion = textFieldTransmision.getText();

                vehiculo = new Automovil(patente, marca, modelo, anio, kilometraje, descripcionServicio, manoObraEstimada, fechaIngreso, estado, numPuertas, transmicion);
            } else {
                String traccion = textFieldTraccion.getText();
                double capacidadCarga = Double.parseDouble(textFiedCapacidadCarga.getText());

                vehiculo = new Camioneta(patente, marca, modelo, anio, kilometraje, descripcionServicio, manoObraEstimada, fechaIngreso, estado, traccion, capacidadCarga);
            }
            Cliente clienteSeleccionado = comboBoxCliente.getValue();
            if (clienteSeleccionado == null) {
                labelMensaje.setText("Debe seleccionar un cliente.");
                return;
            }
            int cantidadVehiculos = new ClienteRepository().contarVehiculosPorCliente(clienteSeleccionado.getRut());
            if (cantidadVehiculos >= 5) {
                mostrarMensaje("El cliente " + clienteSeleccionado.getNombreCompleto() + " ya tiene el máximo de 5 vehículos.");
                return;
            }
            vehiculo.setCliente(clienteSeleccionado);

            boolean resp = new VehiculoRepository().agregarVehiculo(vehiculo);
            if (resp) {
                cargarTabla();
                mostrarMensaje("Vehiculo Agregado!.");
                limpiar();
            } else {
                mostrarMensaje("Vehiculo No Agregado!.");
            }




        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores númericos válidos");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }

    }


    @FXML
    public void modificarVehiculo() {
        try{
            if(comboBoxTipo.getValue() == null){
                labelMensaje.setText("Debe de escojer un tipo de vehiculo!.");
                return;
            }

            Vehiculo vehiculo;


            String patente = textFieldPatente.getText();
            String marca = textFieldMarca.getText();
            String modelo = textFieldModelo.getText();
            int anio = Integer.parseInt(textFieldAnio.getText());
            double kilometraje = Double.parseDouble(textFieldKilometraje.getText());
            String descripcionServicio = textFieldDescripcionServicio.getText();
            double manoObraEstimada = Double.parseDouble(textFieldHorasObra.getText());
            LocalDate fechaIngreso = datePickerFechaIngreso.getValue();
            String estado = comboBoxEstado.getValue().toString();
            int indiceActual = ESTADOS_TALLER.indexOf(estadoActualVehiculo);
            int indiceNuevo = ESTADOS_TALLER.indexOf(estado);

            if (indiceNuevo < indiceActual) {
                labelMensaje.setText("El estado no puede retroceder (actual: " + estadoActualVehiculo + ").");
                return;
            }
            if (indiceNuevo > indiceActual + 1) {
                labelMensaje.setText("Debe avanzar paso a paso. Siguiente estado permitido: " + ESTADOS_TALLER.get(indiceActual + 1));
                return;
            }
            String tipo = comboBoxTipo.getValue();

            if(tipo.equals("Automovil")) {

                int numPuertas = Integer.parseInt(textFieldNumeroPuertas.getText());
                String transmicion = textFieldTransmision.getText();

                vehiculo = new Automovil(patente,marca,modelo,anio,kilometraje,descripcionServicio,manoObraEstimada,fechaIngreso,estado,numPuertas,transmicion);
            }else{
                String traccion = textFieldTraccion.getText();
                double capacidadCarga = Double.parseDouble(textFiedCapacidadCarga.getText());

                vehiculo = new Camioneta(patente,marca,modelo,anio,kilometraje,descripcionServicio,manoObraEstimada,fechaIngreso,estado,traccion,capacidadCarga);
            }
                vehiculo.setCliente(comboBoxCliente.getValue());

            boolean resp = new VehiculoRepository().modificarVehiculo(vehiculo);
            if(resp){
                cargarTabla();
                mostrarMensaje("Vehiculo Modificado!.");
                limpiar();
            }else{
                mostrarMensaje("Vehiculo No Modificado!.");
            }


        } catch (NumberFormatException ex){
            labelMensaje.setText("Ingrese valores númericos válidos");
        }catch(Exception ex){
            labelMensaje.setText(ex.getMessage());
        }

    }

    @FXML
    public void eliminarVehiculo() {
        try {
            Vehiculo v = tableViewVehiculo.getSelectionModel().getSelectedItem();
            if (v == null) {
                labelMensaje.setText("Debe seleccionar un vehiculo!.");
                return;
            }

            boolean resp = new VehiculoRepository().eliminarVehiculo(v.getPatente());
            if (resp) {
                cargarTabla();
                limpiar();
                mostrarMensaje("Vehiculo Eliminado!.");
            } else {
                mostrarMensaje("Vehiculo No Eliminado!.");
            }

        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void buscarVehiculo() {
        try {
            Vehiculo v;

            String patente = textFieldPatente.getText();
            v = new VehiculoRepository().obtenerVehiculo(patente);

            if (v == null) {
                labelMensaje.setText("Debe seleccionar un Vehiculo!");
                return;
            }
            String tipo = v.getClass().getSimpleName();
            comboBoxTipo.setValue(tipo);
            textFieldPatente.setText(v.getPatente());
            textFieldMarca.setText(v.getMarca() + "");
            textFieldModelo.setText(v.getModelo() + "");
            textFieldAnio.setText(v.getAnio() + "");
            comboBoxCliente.setValue(v.getCliente());
            estadoActualVehiculo = v.getEstado();

            if (v instanceof Automovil a) {
                textFieldNumeroPuertas.setText(((Automovil) v).getNumPuertas() + "");
                textFieldTransmision.setText(((Automovil) v).getTransmicion() + "");
            } else if (v instanceof Camioneta c) {
                textFieldTraccion.setText(((Camioneta) v).getTraccion() + "");
                textFiedCapacidadCarga.setText(((Camioneta) v).getCapacidadCarga() + "");
            }
            configurarEstadoBotones(true);
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }




    @FXML
    public void listarTodos(){
        cargarTabla();
    }

    @FXML
    public void limpiar(){
        limpiarFormulario();
    }


    public void limpiarFormulario(){
        textFiedCapacidadCarga.clear();
        textFieldAnio.clear();
        textFieldDescripcionServicio.clear();
        comboBoxEstado.getSelectionModel().clearSelection();
        textFieldHorasObra.clear();
        textFieldKilometraje.clear();
        textFieldMarca.clear();
        textFieldModelo.clear();
        textFieldNumeroPuertas.clear();
        textFieldPatente.clear();
        textFieldTraccion.clear();
        textFieldTransmision.clear();
        comboBoxTipo.getSelectionModel().clearSelection();
        datePickerFechaIngreso.setValue(null);
        tableViewVehiculo.getSelectionModel().clearSelection();
        labelMensaje.setText("-");
        comboBoxEstado.setValue("Recibido");
        estadoActualVehiculo = null;
        configurarEstadoBotones(false);

    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    public void cargarTabla(){
        try {
            tableColumnPatente.setCellValueFactory(new PropertyValueFactory<>("patente"));
            tableColumnAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
            tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            tableColumnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
            tableColumnCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
            tableColumnCostoTotal.setCellValueFactory(new PropertyValueFactory<>("costoFinal"));

            ObservableList<Vehiculo> data = FXCollections.observableArrayList( new VehiculoRepository().obtenerVehiculos());
            tableViewVehiculo.setItems(data);

        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }
    private void configurarEstadoBotones(boolean modoEdicion) {
        textFieldPatente.setDisable(modoEdicion);
        comboBoxEstado.setDisable(!modoEdicion);
        buttonAgregar.setDisable(modoEdicion);
        buttonBuscar.setDisable(modoEdicion);
        buttonModificar.setDisable(!modoEdicion);
        buttonEliminar.setDisable(!modoEdicion);
    }

    private void cargarClientes() {
        try {
            ObservableList<Cliente> clientes = FXCollections.observableArrayList(new ClienteRepository().obtenerClientes());
            comboBoxCliente.setItems(clientes);
        } catch (Exception ex) {
            labelMensaje.setText("Error al cargar clientes: " + ex.getMessage());
        }
    }
    @FXML
    public void abrirVentanaCliente() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/zona_sur/view/cliente-view.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Gestión de Clientes - Zona Sur");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            cargarClientes();
        } catch (Exception ex) {
            mostrarMensaje("Error al abrir ventana de clientes: " + ex.getMessage());
        }
    }
    private void configurarEstilosFilas() {
        tableViewVehiculo.setRowFactory(tv -> new TableRow<Vehiculo>() {
            @Override
            protected void updateItem(Vehiculo vehiculo, boolean empty) {
                super.updateItem(vehiculo, empty);

                if (empty || vehiculo == null || vehiculo.getEstado() == null) {
                    setStyle("");
                } else {
                    switch (vehiculo.getEstado()) {
                        case "Recibido":
                            setStyle("-fx-background-color: #E3F2FD;");
                            break;
                        case "En diagnóstico":
                            setStyle("-fx-background-color: #FFF9C4;");
                            break;
                        case "En reparación":
                            setStyle("-fx-background-color: #FFE0B2;");
                            break;
                        case "Listo para entrega":
                            setStyle("-fx-background-color: #C8E6C9;");
                            break;
                        case "Entregado":
                            setStyle("-fx-background-color: #E0E0E0; -fx-text-fill: #616161;");
                            break;
                        default:
                            setStyle("");
                            break;
                    }
                }
            }
        });
    }
}