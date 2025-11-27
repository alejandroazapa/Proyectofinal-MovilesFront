package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mercado_libre.util.SessionManager;

public class PerfilActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        SessionManager session = new SessionManager(this);

        TextView tvNombre = findViewById(R.id.tvNombrePerfil);
        TextView tvEmail = findViewById(R.id.tvEmailPerfil);
        Button btnSalir = findViewById(R.id.btnCerrarSesion);

        // Mostrar estado
        if (session.isLoggedIn()) {
            tvNombre.setText("¡Hola!");
            tvEmail.setText("Usuario conectado");
        } else {
            tvNombre.setText("Invitado");
            tvEmail.setText("Sin sesión");
            btnSalir.setText("Iniciar Sesión"); // Cambiamos el texto si no está logueado
        }

        btnSalir.setOnClickListener(v -> {
            if (session.isLoggedIn()) {
                // 1. Si está conectado -> Borrar token (Logout)
                session.logout();
            }
            
            // 2. Volver al Home y limpiar todo el historial de pantallas
            // Esto evita que al dar "Atrás" vuelvas al perfil logueado
            Intent intent = new Intent(PerfilActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}