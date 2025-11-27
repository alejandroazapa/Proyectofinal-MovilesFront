package com.example.mercado_libre.model;

public class Pedido {
    private Long id;
    private String fecha; // Lo manejaremos como String por simplicidad
    private double total;
    private String estado;

    // Getters
    public Long getId() { return id; }
    public String getFecha() { return fecha; }
    public double getTotal() { return total; }
    public String getEstado() { return estado; }
}