public class Parcours{
    private String intitule;
    private String villeDepart;
    private int duree;
    public Parcours(String intitule ,String villeDepart, int duree){
        this.intitule=intitule;
        this.villeDepart=villeDepart;
        this.duree=duree;
    }
    public String getIntitule(){
        return intitule;
    }
    public String getVilleDepart(){
        return villeDepart;
    }
    public int getDuree(){
        return duree;
    }
    public void setDuree(int duree){
        this.duree=duree;
    
    }
     public String toString() {
        return intitule + " - départ : " + villeDepart + " - durée : " + duree + " min";
    }
}