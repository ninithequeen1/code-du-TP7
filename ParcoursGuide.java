
public class ParcoursGuide extends Parcours{
    private  String nomGuide;
     public ParcoursGuide(String intitule ,String villeDepart, int duree,String nomGuideString){
        super(intitule,villeDepart,duree);
        this.nomGuide=nomGuide;
     }
     public String getNomGuide()  { 
        return nomGuide; }

    
    public String toString() {
        return super.toString() + " - guide : " + nomGuide;
    }

}
