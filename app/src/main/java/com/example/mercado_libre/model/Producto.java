package com.example.mercado_libre.model;

public class Producto {
    private Long id;
    private String nombre;
    private double precioActual;
    private String imagenUrl;
    private boolean esOferta;
    private int porcentajeDescuento;
    private String descripcion;

    // ... los getters que ya tenías ...
    public Long getId() { return id; }
    public String getDescripcion() { return descripcion; } // <--- AGREGA ESTO

    // Getters necesarios para mostrar la info
    public String getNombre() { return nombre; }
    public double getPrecioActual() { return precioActual; }
    public String getImagenUrl() { return imagenUrl; }
    public boolean isEsOferta() { return esOferta; }
    public int getPorcentajeDescuento() { return porcentajeDescuento; }


}