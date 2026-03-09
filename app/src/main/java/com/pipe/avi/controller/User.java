package com.pipe.avi.controller;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.pipe.avi.R;

public class User extends AppCompatActivity {

    Button btncerrarsesion;
    ImageButton btnhome, btnmap;
    LinearLayout LLcambiar, LLeditperfil;

    String password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        btncerrarsesion = findViewById(R.id.btncerrarsesion);
        btnhome = findViewById(R.id.btnhome);
        btnmap = findViewById(R.id.btnmap);
        LLcambiar = findViewById(R.id.LLcambiar);
        LLeditperfil = findViewById(R.id.LLeditperfil);

        password = getIntent().getStringExtra("password");

        LLeditperfil.setOnClickListener(v -> {
            Intent intent = new Intent(User.this, EditarPerfilActivity.class);
            intent.putExtra("password", password);
            startActivity(intent);
        });

        LLcambiar.setOnClickListener(v -> {
            Intent intent = new Intent(User.this, ContrasenaActivity.class);
            intent.putExtra("password", password);
            startActivity(intent);
        });

        btncerrarsesion.setOnClickListener(v -> {
            new AlertDialog.Builder(User.this)
                    .setTitle("Cerrar sesión")
                    .setMessage("¿Estás seguro de que deseas cerrar sesión?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        Intent intent = new Intent(User.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

        btnhome.setOnClickListener(v -> {
            Intent intent = new Intent(User.this, Principal.class);
            startActivity(intent);
        });

        btnmap.setOnClickListener(v -> {
            Intent intent = new Intent(User.this, Mapa.class);
            startActivity(intent);
        });
    }
}