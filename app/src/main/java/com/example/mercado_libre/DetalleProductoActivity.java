package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.CarritoRequest;
import com.example.mercado_libre.util.SessionManager;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleProductoActivity extends AppCompatActivity {

    private SessionManager sessionManager;
    private Long productoId; // ID para enviar al backend

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        // Inicializar el gestor de sesión
        sessionManager = new SessionManager(this);

        // 1. Recibir datos del Intent
        String nombre = getIntent().getStringExtra("nombre");
        double precio = getIntent().getDoubleExtra("precio", 0.0);
        String imagen = getIntent().getStringExtra("imagen");
        String descripcion = getIntent().getStringExtra("descripcion");
        // Importante: Asegúrate de que el Adapter esté enviando este extra "id"
        productoId = getIntent().getLongExtra("id", 0);

        android.util.Log.d("DEBUG_APP", "Producto ID a comprar: " + productoId);
        // 2. Enlazar vistas
        TextView tvTitulo = findViewById(R.id.tvTituloDetalle);
        TextView tvPrecio = findViewById(R.id.tvPrecioDetalle);
        TextView tvDescripcion = findViewById(R.id.tvDescripcionDetalle);
        ImageView imgDetalle = findViewById(R.id.imgDetalle);
        Button btnCarrito = findViewById(R.id.btnAgregarCarrito);

        // 3. Pintar datos en pantalla
        tvTitulo.setText(nombre);
        tvPrecio.setText("S/ " + precio);
        tvDescripcion.setText(descripcion != null ? descripcion : "Sin descripción disponible.");

        if (imagen != null && !imagen.isEmpty()) {
            Glide.with(this).load(imagen).into(imgDetalle);
        }

        // 4. Acción del botón "Agregar al Carrito"
        btnCarrito.setOnClickListener(v -> {
            if (sessionManager.isLoggedIn()) {
                // Si el usuario ya inició sesión, intentamos agregar al carrito
                agregarProductoAlCarrito();
            } else {
                // Si NO ha iniciado sesión, lo mandamos al Login
                Toast.makeText(this, "Debes iniciar sesión para comprar", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(DetalleProductoActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }

    private void agregarProductoAlCarrito() {
        // Obtenemos el token guardado y le agregamos el prefijo "Bearer "
        String token = "Bearer " + sessionManager.getToken();

        // Creamos la petición (Usuario ID 1 hardcodeado por ahora, Producto ID real, Cantidad 1)
        // Nota: Idealmente el backend debería saber quién es el usuario por el token,
        // pero tu DTO CarritoRequest pide usuarioId explícito.
        CarritoRequest request = new CarritoRequest(1L, productoId, 1);

        RetrofitClient.getApi().agregarAlCarrito(token, request).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(DetalleProductoActivity.this, "¡Producto agregado al carrito!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(DetalleProductoActivity.this, "Error al agregar: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(DetalleProductoActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                t.printStackTrace(); // Para verlo en el Logcat
            }
        });
    }
}