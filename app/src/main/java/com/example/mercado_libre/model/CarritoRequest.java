package com.example.mercado_libre.model;

public class CarritoRequest {
    private Long usuarioId; // Si tu backend lo pide explícito
    private Long productoId;
    private Integer cantidad;

    public CarritoRequest(Long usuarioId, Long productoId, Integer cantidad) {
        this.usuarioId = usuarioId;
        this.productoId = productoId;
        this.cantidad = cantidad;
    }
}