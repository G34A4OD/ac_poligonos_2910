package com.example.ac_poligonos_29_10;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;
    private Spinner spinner;
    private Button btnBorrar, btnPoligono;

    private ProvinciaAdapter adapter;
    private List<Provincia> provincias = new ArrayList<>();
    private List<Provincia> seleccionadas = new ArrayList<>();
    private List<Marker> marcadores = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias UI
        spinner = findViewById(R.id.spinnerProvincias);
        btnBorrar = findViewById(R.id.btnBorrar);
        btnPoligono = findViewById(R.id.btnPoligono);

        // Cargar las provincias
        cargarProvincias();

        // Adaptador personalizado
        adapter = new ProvinciaAdapter(
                this,
                R.layout.spinner_item_provincia,
                R.layout.spinner_dropdown_provincia,
                provincias
        );
        spinner.setAdapter(adapter);

        // Inicializar el mapa
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Cuando se selecciona una provincia del Spinner
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            boolean first = true;
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Evita que se dispare al iniciar
                if (first) { first = false; return; }

                if (position < 0 || position >= provincias.size()) return;

                Provincia seleccionada = provincias.get(position);
                agregarMarcador(seleccionada);
                seleccionadas.add(seleccionada);

                // Eliminar del spinner (para no volver a seleccionarla)
                provincias.remove(position);
                adapter.notifyDataSetChanged();

                Toast.makeText(MainActivity.this,
                        "Seleccionada: " + seleccionada.getNombre(),
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Botón borrar último marcador
        btnBorrar.setOnClickListener(v -> borrarUltimo());

        // Botón crear polígono
        btnPoligono.setOnClickListener(v -> crearPoligono());
    }

    // --- Cargar provincias y coordenadas ---
    private void cargarProvincias() {
        provincias.add(new Provincia("Andrés Ibáñez", "Santa Cruz de la Sierra", new LatLng(-17.7892, -63.1975)));
        provincias.add(new Provincia("Ángel Sandoval", "San Matías", new LatLng(-16.3481, -58.4006)));
        provincias.add(new Provincia("Chiquitos", "San José de Chiquitos", new LatLng(-17.8500, -60.7667)));
        provincias.add(new Provincia("Cordillera", "Lagunillas", new LatLng(-19.6500, -62.3167)));
        provincias.add(new Provincia("Florida", "Samaipata", new LatLng(-18.1803, -63.8778)));
        provincias.add(new Provincia("Germán Busch", "Puerto Suárez", new LatLng(-18.9667, -57.8000)));
        provincias.add(new Provincia("Guarayos", "Ascensión de Guarayos", new LatLng(-15.7167, -63.0833)));
        provincias.add(new Provincia("Ichilo", "Buena Vista", new LatLng(-17.4500, -63.6667)));
        provincias.add(new Provincia("Ignacio Warnes", "Warnes", new LatLng(-17.5167, -63.1667)));
        provincias.add(new Provincia("José Miguel de Velasco", "San Ignacio de Velasco", new LatLng(-16.3667, -60.9500)));
        provincias.add(new Provincia("Manuel María Caballero", "Comarapa", new LatLng(-17.9000, -64.5333)));
        provincias.add(new Provincia("Ñuflo de Chávez", "Concepción", new LatLng(-16.1333, -62.0333)));
        provincias.add(new Provincia("Sara", "Portachuelo", new LatLng(-17.3500, -63.4000)));
        provincias.add(new Provincia("Vallegrande", "Vallegrande", new LatLng(-18.4833, -64.1000)));
        provincias.add(new Provincia("Obispo Santistevan", "Montero", new LatLng(-17.3333, -63.2500)));
    }

    // --- Mapa listo ---
    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;
        LatLng santaCruz = new LatLng(-17.7892, -63.1975);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 6.5f));
    }

    // --- Agregar marcador ---
    private void agregarMarcador(Provincia p) {
        Marker m = myMap.addMarker(new MarkerOptions()
                .position(p.getCoordenadas())
                .title(p.getNombre() + " - " + p.getCapital())
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
        marcadores.add(m);
    }

    // --- Borrar último seleccionado ---
    private void borrarUltimo() {
        if (seleccionadas.isEmpty()) {
            Toast.makeText(this, "No hay provincias para borrar", Toast.LENGTH_SHORT).show();
            return;
        }

        // Quitar la última provincia seleccionada
        Provincia ultima = seleccionadas.remove(seleccionadas.size() - 1);
        provincias.add(ultima);
        adapter.notifyDataSetChanged();

        // Quitar su marcador del mapa
        Marker m = marcadores.remove(marcadores.size() - 1);
        if (m != null) m.remove();

        Toast.makeText(this, "Eliminada: " + ultima.getNombre(), Toast.LENGTH_SHORT).show();
    }

    // --- Crear el polígono ---
    private void crearPoligono() {
        if (seleccionadas.size() < 3) {
            Toast.makeText(this, "Selecciona al menos 3 provincias", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calcular centroide (promedio de latitudes y longitudes)
        double cx = 0, cy = 0;
        for (Provincia p : seleccionadas) {
            cx += p.getCoordenadas().latitude;
            cy += p.getCoordenadas().longitude;
        }
        cx /= seleccionadas.size();
        cy /= seleccionadas.size();

        // Ordenar los puntos por ángulo respecto al centroide
        List<LatLng> ordenados = new ArrayList<>();
        for (Provincia p : seleccionadas) ordenados.add(p.getCoordenadas());

        double finalCy = cy;
        double finalCx = cx;
        Collections.sort(ordenados, (a, b) -> {
            double angA = Math.atan2(a.latitude - finalCx, a.longitude - finalCy);
            double angB = Math.atan2(b.latitude - finalCx, b.longitude - finalCy);
            return Double.compare(angA, angB);
        });

        // Dibujar el polígono
        myMap.addPolygon(new PolygonOptions()
                .addAll(ordenados)
                .strokeColor(0xFFFF0000)
                .fillColor(0x30FF0000)
                .strokeWidth(4f));

        Toast.makeText(this, "Polígono creado con " + seleccionadas.size() + " provincias", Toast.LENGTH_SHORT).show();
    }
}
