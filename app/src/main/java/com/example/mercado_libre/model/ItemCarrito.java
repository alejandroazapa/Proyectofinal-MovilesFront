package com.example.mercado_libre.model;

public class ItemCarrito {
    private Long id;
    private int cantidad;
    private Long productoId;
    private String productoNombre;
    private double productoPrecio;
    private String productoImagen;

    // Getters
    public Long getId() { return id; }
    public int getCantidad() { return cantidad; }
    public String getProductoNombre() { return productoNombre; }
    public double getProductoPrecio() { return productoPrecio; }
    public String getProductoImagen() { return productoImagen; }
    
    // Helper para calcular total
    public double getSubtotal() { return cantidad * productoPrecio; }
}