package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class CompraExitosaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compra_exitosa);

        Button btnVolver = findViewById(R.id.btnVolverInicio);

        btnVolver.setOnClickListener(v -> {
            // Volver al Home y borrar el historial de pantallas anteriores
            Intent intent = new Intent(CompraExitosaActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}