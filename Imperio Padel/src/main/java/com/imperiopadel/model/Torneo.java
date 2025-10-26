package com.imperiopadel.model;

import java.time.LocalDate;

public class Torneo {

    private int id;
    private String nombre;
    private String tipo;
    private LocalDate fecha;
    private String categoria;

    public Torneo(int id, String nombre, String tipo, LocalDate fecha, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.fecha = fecha;
        this.categoria = categoria;
    }

    public Torneo(String nombre, String tipo, LocalDate fecha, String categoria) {
        this(0, nombre, tipo, fecha, categoria);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return String.format("#%d | %s | %s | %s | cat: %s", id, nombre, tipo, fecha, categoria);
    }
}
