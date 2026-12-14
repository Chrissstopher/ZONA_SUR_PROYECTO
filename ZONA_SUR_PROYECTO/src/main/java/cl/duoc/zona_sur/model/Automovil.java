package cl.duoc.zona_sur.model;

import java.time.LocalDate;

public class Automovil extends Vehiculo {
    private int numPuertas;
    private String transmicion;

    public Automovil() {
    }

    public Automovil(String patente, String marca, String modelo, int anio, double kilometraje, String descripcionServicio, double manoObraEstimada, LocalDate fechaIngreso, String estado, int numPuertas, String transmicion) {
        super(patente, marca, modelo, anio, kilometraje, descripcionServicio, manoObraEstimada, fechaIngreso, estado);
        this.numPuertas = numPuertas;
        this.transmicion = transmicion;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        if(numPuertas != 3 && numPuertas != 5){
            throw  new IllegalArgumentException("Debe ingresar un valor numerico de 3 o 5 puertas!.");
        }
        this.numPuertas = numPuertas;
    }

    public String getTransmicion() {
        return transmicion;
    }

    public void setTransmicion(String transmicion) {
        if(transmicion == null || (!"Manual".equalsIgnoreCase(transmicion.trim()) && !"Automatico".equalsIgnoreCase(transmicion.trim()))){
            throw new IllegalArgumentException("Debe ingresar si es 'Manual' o 'Automatico'");
        }
        this.transmicion = transmicion;
    }

    @Override
    public String toString() {
        return "Automovil{" +
                "numPuertas=" + numPuertas +
                ", transmicion='" + transmicion + '\'' +
                '}';
    }

    @Override
    public double calcularCostoFinal() {
        int valorHora = 15000;
        double costoBase = manoObraEstimada * valorHora;
        return costoBase ;
    }


    @Override
    public double calcularCostoTotal() {
        double valorHora = 25000; //
        return getManoObraEstimada() * valorHora;
    }
}
