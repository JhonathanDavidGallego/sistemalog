package com.example;

public class BuqueCarga extends Transporte {
    private int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }
    
    public void atracarEnPuerto(){
        System.out.println("El buque" + getIdTransporte() + "Esta lsito para descargar");
    }

    public void mostrarDatos() {

    double costoViaje = cantidadContenedores * 100;

    System.out.println("ID Transporte: " + getIdTransporte());
    System.out.println("Combustible: " + getCombustible());
    System.out.println("Capacidad de Carga: " + getCapacidadCarga());
    System.out.println("Cantidad de Contenedores: " + cantidadContenedores);
    System.out.println("Costo del viaje: USD " + costoViaje);

}



}
