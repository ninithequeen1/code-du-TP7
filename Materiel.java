public class Materiel {
    private String id;
    private String designation;
    private double tarifJour;
    private boolean disponible;

    public Materiel(String id, String designation, double tarifJour) {
        this.id = id;
        this.designation = designation;
        this.tarifJour = tarifJour;
        this.disponible = true;
    }

    public String getId() { return id; }
    public String getDesignation() { return designation; }
    public double getTarifJour() { return tarifJour; }
    public boolean isDisponible() { return disponible; }

    public void setDesignation(String designation) { this.designation = designation; }
    public void setTarifJour(double tarifJour) { this.tarifJour = tarifJour; }

    public void louer() {
        if (disponible) {
            disponible = false;
        }
    }

    public void restituer() {
        disponible = true;
    }

    public double calculerPrix(int jours) {
        return tarifJour * jours;
    }

    public String toString() {
        return id + " - " + designation + " - " + tarifJour + " DT/jour"
               + (disponible ? " (disponible)" : " (loué)");
    }
}