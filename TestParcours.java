public class TestParcours {
    public static void main(String[] args) {
        
        Parcours p1 = new Parcours("Médina de Monastir", "Monastir", 90);
        Parcours p2 = new Parcours("Ribat et plages", "Sousse", 120);

        
        ParcoursGuide pg = new ParcoursGuide("Amphithéâtre d'El Jem", "El Jem", 150, "Sami");

        
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(pg);

        
        p1.setDuree(100);

        
        System.out.println(p1);
    }
}