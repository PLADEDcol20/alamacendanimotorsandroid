package com.danimotors.app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class AdministradorActivity extends AppCompatActivity {

    private Button btnVerVentas;
    private Button btnGestionarProductos;
    private Button btnReportes;
    private Button btnInventario;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_administrador);

        setTitle("Danimotors - Administrador");

        inicializarBotones();
        configurarEventos();
    }

    private void inicializarBotones() {
        btnVerVentas = findViewById(R.id.btnVerVentas);
        btnGestionarProductos = findViewById(R.id.btnGestionarProductos);
        btnReportes = findViewById(R.id.btnReportes);
        btnInventario = findViewById(R.id.btnInventario);
        btnVolver = findViewById(R.id.btnVolver);
    }

    private void configurarEventos() {
        btnVerVentas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdministradorActivity.this, "Cargando ventas...", Toast.LENGTH_SHORT).show();
            }
        });

        btnGestionarProductos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdministradorActivity.this, "Gestión de productos...", Toast.LENGTH_SHORT).show();
            }
        });

        btnReportes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdministradorActivity.this, "Generando reportes...", Toast.LENGTH_SHORT).show();
            }
        });

        btnInventario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdministradorActivity.this, "Consultando inventario...", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}