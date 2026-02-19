package forelesning.uke08.i_fjor.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Denne klassen er laget for å vise at avhengig av hvilket Interface
 * (Collection/List/ArrayList) man definerer en klasse som så får
 * man ulike mulige metoder å bruke. Collection < List < ArrayList.
 * Feilene som står nederst vil gradvis bli oppstå etterhvert man endrer 
 * hvilken av linjene 18 - 20 som har fjernet kommentaren.
 */
public class Sammenlikne {
    
    public static void main(String[] args) {
        // Bytt ut og se at metodemuligheter varierer.
        
        // Collection<String> liste = new ArrayList<>(); 
        // List<String> liste = new ArrayList<>(); 
        ArrayList<String> liste = new ArrayList<>(1000); // Hva er 1000?
        
        /**
         * Hva skjer? På venstre side av = definerer vi egenskapene E for
         * objektet (her et interface). På høyre side definerer vi hvilken 
         * klasse Y vi ønsker å bruke for å implementere E. 
         * Y kan gjerne støtte mer, men vi vil bare se de metodene
         * som er definert av E. 
         */

        // Et par metoder i Collection-interfacet
        liste.add("a");
        liste.add("b");
        liste.add("c");

        System.out.println("Elementer i samlingen: " + liste.size());
        System.out.println("Inneholder samlingen 'a'? " + liste.contains("a"));
        for (String string : liste) {
            System.out.println(string);
        }

        // Metoder som finnes i interfacet List (Ikke alle):
        for (int i = 0; i < liste.size(); i++) {
            System.out.println("Element på indeks " + i + ": " + liste.get(i));
        }
        System.out.println("Indeks til elementet 'd': " + liste.indexOf("d"));

        // En metode som bare finnes i ArrayList
        liste.trimToSize();
        System.out.println(liste);

    }
}