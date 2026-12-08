public class PoidsLourd extends Materiel {
    private double chargeMax;
    private String typeVehicule;

    public PoidsLourd(String id, String designation, double tarifJour,
                      double chargeMax, String typeVehicule) {
        super(id, designation, tarifJour);
        this.chargeMax = chargeMax;
        this.typeVehicule = typeVehicule;
    }

    public double getChargeMax() { return chargeMax; }
    public String getTypeVehicule() { return typeVehicule; }

    public String toString() {
        return super.toString() + " - " + typeVehicule + ", charge max : " + chargeMax + " t";
    }
}