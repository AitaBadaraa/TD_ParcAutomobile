package sn.aaytaah.l2gl.app.model;

import java.time.LocalDate;

public class Entretien {

    private Long vehiculeId;
    private String description;
    private LocalDate date;
    private int cout;



    public Entretien(Long vehiculeId, String description, LocalDate date) {
        this.vehiculeId = vehiculeId;
        this.description = description;
        this.date = date;
    }

    public Long getVehiculeId() {
        return vehiculeId;
    }

    @Override
    public String toString() {
        return date + " - " + description;
    }

    public int getCout() {
    return cout;
}
}