public class Client {
    private String idClient;
    private String nom;
    private String telephone;

    public Client(String idClient, String nom, String telephone) {
        this.idClient = idClient;
        this.nom = nom;
        this.telephone = telephone;
    }

    public String getIdClient() { return idClient; }
    public String getNom() { return nom; }
    public String getTelephone() { return telephone; }

    public String toString() {
        return idClient + " - " + nom + " (" + telephone + ")";
    }
}