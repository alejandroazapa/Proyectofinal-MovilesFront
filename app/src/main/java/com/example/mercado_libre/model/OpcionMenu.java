package com.example.mercado_libre.model;

public class OpcionMenu {
    private String titulo;
    private int icono; // Usaremos IDs de recursos (R.drawable.algo)

    public OpcionMenu(String titulo, int icono) {
        this.titulo = titulo;
        this.icono = icono;
    }

    public String getTitulo() { return titulo; }
    public int getIcono() { return icono; }
}