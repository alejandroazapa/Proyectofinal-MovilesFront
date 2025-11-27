package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.adapter.CarritoAdapter;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.ItemCarrito;
import com.example.mercado_libre.util.SessionManager;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CarritoActivity extends AppCompatActivity {

    private RecyclerView rvCarrito;
    private TextView tvTotal;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        sessionManager = new SessionManager(this);
        rvCarrito = findViewById(R.id.rvListaCarrito);
        tvTotal = findViewById(R.id.tvTotalMonto);
        Button btnPagar = findViewById(R.id.btnPagar);

        rvCarrito.setLayoutManager(new LinearLayoutManager(this));

        // Cargar datos
        cargarCarrito();

        btnPagar.setOnClickListener(v -> {
            // Verificar sesión nuevamente por seguridad
            if (!sessionManager.isLoggedIn()) {
                Toast.makeText(this, "Sesión inválida", Toast.LENGTH_SHORT).show();
                return;
            }

            // 1. Preparar datos
            String token = "Bearer " + sessionManager.getToken();
            Long usuarioId = 1L; // Hardcodeado por ahora, idealmente vendría del SessionManager

            // 2. Llamar al Backend para procesar la compra
            RetrofitClient.getApi().realizarCompra(token, usuarioId).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response.isSuccessful()) {
                        // 3. ¡ÉXITO! Ir a la pantalla verde
                        Intent intent = new Intent(CarritoActivity.this, CompraExitosaActivity.class);
                        startActivity(intent);
                        finish(); // Cierra el carrito para que no puedas volver atrás
                    } else {
                        Toast.makeText(CarritoActivity.this, "Error al comprar: " + response.code(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    Toast.makeText(CarritoActivity.this, "Fallo de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void cargarCarrito() {
        if (!sessionManager.isLoggedIn()) {
            Toast.makeText(this, "Sesión expirada", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String token = "Bearer " + sessionManager.getToken();
        // Asumiendo usuario ID 1 fijo por ahora
        RetrofitClient.getApi().obtenerCarrito(token, 1L).enqueue(new Callback<List<ItemCarrito>>() {
            @Override
            public void onResponse(Call<List<ItemCarrito>> call, Response<List<ItemCarrito>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<ItemCarrito> items = response.body();
                    
                    // Mostrar lista
                    CarritoAdapter adapter = new CarritoAdapter(CarritoActivity.this, items);
                    rvCarrito.setAdapter(adapter);

                    // Calcular Total
                    calcularTotal(items);
                } else {
                    Toast.makeText(CarritoActivity.this, "Carrito vacío o error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ItemCarrito>> call, Throwable t) {
                Toast.makeText(CarritoActivity.this, "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void calcularTotal(List<ItemCarrito> items) {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.getSubtotal();
        }
        tvTotal.setText("S/ " + String.format("%.2f", total));
    }
}