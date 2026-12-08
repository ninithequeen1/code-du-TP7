public class Essayer{
    public void main (String[] args){
       String ville="Mahdia";
       String activite="visite guidée";
       String text="java et le POO";
       System.out.println(ville.length());
       System.out.println(ville.charAt(0));
       System.out.println(ville.substring(1,5));
       System.out.println(ville +""+ activite);
        System.out.println(String.valueOf(12));
         System.out.println(ville.equals(activite));
        
int nombre = 25;
        String nombreEnTexte = String.valueOf(nombre);
        System.out.println(nombreEnTexte);

     String chiffres = "123";
        int entier = Integer.parseInt(chiffres);
        System.out.println(entier);   
System.out.println(ville.toUpperCase());


String copie = ville;
        System.out.println(copie);
    }
}