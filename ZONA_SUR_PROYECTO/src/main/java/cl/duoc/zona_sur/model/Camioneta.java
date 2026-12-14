package cl.duoc.zona_sur.model;

import java.time.LocalDate;

public class Camioneta extends Vehiculo{
    private String traccion;
    private double capacidadCarga;

    public Camioneta() {
    }

    public Camioneta(String patente, String marca, String modelo, int anio, double kilometraje, String descripcionServicio, double manoObraEstimada, LocalDate fechaIngreso, String estado, String traccion, double capacidadCarga) {
        super(patente, marca, modelo, anio, kilometraje, descripcionServicio, manoObraEstimada, fechaIngreso, estado);
        this.traccion = traccion;
        this.capacidadCarga = capacidadCarga;
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTraccion(String traccion) {
        if(traccion == null || !"4x4".equalsIgnoreCase(traccion.trim()) && !"4x2".equalsIgnoreCase(traccion.trim())){
            throw new IllegalArgumentException("Debe ingresar '4x4' o '4x2'!.");
        }
        this.traccion = traccion;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        if(capacidadCarga < 300 || capacidadCarga > 1500){
            throw new IllegalArgumentException("La carga debe estar entre 300 y 1500!.");
        }
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public String toString() {
        return "Camioneta{" +
                "traccion='" + traccion + '\'' +
                ", capacidadCarga=" + capacidadCarga +
                '}';
    }

    @Override
    public double calcularCostoFinal() {
        int valorHora = 15000;
        double costoBase = manoObraEstimada * (valorHora * 1.15);
        return costoBase ;
    }


    @Override
    public double calcularCostoTotal() {
        double valorHora = 35000; //
        return getManoObraEstimada() * valorHora;
    }
}
