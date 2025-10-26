package com.imperiopadel.model;

public abstract class Persona {

    protected int id;
    protected String nombre;
    protected String telefono;
    protected String mail;

    public Persona(int id, String nombre, String telefono, String mail) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.mail = mail;
    }

    public abstract String mostrarIdentificacion();

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getMail() {
        return mail;
    }
}
