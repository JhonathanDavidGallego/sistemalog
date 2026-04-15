package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto(
                "C001",
                100,
                5000,
                true
        );

        BuqueCarga buque = new BuqueCarga(
                "B001",
                200,
                20000,
                50
        );

        camion.setCombustible(-20);

        System.out.println("Combustible del camion: " + camion.getCombustible());

        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }

    }

}
