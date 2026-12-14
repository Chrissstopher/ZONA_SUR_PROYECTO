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

    public void agregarVehiculo(Vehiculo v) {
        if(v == null){
            throw new IllegalArgumentException("El vehiculo no puede ser nulo!.");
        }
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
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }
        String rutLimpio = rut.trim().toUpperCase();

        if (!rutLimpio.matches("^[0-9]{7,8}-[0-9K]$")) {
            throw new IllegalArgumentException("Formato de RUT inválido. Debe ser sin puntos y con guion (ej: 12345678-9).");
        }
        this.rut = rutLimpio;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacio.");
        }
        if (nombreCompleto.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El nombre no puede contener números.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono < 100000000 || telefono > 999999999) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos (ej: 912345678).");
        }
        this.telefono = telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || correoElectronico.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo electrónico no puede estar vacío.");
        }
        String correoLimpio = correoElectronico.trim();

        if (!correoLimpio.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Formato de correo electrónico inválido (ej: nombre@correo.cl).");
        }
        this.correoElectronico = correoLimpio;
    }


    @Override
    public String toString() {
        return rut + " - " + nombreCompleto;
    }
}