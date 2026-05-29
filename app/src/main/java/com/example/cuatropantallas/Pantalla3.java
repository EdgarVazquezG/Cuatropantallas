package com.example.cuatropantallas;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
public class Pantalla3 extends AppCompatActivity {

    private BottomNavigationView menuInferior;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla3); // Ajusta el nombre de tu layout

        menuInferior = findViewById(R.id.menuInferior);

        // Marcar el ítem activo actual
        menuInferior.setSelectedItemId(R.id.nav_productos);

        // Listener para navegación
        menuInferior.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_productos) {
                // Ya estás aquí, pero por si acaso
                return true;
            }
            else if (id == R.id.nav_ventas) {
                startActivity(new Intent(Pantalla3.this, Pantalla4.class));
                overridePendingTransition(0, 0); // Sin animación (opcional)
                return true;
            }
            else if (id == R.id.nav_configuracion) {
                startActivity(new Intent(Pantalla3.this, Pantalla5.class));
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });
    }
}