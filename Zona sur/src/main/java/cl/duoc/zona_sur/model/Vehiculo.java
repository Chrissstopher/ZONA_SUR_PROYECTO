package cl.duoc.zona_sur.model;

import java.time.LocalDate;

public abstract class Vehiculo {

    protected String patente;
    protected String marca;
    protected String modelo;
    protected int anio;
    protected double kilometraje;
    protected String descripcionServicio;
    protected double manoObraEstimada;
    protected LocalDate fechaIngreso;
    protected String estado;
    protected Cliente cliente;


    public Vehiculo() {
    }

    public Vehiculo(String patente, String marca, String modelo, int anio, double kilometraje, String descripcionServicio, double manoObraEstimada, LocalDate fechaIngreso, String estado) {
        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
        setKilometraje(kilometraje);
        setDescripcionServicio(descripcionServicio);
        setManoObraEstimada(manoObraEstimada);
        setFechaIngreso(fechaIngreso);
        setEstado(estado);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getPatente() {
        return patente;
    }
    
    public void setPatente(String patente) {
        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }

        String patenteLimpia = patente.trim().toUpperCase();

        if (!patenteLimpia.matches("^([A-Z]{4}[0-9]{2}|[A-Z]{2}[0-9]{4})$")) {
            throw new IllegalArgumentException("Formato de patente inválido. Debe ser 4 letras y 2 números (ej: BCDF12) o 2 letras y 4 números (ej: AB1234).");
        }

        this.patente = patenteLimpia;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if(anio < 1990 || anio > 2026){
            throw new IllegalArgumentException("Error, el año del vehiculo debe de estar entre 1990 y 2026!.");
        }
        this.anio = anio;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getDescripcionServicio() {
        return descripcionServicio;
    }

    public void setDescripcionServicio(String descripcionServicio) {
        this.descripcionServicio = descripcionServicio;
    }

    public double getManoObraEstimada() {
        return manoObraEstimada;
    }

    public void setManoObraEstimada(double manoObraEstimada) {
        this.manoObraEstimada = manoObraEstimada;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "patente='" + patente + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                ", kilometraje=" + kilometraje +
                ", descripcionServicio='" + descripcionServicio + '\'' +
                ", manoObraEstimada=" + manoObraEstimada +
                ", fechaIngreso=" + fechaIngreso +
                ", estado='" + estado + '\'' +
                '}';
    }


    public abstract double calcularCostoFinal();

    public String getNombreCliente() {
        return (cliente != null) ? cliente.getNombreCompleto() : "Sin cliente";
    }
    // Y este getter para que tableColumnCostoTotal funcione:
    public double getCostoFinal() {
        return calcularCostoFinal();
    }

}
