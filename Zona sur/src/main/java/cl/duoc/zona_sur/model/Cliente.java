package cl.duoc.zona_sur.model;

import java.util.ArrayList;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private int telefono;
    private String correoElectronico;
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>(); // Lista de sus vehículos

    public Cliente() {}

    public Cliente(String rut, String nombreCompleto, int telefono, String correoElectronico) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
    }

    // Regla R2: Validar máximo 5 vehículos por cliente
    public void agregarVehiculo(Vehiculo v) {
        if (this.vehiculos.size() >= 5) {
            throw new IllegalArgumentException("El cliente ya alcanzó el máximo de 5 vehículos.");
        }
        this.vehiculos.add(v);
        v.setCliente(this);
    }

    public ArrayList<Vehiculo> getVehiculos() {
        return vehiculos;
    }
    public String getRut() {
        return rut;
    }
    public void setRut(String rut) {
        this.rut = rut;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    public int getTelefono() {
        return telefono;
    }
    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
    public String getCorreoElectronico() {
        return correoElectronico;
    }
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    // Clave para que el ComboBox muestre el RUT y Nombre del cliente
    @Override
    public String toString() {
        return rut + " - " + nombreCompleto;
    }
}