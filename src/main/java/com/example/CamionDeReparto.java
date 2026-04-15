package com.example;

public class CamionDeReparto extends Transporte {
private boolean TieneRefrigeracion;

public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
    super(idTransporte, combustible, capacidadCarga);
    this.TieneRefrigeracion = tieneRefrigeracion;
}

@Override
public void viajar(int distancia) {
    double consumo;

    if (TieneRefrigeracion) {
        consumo = distancia /5.0;
    } else {
        consumo = distancia / 10.0;
    }
    if (getCombustible() >= consumo) {
        double restante = getCombustible() - consumo;
        setCombustible(consumo);
        System.out.println("Viaje realizado. Combustible restante: " + getCombustible() );
    } else {
        System.out.println("No hay suficiente combustible.");
    }
}

}
