package com.example.cuatropantallas;

import android.os.Bundle;

import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Pantalla4 extends AppCompatActivity {
    private BottomNavigationView menuInferior;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla4);

        // TODO: Tu código del BottomNavigationView aquí
        BottomNavigationView menuInferior = findViewById(R.id.menuInferior);
        menuInferior.setSelectedItemId(R.id.nav_ventas);

        menuInferior.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_productos) {
                startActivity(new Intent(Pantalla4.this, Pantalla3.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            else if (id == R.id.nav_ventas) {
                return true;
            }
            else if (id == R.id.nav_configuracion) {
                startActivity(new Intent(Pantalla4.this, Pantalla5.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }
}