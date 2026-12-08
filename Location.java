public class Location {
    private Client client;
    private Materiel materiel;
    private int nbJours;
    private double prixTotal;

    public Location(Client client, Materiel materiel, int nbJours) {
        this.client = client;
        this.materiel = materiel;
        this.nbJours = nbJours;
        this.prixTotal = materiel.calculerPrix(nbJours);  // polymorphisme
    }
}