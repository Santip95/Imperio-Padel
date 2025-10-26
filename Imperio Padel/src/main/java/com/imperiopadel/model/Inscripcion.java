package com.imperiopadel.model;

public class Inscripcion {

    private int id;
    private int socioId;
    private int torneoId;

    public Inscripcion(int id, int socioId, int torneoId) {
        this.id = id;
        this.socioId = socioId;
        this.torneoId = torneoId;
    }

    public int getId() {
        return id;
    }

    public int getSocioId() {
        return socioId;
    }

    public int getTorneoId() {
        return torneoId;
    }
}
