package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.adapter.UbicacionAdapter;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.Ubicacion;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UbicacionesActivity extends AppCompatActivity {

    RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubicaciones);

        rv = findViewById(R.id.rvUbicaciones);
        rv.setLayoutManager(new LinearLayoutManager(this));
        
        FloatingActionButton fab = findViewById(R.id.fabAgregar);
        fab.setOnClickListener(v -> {
            startActivity(new Intent(this, FormUbicacionActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarUbicaciones(); // Recargar al volver
    }

    private void cargarUbicaciones() {
        // Usuario 1 hardcodeado para la prueba
        RetrofitClient.getApi().obtenerUbicaciones(1L).enqueue(new Callback<List<Ubicacion>>() {
            @Override
            public void onResponse(Call<List<Ubicacion>> call, Response<List<Ubicacion>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    rv.setAdapter(new UbicacionAdapter(UbicacionesActivity.this, response.body()));
                }
            }
            @Override
            public void onFailure(Call<List<Ubicacion>> call, Throwable t) {
                Toast.makeText(UbicacionesActivity.this, "Error carga", Toast.LENGTH_SHORT).show();
            }
        });
    }
}