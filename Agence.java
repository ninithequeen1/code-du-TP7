import java.util.ArrayList;

public class Agence {
    private ArrayList<Materiel> parc = new ArrayList<>();
    private ArrayList<Location> locations = new ArrayList<>();

    // Enregistrer un nouveau véhicule ou matériel
    public void ajouterMateriel(Materiel m) {
        parc.add(m);
    }

    // Afficher les équipements disponibles
    public void afficherDisponibles() {
        for (Materiel m : parc) {
            if (m.isDisponible()) {
                System.out.println(m);
            }
        }
    }

    // Rechercher un équipement selon un critère (ici : l'identifiant)
    public Materiel rechercherParId(String id) {
        for (Materiel m : parc) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;   // non trouvé
    }

    // Autre critère : la désignation contient un mot
    public void rechercherParDesignation(String mot) {
        for (Materiel m : parc) {
            if (m.getDesignation().toLowerCase().contains(mot.toLowerCase())) {
                System.out.println(m);
            }
        }
    }

    // Modifier les informations d'un équipement
    public boolean modifierMateriel(String id, String designation, double tarifJour) {
        Materiel m = rechercherParId(id);
        if (m == null) return false;
        m.setDesignation(designation);
        m.setTarifJour(tarifJour);
        return true;
    }

    // Supprimer un équipement du parc
    public boolean supprimerMateriel(String id) {
        Materiel m = rechercherParId(id);
        if (m == null) return false;
        return parc.remove(m);
    }

    // Gérer une location
    public Location enregistrerLocation(Client c, String idMateriel, int jours) {
        Materiel m = rechercherParId(idMateriel);
        if (m == null || !m.isDisponible()) {
            return null;            // introuvable ou déjà loué
        }
        m.louer();                  // passe à indisponible
        Location l = new Location(c, m, jours);
        locations.add(l);
        return l;
    }

    // Gérer le retour d'un équipement
    public void enregistrerRetour(String idMateriel) {
        Materiel m = rechercherParId(idMateriel);
        if (m != null) {
            m.restituer();          // redevient disponible
        }
    }
}