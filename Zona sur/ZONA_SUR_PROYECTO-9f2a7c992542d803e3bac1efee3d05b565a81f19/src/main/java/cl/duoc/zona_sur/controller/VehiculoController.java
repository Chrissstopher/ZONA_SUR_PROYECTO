package cl.duoc.zona_sur.controller;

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
import java.util.concurrent.ExecutionException;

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
    private TableColumn<Vehiculo,LocalDate> tableColumnFechaIngreso;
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

    // textFieldPatente.getText().isEmpty() || textFieldMarca.getText().isEmpty() || textFieldModelo.getText().isEmpty() || textFieldTransmision.getText().isEmpty() || textFieldTraccion.getText().isEmpty() || textFieldNumeroPuertas.getText().isEmpty() || textFiedCapacidadCarga.getText().isEmpty() || textFieldAnio.getText().isEmpty() || textFieldHorasObra.getText().isEmpty() || textFieldDescripcionServicio.getText().isEmpty()
    @FXML
    public void agregarVehiculo(){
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
            String estado = textFieldEstado.getText();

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


               boolean resp = new VehiculoRepository().agregarVehiculo(vehiculo);
               if(resp){
                cargarTabla();
                mostrarMensaje("Vehiculo Agregado!.");
                limpiar();
               }else{
                mostrarMensaje("Vehiculo No Agregado!.");
               }


        } catch (NumberFormatException ex){
            labelMensaje.setText("Ingrese valores númericos válidos");
        }catch(Exception ex){
            labelMensaje.setText(ex.getMessage());
        }

    }


    @FXML
    public void modificarVehiculo(){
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
            String estado = textFieldEstado.getText();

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
            if(v == null){
                labelMensaje.setText("Debe seleccionar un vehiculo!.");
                return;
            }

            boolean resp = new VehiculoRepository().eliminarVehiculo(v.getPatente());
            if(resp){
                cargarTabla();
                limpiar();
                mostrarMensaje("Vehiculo Eliminado!.");
            }else{
                mostrarMensaje("Vehiculo No Eliminado!.");
            }

        }catch (Exception ex){
            labelMensaje.setText(ex.getMessage());
        }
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



        ObservableList<Vehiculo> data = FXCollections.observableArrayList( new VehiculoRepository().obtenerVehiculos());
        tableViewVehiculo.setItems(data);






        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }



}