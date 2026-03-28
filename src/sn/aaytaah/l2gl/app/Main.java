package sn.aaytaah.l2gl.app;

import sn.aaytaah.l2gl.app.model.ParcAutoService;
import sn.aaytaah.l2gl.app.model.Vehicule;

public class Main {
    public static void main(String[] args) {

        ParcAutoService parc = new ParcAutoService();

        // Création de véhicules
        Vehicule v1 = new Vehicule("DK-123-AA", "Toyota", "Corolla");
        Vehicule v2 = new Vehicule("DK-456-BB", "Peugeot", "208");
        Vehicule v3 = new Vehicule("DK-789-CC", "Hyundai", "i10");

        // Ajout
        parc.ajouterVehicule(v1);
        parc.ajouterVehicule(v2);
        parc.ajouterVehicule(v3);

        System.out.println(" Tous les véhicules ");
        parc.afficherTous();

        // Recherche
        System.out.println("\n Recherche DK-456-BB ");
        System.out.println(parc.rechercher("DK-456-BB"));

        // Suppression
        System.out.println("\n Suppression DK-456-BB ");
        parc.supprimerVehicule("DK-456-BB");

        // Vérification
        System.out.println("\n Après suppression ");
        parc.afficherTous();

        // Recherche après suppression
        System.out.println("\n Recherche après suppression ");
        System.out.println(parc.rechercher("DK-456-BB")); // null
    }
}