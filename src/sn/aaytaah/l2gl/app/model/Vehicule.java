package sn.aaytaah.l2gl.app.model;

import java.util.Objects;

public class Vehicule {
    private String immatriculation;
    private String marque;
    private String modele;
    private boolean disponible;
    private int kilometrage;
    private String etat;

    public Vehicule(String immatriculation, String marque, String modele) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    // @Override
    // public String toString() {
    // return "Vehicule{" +
    // "immat='" + immatriculation + '\'' +
    // ", marque='" + marque + '\'' +
    // ", modele='" + modele + '\'' +
    // '}';
    // }

    // equals basé sur l'immatriculation
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Vehicule))
            return false;
        Vehicule v = (Vehicule) o;
        return Objects.equals(immatriculation, v.immatriculation);
    }

    // hashCode basé sur l'immatriculation
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }

    @Override
    public String toString() {
        return immatriculation + " - " + marque + " " + modele;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public String getEtat() {
        return etat;
    }

}
