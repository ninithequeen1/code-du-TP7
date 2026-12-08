public class Trottinette extends Materiel {
    private int autonomieKm;

    public Trottinette(String id, String designation, double tarifJour, int autonomieKm) {
        super(id, designation, tarifJour);
        this.autonomieKm = autonomieKm;
    }

    public int getAutonomieKm() { return autonomieKm; }

    public String toString() {
        return super.toString() + " - autonomie : " + autonomieKm + " km";
    }
}