package com.danimotors.app;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class VendedorActivity extends AppCompatActivity {

    // Declaramos los botones del vendedor
    private Button btnVerProductos;
    private Button btnNuevaVenta;
    private Button btnVerInventario;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendedor);

        // Configuramos el título de la actividad
        setTitle("Danimotors - Vendedor");

        // Inicializamos los botones
        inicializarBotones();

        // Configuramos los eventos
        configurarEventos();
    }

    // Método para inicializar botones
    private void inicializarBotones() {
        btnVerProductos = findViewById(R.id.btnVerProductos);
        btnNuevaVenta = findViewById(R.id.btnNuevaVenta);
        btnVerInventario = findViewById(R.id.btnVerInventario);
        btnVolver = findViewById(R.id.btnVolver);
    }

    // Método para configurar eventos
    private void configurarEventos() {

        // Botón Ver Productos
        btnVerProductos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(VendedorActivity.this, "Cargando productos...", Toast.LENGTH_SHORT).show();
                // Por ahora solo muestra mensaje, después agregaremos la pantalla
            }
        });

        // Botón Nueva Venta
        btnNuevaVenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(VendedorActivity.this, "Iniciando nueva venta...", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón Ver Inventario
        btnVerInventario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(VendedorActivity.this, "Consultando inventario...", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón Volver
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Cierra esta actividad y regresa a la anterior
            }
        });
    }
}