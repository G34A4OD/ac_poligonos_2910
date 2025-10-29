package com.example.ac_poligonos_29_10;

import com.google.android.gms.maps.model.LatLng;

public class Provincia {
    private String nombre;
    private String capital;
    private LatLng coordenadas;

    public Provincia(String nombre, String capital, LatLng coordenadas) {
        this.nombre = nombre;
        this.capital = capital;
        this.coordenadas = coordenadas;
    }

    public String getNombre() { return nombre; }
    public String getCapital() { return capital; }
    public LatLng getCoordenadas() { return coordenadas; }

    @Override
    public String toString() {
        return nombre + " - " + capital;
    }
}
