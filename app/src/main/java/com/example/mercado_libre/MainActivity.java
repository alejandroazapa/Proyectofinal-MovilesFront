package com.example.mercado_libre;

import android.content.Intent;
import android.os.Bundle;
import android.view.View; // Importante
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mercado_libre.adapter.MenuAdapter;
import com.example.mercado_libre.adapter.ProductoAdapter;
import com.example.mercado_libre.api.RetrofitClient;
import com.example.mercado_libre.model.OpcionMenu;
import com.example.mercado_libre.model.Producto;
import com.example.mercado_libre.util.SessionManager;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvMenuHorizontal;
    RecyclerView rvProductos;
    EditText etBuscador;
    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sessionManager = new SessionManager(this);

        // --- 0. RECIBIR FILTROS DE OTRAS PANTALLAS ---
        long filtroCategoriaId = getIntent().getLongExtra("filtro_categoria_id", -1);

        // --- 1. CONFIGURACIÓN DEL BUSCADOR ---
        etBuscador = findViewById(R.id.etBuscador);
        etBuscador.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String termino = etBuscador.getText().toString().trim();
                if (!termino.isEmpty()) {
                    buscarProductos(termino);
                } else {
                    cargarProductos();
                }
                return true;
            }
            return false;
        });

        // --- 2. BOTÓN CARRITO ---
        ImageView btnCarrito = findViewById(R.id.btnIrAlCarrito);
        btnCarrito.setOnClickListener(v -> {
            // El carrito ya valida la sesión internamente en su Activity
            Intent intent = new Intent(MainActivity.this, CarritoActivity.class);
            startActivity(intent);
        });

        // --- 3. BOTÓN UBICACIÓN (HEADER) ---
        View btnUbicacion = findViewById(R.id.btnUbicacionHeader);
        if (btnUbicacion != null) {
            btnUbicacion.setOnClickListener(v -> {
                if (sessionManager.isLoggedIn()) {
                    startActivity(new Intent(MainActivity.this, UbicacionesActivity.class));
                } else {
                    Toast.makeText(MainActivity.this, "Inicia sesión para gestionar tus direcciones", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity.this, LoginActivity.class));
                }
            });
        }

        // --- 4. CONFIGURACIÓN DEL MENÚ HORIZONTAL ---
        rvMenuHorizontal = findViewById(R.id.rvMenuHorizontal);
        rvMenuHorizontal.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        List<OpcionMenu> opciones = new ArrayList<>();
        opciones.add(new OpcionMenu("Categorías", android.R.drawable.ic_menu_sort_by_size));
        opciones.add(new OpcionMenu("Ofertas", android.R.drawable.ic_menu_day));
        opciones.add(new OpcionMenu("Historial", android.R.drawable.ic_menu_recent_history));
        opciones.add(new OpcionMenu("Supermercado", android.R.drawable.ic_menu_my_calendar));
        opciones.add(new OpcionMenu("Moda", android.R.drawable.ic_menu_gallery));
        opciones.add(new OpcionMenu("Vender", android.R.drawable.ic_menu_upload));
        opciones.add(new OpcionMenu("Ayuda", android.R.drawable.ic_menu_help));
        opciones.add(new OpcionMenu("Mi Cuenta", android.R.drawable.ic_menu_my_calendar));

        MenuAdapter menuAdapter = new MenuAdapter(opciones);

        menuAdapter.setOnItemClickListener(titulo -> {
            switch (titulo) {
                case "Historial":
                    if (sessionManager.isLoggedIn()) {
                        startActivity(new Intent(MainActivity.this, MisComprasActivity.class));
                    } else {
                        Toast.makeText(MainActivity.this, "Inicia sesión para ver tu historial", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(MainActivity.this, LoginActivity.class));
                    }
                    break;

                case "Ofertas":
                    cargarOfertas();
                    break;

                case "Categorías":
                    startActivity(new Intent(MainActivity.this, CategoriasActivity.class));
                    break;

                case "Supermercado":
                case "Moda":
                    filtrarPorCategoriaNombre(titulo);
                    break;

                case "Mi Cuenta":
                    if (sessionManager.isLoggedIn()) {
                        startActivity(new Intent(MainActivity.this, PerfilActivity.class));
                    } else {
                        startActivity(new Intent(MainActivity.this, LoginActivity.class));
                    }
                    break;

                default:
                    Toast.makeText(MainActivity.this, "Sección: " + titulo, Toast.LENGTH_SHORT).show();
                    break;
            }
        });

        rvMenuHorizontal.setAdapter(menuAdapter);

        // --- 5. CONFIGURACIÓN DE PRODUCTOS (GRID) ---
        rvProductos = findViewById(R.id.rvProductos);
        rvProductos.setLayoutManager(new GridLayoutManager(this, 2));

        if (filtroCategoriaId != -1) {
            cargarProductosPorCategoria(filtroCategoriaId);
        } else {
            cargarProductos();
        }
    }

    // --- MÉTODOS DE API ---

    private void cargarProductos() {
        RetrofitClient.getApi().obtenerProductos().enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    rvProductos.setAdapter(new ProductoAdapter(MainActivity.this, response.body()));
                }
            }
            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Sin conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void buscarProductos(String termino) {
        RetrofitClient.getApi().buscarProductos(termino).enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Producto> lista = response.body();
                    if (lista.isEmpty()) Toast.makeText(MainActivity.this, "Sin resultados", Toast.LENGTH_SHORT).show();
                    rvProductos.setAdapter(new ProductoAdapter(MainActivity.this, lista));
                }
            }
            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error búsqueda", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarOfertas() {
        RetrofitClient.getApi().obtenerOfertas().enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Producto> ofertas = response.body();
                    if (ofertas.isEmpty()) Toast.makeText(MainActivity.this, "No hay ofertas hoy", Toast.LENGTH_SHORT).show();
                    rvProductos.setAdapter(new ProductoAdapter(MainActivity.this, ofertas));
                    Toast.makeText(MainActivity.this, "Ofertas 🔥", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {}
        });
    }

    private void cargarProductosPorCategoria(Long id) {
        RetrofitClient.getApi().obtenerProductosPorCategoria(id).enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Producto> lista = response.body();
                    if (lista.isEmpty()) Toast.makeText(MainActivity.this, "Categoría vacía", Toast.LENGTH_SHORT).show();
                    rvProductos.setAdapter(new ProductoAdapter(MainActivity.this, lista));
                }
            }
            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {}
        });
    }

    private void filtrarPorCategoriaNombre(String nombre) {
        Toast.makeText(this, "Buscando " + nombre + "...", Toast.LENGTH_SHORT).show();
        RetrofitClient.getApi().buscarCategoria(nombre).enqueue(new Callback<com.example.mercado_libre.model.Categoria>() {
            @Override
            public void onResponse(Call<com.example.mercado_libre.model.Categoria> call, Response<com.example.mercado_libre.model.Categoria> response) {
                if (response.isSuccessful() && response.body() != null) {
                    cargarProductosPorCategoria(response.body().getId());
                } else {
                    Toast.makeText(MainActivity.this, "Categoría no encontrada", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<com.example.mercado_libre.model.Categoria> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error de red", Toast.LENGTH_SHORT).show();
            }
        });
    }
}