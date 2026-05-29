package com.example.cuatropantallas;

import android.os.Bundle;

import android.content.Intent;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Pantalla5 extends AppCompatActivity {

    private BottomNavigationView menuInferior;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla5);

        menuInferior = findViewById(R.id.menuInferior);

        // Marcar el ítem de Configuración como activo
        menuInferior.setSelectedItemId(R.id.nav_configuracion);

        // Configurar navegación
        menuInferior.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_productos) {
                    // Ir a Pantalla3 (Productos)
                    startActivity(new Intent(Pantalla5.this, Pantalla3.class));
                    overridePendingTransition(0, 0);
                    finish();
                    return true;
                }
                else if (id == R.id.nav_ventas) {
                    // Ir a Pantalla4 (Ventas)
                    startActivity(new Intent(Pantalla5.this, Pantalla4.class));
                    overridePendingTransition(0, 0);
                    finish();
                    return true;
                }
                else if (id == R.id.nav_configuracion) {
                    // Ya estás en Configuración
                    return true;
                }
                return false;
            }
        });
    }
}