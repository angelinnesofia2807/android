package com.pipe.avi.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.pipe.avi.R;
import com.pipe.avi.model.Aspirante;
import com.pipe.avi.network.AspirantesApi;
import com.pipe.avi.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditarPerfilActivity extends AppCompatActivity {

    TextInputEditText etNombre, etIdentificacion, etCorreo, etTelefono, etRol;
    MaterialButton btnGuardar;
    String token;
    int aspiranteId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_perfil);

        SharedPreferences prefs = getSharedPreferences("AUTH_PREFS", Context.MODE_PRIVATE);
        token = prefs.getString("token", null);
        aspiranteId = getIntent().getIntExtra("aspiranteId", 0);

        if (token == null) {
            Toast.makeText(this, getString(R.string.error_usuario_no_identificado), Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Vincular vistas
        etNombre = findViewById(R.id.etNombre);
        etIdentificacion = findViewById(R.id.etIdentificacion);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        etRol = findViewById(R.id.etRol);
        btnGuardar = findViewById(R.id.btnGuardar);

        // Bloquear campos no editables
        etIdentificacion.setEnabled(false);
        etIdentificacion.setFocusable(false);
        etRol.setEnabled(false);
        etRol.setFocusable(false);

        btnGuardar.setEnabled(false);

        // Cargar datos actuales usando el Token (Igual que en React)
        cargarDatosPerfil();

        btnGuardar.setOnClickListener(v -> guardarPerfil());
    }

    private void cargarDatosPerfil() {
        btnGuardar.setText(R.string.msg_guardando);

        AspirantesApi api = RetrofitClient.getClient().create(AspirantesApi.class);
        // GET /api/perfilaspirante con Bearer Token (Igual que en React)
        api.getPerfil("Bearer " + token).enqueue(new Callback<Aspirante>() {
            @Override
            public void onResponse(Call<Aspirante> call, Response<Aspirante> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Aspirante a = response.body();

                    // Llenar campos con la información real recibida por el Token
                    etNombre.setText(a.getNombreCompleto());
                    etIdentificacion.setText(String.valueOf(a.getIdASPIRANTE()));
                    etCorreo.setText(a.getEmail());
                    etTelefono.setText(a.getTelefono());
                    etRol.setText("Aspirante");

                    btnGuardar.setEnabled(true);
                    btnGuardar.setText(getString(R.string.btn_guardar_cambios));
                } else {
                    Toast.makeText(EditarPerfilActivity.this, "Error al cargar perfil del servidor", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Aspirante> call, Throwable t) {
                Toast.makeText(EditarPerfilActivity.this, getString(R.string.error_conexion), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void guardarPerfil() {
        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError(getString(R.string.error_nombre_vacio));
            return;
        }

        btnGuardar.setEnabled(false);
        btnGuardar.setText(R.string.msg_guardando);

        Aspirante aspirante = new Aspirante();
        aspirante.setNombreCompleto(nombre);
        aspirante.setEmail(correo);
        aspirante.setTelefono(telefono);

        AspirantesApi api = RetrofitClient.getClient().create(AspirantesApi.class);
        // PATCH /api/perfilaspirante/editar con Bearer Token (Igual que en React)
        api.editarPerfilPatch("Bearer " + token, aspirante).enqueue(new Callback<Aspirante>() {
            @Override
            public void onResponse(Call<Aspirante> call, Response<Aspirante> response) {
                btnGuardar.setEnabled(true);
                btnGuardar.setText(getString(R.string.btn_guardar_cambios));

                if (response.isSuccessful()) {
                    Toast.makeText(EditarPerfilActivity.this, getString(R.string.toast_perfil_actualizado), Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(EditarPerfilActivity.this, "Error al actualizar datos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Aspirante> call, Throwable t) {
                btnGuardar.setEnabled(true);
                btnGuardar.setText(getString(R.string.btn_guardar_cambios));
                Toast.makeText(EditarPerfilActivity.this, getString(R.string.error_conexion), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
