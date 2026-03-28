package sn.aaytaah.l2gl.app.model;

import java.util.*;
import java.util.stream.Collectors;

public class ParcAutoService {

    private List<Vehicule> vehicules = new ArrayList<>();
    private Map<String, Vehicule> indexParImmat = new HashMap<>();
    private Map<Long, List<Entretien>> entretiensParVehiculeId = new HashMap<>();

    // Ajouter
    public void ajouterVehicule(Vehicule v) {
        if (v == null || v.getImmatriculation() == null)
            return;

        if (indexParImmat.containsKey(v.getImmatriculation())) {
            System.out.println("⚠️ Doublon détecté !");
            return;
        }

        vehicules.add(v);
        indexParImmat.put(v.getImmatriculation(), v);
    }

    // Supprimer
    public void supprimerVehicule(String immat) {
        Vehicule v = indexParImmat.get(immat);

        if (v != null) {
            vehicules.remove(v);
            indexParImmat.remove(immat);
        }
    }

    // Rechercher
    public Vehicule rechercher(String immat) {
        return indexParImmat.get(immat);
    }

    // Set de véhicules uniques
    public Set<Vehicule> vehiculesUniques() {
        return new HashSet<>(vehicules);
    }

    // Affichage
    public void afficherTous() {
        for (Vehicule v : vehicules) {
            System.out.println(v);
        }
    }

    public void ajouterEntretien(Entretien e) {
        if (e == null || e.getVehiculeId() == null)
            return;

        // récupérer la liste existante ou créer une nouvelle
        List<Entretien> liste = entretiensParVehiculeId.get(e.getVehiculeId());

        if (liste == null) {
            liste = new ArrayList<>();
            entretiensParVehiculeId.put(e.getVehiculeId(), liste);
        }

        liste.add(e);
    }

    public List<Entretien> getEntretiens(Long vehiculeId) {
        List<Entretien> liste = entretiensParVehiculeId.get(vehiculeId);

        if (liste == null) {
            return new ArrayList<>(); // jamais null
        }

        return liste;
    }

    public List<Vehicule> getVehiculesDisponibles() {
        return vehicules.stream()
                .filter(Vehicule::isDisponible)
                .toList();
    }

    public List<String> getImmatriculationsTriees() {
        return vehicules.stream()
                .map(Vehicule::getImmatriculation)
                .sorted()
                .toList();
    }

    public List<Vehicule> getTop3Kilometrage() {
        return vehicules.stream()
                .sorted((v1, v2) -> Integer.compare(v2.getKilometrage(), v1.getKilometrage()))
                .limit(3)
                .toList();
    }

    public double getKilometrageMoyen() {
        return vehicules.stream()
                .mapToInt(Vehicule::getKilometrage)
                .average()
                .orElse(0.0);
    }

    public Map<String, Long> countParEtat() {
        return vehicules.stream()
                .collect(Collectors.groupingBy(
                        Vehicule::getEtat,
                        Collectors.counting()));
    }

    public Map<Long, Integer> totalCoutEntretienParVehicule() {
        return entretiensParVehiculeId.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(
                        Entretien::getVehiculeId,
                        Collectors.summingInt(Entretien::getCout)));
    }
}
