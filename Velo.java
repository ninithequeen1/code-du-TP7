public class Velo extends Materiel {
    private boolean electrique;

    public Velo(String id, String designation, double tarifJour, boolean electrique) {
        super(id, designation, tarifJour);
        this.electrique = electrique;
    }

    public boolean isElectrique() { return electrique; }

    public String toString() {
        return super.toString() + (electrique ? " - électrique" : " - classique");
    }
}