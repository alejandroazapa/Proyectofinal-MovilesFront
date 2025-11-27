package com.example.mercado_libre.model;

public class Ubicacion {
    private Long id;
    private String direccion;
    private String ciudad;
    private String referencia;
    private Long usuarioId; // Para enviar al crear

    public Ubicacion(String direccion, String ciudad, String referencia, Long usuarioId) {
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.referencia = referencia;
        this.usuarioId = usuarioId;
    }

    public String getDireccion() { return direccion; }
    public String getCiudad() { return ciudad; }
    public String getReferencia() { return referencia; }
}