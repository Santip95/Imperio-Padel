package com.imperiopadel.model;

public class Socio extends Persona {
    private String apellido;
    private String estadoCuota;

    public Socio(int id, String nombre, String apellido, String telefono, String mail, String estadoCuota) {
        super(id, nombre, telefono, mail);
        this.apellido = apellido;
        this.estadoCuota = estadoCuota;
    }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEstadoCuota() { return estadoCuota; }
    public void setEstadoCuota(String estadoCuota) { this.estadoCuota = estadoCuota; }

    @Override
    public String mostrarIdentificacion() {
        return "Socio #" + id + " - " + nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return String.format("#%d - %s %s | %s | %s | cuota: %s",
                id, nombre, apellido, telefono, mail, estadoCuota);
    }
}
