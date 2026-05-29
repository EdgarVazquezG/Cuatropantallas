package com.example.cuatropantallas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Pantalla2 extends AppCompatActivity {

    EditText user, pass;
    Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla2);

        user = findViewById(R.id.user);
        pass = findViewById(R.id.pass);
        loginBtn = findViewById(R.id.btnIniciarSesion);

        loginBtn.setOnClickListener(v -> {

            if(user.getText().toString().equals("Edgar")
                    && pass.getText().toString().equals("12345")){

                startActivity(new Intent(this, Pantalla3.class));
                finish();

            } else {
                Toast.makeText(this,"Datos incorrectos",Toast.LENGTH_SHORT).show();
            }
        });
    }
}

