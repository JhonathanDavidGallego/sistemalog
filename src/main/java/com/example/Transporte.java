package com.example;

public class Transporte {

    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    //Constructor con los trres parametros
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        this.combustible = combustible;
        this.capacidadCarga = capacidadCarga;
    }
    

    public void setCombustible(double nivel) {

        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;
        } else {
            this.combustible = nivel;
        }
    }

    public double  getCombustible(){
        return this.combustible;
    }

    public void setCapacidadCarga(double carga) {

        if (carga < 0) {
            System.out.println("Error: la capacidad de carga no puede ser negativa");
        } else {
            this.capacidadCarga = carga;
        }
    }

    public void viajar(int distancia) {

        double consumo = distancia / 10.0;

        if (combustible >= consumo) {
            combustible = combustible - consumo;
            System.out.println("Viaje realizado. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para el viaje.");
        }
    }


    public void setIdTransporte(String idTransporte) {
        this.idTransporte = idTransporte;
    }


    public String getIdTransporte() {
        return idTransporte;
    }


    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    
}
