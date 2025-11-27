package com.example.mercado_libre;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.Ubicacion;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormUbicacionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_ubicacion);

        EditText etDir = findViewById(R.id.etDireccion);
        EditText etCiu = findViewById(R.id.etCiudad);
        EditText etRef = findViewById(R.id.etReferencia);
        Button btn = findViewById(R.id.btnGuardarUbicacion);

        btn.setOnClickListener(v -> {
            String dir = etDir.getText().toString();
            String ciu = etCiu.getText().toString();
            String ref = etRef.getText().toString();

            if (!dir.isEmpty() && !ciu.isEmpty()) {
                // Usuario 1 hardcodeado
                Ubicacion nueva = new Ubicacion(dir, ciu, ref, 1L);
                guardar(nueva);
            } else {
                Toast.makeText(this, "Completa dirección y ciudad", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void guardar(Ubicacion u) {
        RetrofitClient.getApi().crearUbicacion(u).enqueue(new Callback<Ubicacion>() {
            @Override
            public void onResponse(Call<Ubicacion> call, Response<Ubicacion> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(FormUbicacionActivity.this, "Guardado", Toast.LENGTH_SHORT).show();
                    finish(); // Volver a la lista
                } else {
                    Toast.makeText(FormUbicacionActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<Ubicacion> call, Throwable t) {
                Toast.makeText(FormUbicacionActivity.this, "Error red", Toast.LENGTH_SHORT).show();
            }
        });
    }
}