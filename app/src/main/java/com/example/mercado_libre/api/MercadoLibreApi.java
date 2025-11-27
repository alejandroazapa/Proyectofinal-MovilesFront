package com.example.mercado_libre.api;

import com.example.mercado_libre.model.CarritoRequest;
import com.example.mercado_libre.model.Categoria;
import com.example.mercado_libre.model.ItemCarrito;
import com.example.mercado_libre.model.Pedido;
import com.example.mercado_libre.model.Producto;
import com.example.mercado_libre.model.LoginRequest;
import com.example.mercado_libre.model.Ubicacion;

import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface MercadoLibreApi {
    @GET("/api/v1/productos")
    Call<List<Producto>> obtenerProductos();
    @POST("/api/v1/carrito")
    Call<ResponseBody> agregarAlCarrito(
            @Header("Authorization") String token,
            @Body CarritoRequest request
    );
    @POST("/api/v1/auth/login")
    Call<ResponseBody> login(@Body LoginRequest request);

    @GET("/api/v1/carrito/usuario/{usuarioId}")
    Call<List<ItemCarrito>> obtenerCarrito(
            @Header("Authorization") String token,
            @Path("usuarioId") Long usuarioId
    );
    @POST("/api/v1/pedidos/comprar/{usuarioId}")
    Call<ResponseBody> realizarCompra(
            @Header("Authorization") String token,
            @Path("usuarioId") Long usuarioId
    );
    @GET("/api/v1/pedidos/usuario/{usuarioId}")
    Call<List<Pedido>> obtenerHistorial(@Path("usuarioId") Long usuarioId);

    @GET("/api/v1/productos/search")
    Call<List<Producto>> buscarProductos(@Query("nombre") String nombre);

    @GET("/api/v1/productos/ofertas")
    Call<List<Producto>> obtenerOfertas();

    @GET("/api/v1/categorias")
    Call<List<Categoria>> obtenerCategorias();

    // 2. Obtener productos filtrados por categoría (Para cuando elijas una)
    @GET("/api/v1/productos/categoria/{id}")
    Call<List<Producto>> obtenerProductosPorCategoria(@Path("id") Long id);

    @GET("/api/v1/categorias/buscar")
    Call<Categoria> buscarCategoria(@Query("nombre") String nombre);

    @GET("/api/v1/ubicaciones/usuario/{id}")
    Call<List<Ubicacion>> obtenerUbicaciones(@Path("id") Long id);

    @POST("/api/v1/ubicaciones")
    Call<Ubicacion> crearUbicacion(@Body Ubicacion ubicacion);
}