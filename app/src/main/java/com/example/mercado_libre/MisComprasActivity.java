package com.example.mercado_libre;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.adapter.PedidoAdapter;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.Pedido;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MisComprasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_compras);

        RecyclerView rv = findViewById(R.id.rvMisCompras);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Llamar al backend (Usuario 1 fijo por ahora)
        RetrofitClient.getApi().obtenerHistorial(1L).enqueue(new Callback<List<Pedido>>() {
            @Override
            public void onResponse(Call<List<Pedido>> call, Response<List<Pedido>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PedidoAdapter adapter = new PedidoAdapter(MisComprasActivity.this, response.body());
                    rv.setAdapter(adapter);
                } else {
                    Toast.makeText(MisComprasActivity.this, "Sin compras", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Pedido>> call, Throwable t) {
                Toast.makeText(MisComprasActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}