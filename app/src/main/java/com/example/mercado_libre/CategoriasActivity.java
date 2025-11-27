package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.adapter.CategoriaAdapter;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.Categoria;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CategoriasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categorias);

        RecyclerView rv = findViewById(R.id.rvCategorias);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Llamar al backend para llenar la lista
        RetrofitClient.getApi().obtenerCategorias().enqueue(new Callback<List<Categoria>>() {
            @Override
            public void onResponse(Call<List<Categoria>> call, Response<List<Categoria>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Categoria> lista = response.body();

                    // --- DEBUG ---
                    Toast.makeText(CategoriasActivity.this, "Recibí " + lista.size() + " categorías", Toast.LENGTH_SHORT).show();

                    if (lista.isEmpty()) {
                        // Si llega vacía, el problema es del backend
                        Toast.makeText(CategoriasActivity.this, "Backend envió lista vacía", Toast.LENGTH_LONG).show();
                    }

                    CategoriaAdapter adapter = new CategoriaAdapter(CategoriasActivity.this, lista, categoria -> {
                        Intent intent = new Intent(CategoriasActivity.this, MainActivity.class);
                        intent.putExtra("filtro_categoria_id", categoria.getId());
                        intent.putExtra("filtro_nombre", categoria.getNombre());
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    });
                    rv.setAdapter(adapter);
                } else {
                    Toast.makeText(CategoriasActivity.this, "Error backend: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<Categoria>> call, Throwable t) {
                Toast.makeText(CategoriasActivity.this, "Error de red", Toast.LENGTH_SHORT).show();
            }
        });
    }
}