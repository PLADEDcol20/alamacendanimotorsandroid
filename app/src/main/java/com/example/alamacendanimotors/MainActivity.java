package com.danimotors.app;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Declaramos los botones
    private Button btnVendedor;
    private Button btnAdministrador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializamos los botones
        inicializarBotones();

        // Configuramos los eventos de click
        configurarEventos();
    }

    // Método para inicializar los botones
    private void inicializarBotones() {
        btnVendedor = findViewById(R.id.btnVendedor);
        btnAdministrador = findViewById(R.id.btnAdministrador);
    }

    // Método para configurar los eventos de click
    private void configurarEventos() {

        // Evento para el botón Vendedor
        btnVendedor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Mostramos un mensaje
                Toast.makeText(MainActivity.this, "Accediendo como Vendedor...", Toast.LENGTH_SHORT).show();

                // Creamos un Intent para ir a la pantalla del vendedor
                Intent intent = new Intent(MainActivity.this, VendedorActivity.class);
                startActivity(intent);
            }
        });

        // Evento para el botón Administrador
        btnAdministrador.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Mostramos un mensaje
                Toast.makeText(MainActivity.this, "Accediendo como Administrador...", Toast.LENGTH_SHORT).show();

                // Creamos un Intent para ir a la pantalla del administrador
                Intent intent = new Intent(MainActivity.this, AdministradorActivity.class);
                startActivity(intent);
            }
        });
    }
}