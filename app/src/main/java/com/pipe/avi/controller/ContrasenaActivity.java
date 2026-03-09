package com.pipe.avi.controller;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.pipe.avi.R;

public class ContrasenaActivity extends AppCompatActivity {

    EditText etActual, etNueva, etConfirmar;
    Button btnCambiar;

    // Simulación de contraseña actual (puedes traerla del login)
    String contraseñaGuardada = "123456";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contrasena);

        etActual = findViewById(R.id.etActual);
        etNueva = findViewById(R.id.etNueva);
        etConfirmar = findViewById(R.id.etConfirmar);
        btnCambiar = findViewById(R.id.btnCambiar);

        btnCambiar.setOnClickListener(v -> {

            String actual = etActual.getText().toString().trim();
            String nueva = etNueva.getText().toString().trim();
            String confirmar = etConfirmar.getText().toString().trim();

            // Validar campos vacíos
            if (TextUtils.isEmpty(actual) || TextUtils.isEmpty(nueva) || TextUtils.isEmpty(confirmar)) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validar contraseña actual
            if (!actual.equals(contraseñaGuardada)) {
                etActual.setError("Contraseña actual incorrecta");
                return;
            }

            // Validar mínimo 6 caracteres
            if (nueva.length() < 6) {
                etNueva.setError("Debe tener mínimo 6 caracteres");
                return;
            }

            // Validar confirmación
            if (!nueva.equals(confirmar)) {
                etConfirmar.setError("Las contraseñas no coinciden");
                return;
            }


            contraseñaGuardada = nueva;

            Toast.makeText(this, "Contraseña actualizada correctamente", Toast.LENGTH_LONG).show();

            // Limpiar campos
            etActual.setText("");
            etNueva.setText("");
            etConfirmar.setText("");
        });
    }
}