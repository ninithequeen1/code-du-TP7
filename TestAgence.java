public class TestAgence {
    public static void main(String[] args) {
        Agence ag = new Agence();
        ag.ajouterMateriel(new PoidsLourd("P1", "Camion-grue", 500, 20, "camion-grue"));
        ag.ajouterMateriel(new Velo("V1", "Velo electrique", 15, true));
        ag.ajouterMateriel(new Trottinette("T1", "Trottinette", 10, 30));
        Client c = new Client("C1", "Sami", "20123456");

        // Recherche
        System.out.println("Recherche V1 : " + (ag.rechercherParId("V1") != null));
        System.out.println("Recherche X9 : " + (ag.rechercherParId("X9") != null));

        // Prix (500 x 2)
        System.out.println("Prix P1 sur 2 jours : " + ag.rechercherParId("P1").calculerPrix(2));

        // Location et retour
        Location l1 = ag.enregistrerLocation(c, "V1", 3);
        System.out.println("Location V1 acceptée : " + (l1 != null));
        Location l2 = ag.enregistrerLocation(c, "V1", 2);
        System.out.println("2e location V1 refusée : " + (l2 == null));
        ag.enregistrerRetour("V1");
        Location l3 = ag.enregistrerLocation(c, "V1", 2);
        System.out.println("Location après retour acceptée : " + (l3 != null));

        // Modification et suppression
        System.out.println("Modification T1 : " + ag.modifierMateriel("T1", "Trottinette pro", 12));
        System.out.println("Suppression T1 : " + ag.supprimerMateriel("T1"));
        System.out.println("T1 après suppression : " + (ag.rechercherParId("T1") != null));

        // Équipements disponibles
        System.out.println("--- Disponibles ---");
        ag.afficherDisponibles();
    }
}