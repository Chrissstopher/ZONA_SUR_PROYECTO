package cl.duoc.zona_sur.controller;

import cl.duoc.zona_sur.model.Automovil;
import cl.duoc.zona_sur.model.Camioneta;
import cl.duoc.zona_sur.model.Vehiculo;
import cl.duoc.zona_sur.repository.VehiculoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class VehiculoController {


    @FXML
    private TableColumn<Vehiculo,String> tableColumnPatente;
    @FXML
    private TableColumn<Vehiculo,String> tableColumnMarca;
    @FXML
    private TableColumn<Vehiculo,String> tableColumnModelo;
    @FXML
    private TableColumn<Vehiculo,Integer> tableColumnAnio;
    @FXML
    private TableColumn tableColumnFechaIngreso;
    @FXML
    private TableColumn<Vehiculo,String> tableColumnEstado;
    @FXML
    private TableColumn<Vehiculo,String> tableColumnCliente;
    @FXML
    private TableColumn<Vehiculo,Double> tableColumnCostoTotal;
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
    private TextField textFieldEstado;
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
    public void initialize(){
        cargarTabla();
        comboBoxTipo.getItems().addAll("Automovil","Camioneta");
        String tipo = comboBoxTipo.getValue();
        comboBoxTipo.setOnAction(event -> {

        if("Automovil".equals(tipo)){

        } else if ("Camioneta".equals(tipo)) {

        }

        });
    }

    @FXML
    public void registrarVehiculo(){
        try{
            if(textFieldPatente.getText().isEmpty() || textFieldMarca.getText().isEmpty() || textFieldModelo.getText().isEmpty() || textFieldTransmision.getText().isEmpty() || textFieldTraccion.getText().isEmpty() || textFieldNumeroPuertas.getText().isEmpty() || textFiedCapacidadCarga.getText().isEmpty() || textFieldAnio.getText().isEmpty() || textFieldHorasObra.getText().isEmpty() || textFieldDescripcionServicio.getText().isEmpty()){
                labelMensaje.setText("Debe llenar los campos obligatorios");
                return;

            }
            String patente = textFieldPatente.getText().trim();
            String marca = textFieldMarca.getText().trim();
            String modelo = textFieldModelo.getText().trim();
            Integer anio = Integer.valueOf(textFieldAnio.getText().trim());
            Double kilometraje = Double.valueOf(textFieldKilometraje.getText().trim());
            String descripcionServicio = textFieldDescripcionServicio.getText().trim();
            Double manoObraEstimada = Double.valueOf(textFieldHorasObra.getText().trim());
            LocalDate fechaIngreso = LocalDate.parse(datePickerFechaIngreso.getValue().toString());
            String estado = textFieldEstado.getText().trim();

            String tipo = comboBoxTipo.getValue().toString();

            Vehiculo vehiculo;
            if(tipo.equalsIgnoreCase("Automovil")) {
                int numPuertas = Integer.parseInt(textFieldNumeroPuertas.getText().trim());
                String transmicion = textFieldTransmision.getText().trim();

                vehiculo = new Automovil(patente,marca,modelo,anio,kilometraje,descripcionServicio,manoObraEstimada,fechaIngreso,estado,numPuertas,transmicion);
            } else if (tipo.equalsIgnoreCase("Camioneta")) {
                String traccion = textFieldTraccion.getText().trim();
                double capacidadCarga = Double.parseDouble(textFiedCapacidadCarga.getText().trim());

                vehiculo = new Camioneta(patente,marca,modelo,anio,kilometraje,descripcionServicio,manoObraEstimada,fechaIngreso,estado,traccion,capacidadCarga);
            }

        } catch (NumberFormatException e){
            labelMensaje.setText("Ingrese valores númericos válidos");
        }catch(Exception ex){
        labelMensaje.setText(ex.getMessage());
        }

    }

    @FXML
    public void modificarVehiculo(){

    }

    @FXML
    public void elimiarVehiculo(){

    }

    @FXML
    public void buscarVehiculo(){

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
        textFieldEstado.clear();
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
        tableColumnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tableColumnFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        tableColumnCostoTotal.setCellValueFactory(new PropertyValueFactory<>("costoFinal"));
        ObservableList<Vehiculo> data = FXCollections.observableArrayList( new VehiculoRepository().obtenerTransportes());
        tableViewVehiculo.setItems(data);

        labelCantidadTransportes.setText(String.valueOf(data.size()));


    } catch (Exception ex) {
        mostrarMensaje(ex.getMessage());
    }
    }
}
