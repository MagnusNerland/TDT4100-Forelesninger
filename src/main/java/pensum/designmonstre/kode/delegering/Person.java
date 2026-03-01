package pensum.designmonstre.kode.delegering;

import java.util.ArrayList;
import java.util.List;

/**
 * Eksempel på at delegeringsteknikken er rimelig enkel i prinsippet.
 * 
 * Denne klassen demonstrerer hvordan et objekt kan delegere oppgaver til et internt objekt.
 * Person-klassen har en 1-n-assosiasjon til seg selv (barn), representert ved en liste.
 * Delegeringsteknikken brukes for å kapsle inn logikken for å håndtere denne assosiasjonen.
 * 
 * Merk at denne formen for delegering er noe dere har gjort mange ganger før, dere har
 * bare ikke visst at dere har fulgt et designmønster... ;-) 
 * 
 * Merk også at denne formen for delegering er helt intern, siden omverden ikke kjenner til
 * at du har implementert oppførselen til Person ved hjelp av delegering. Ikke bryr omverden
 * seg heller!
 * 
 * Det finnes derimot en mer komplisert form, der delegering brukes ved at man henter *inn*
 * en komponent via en parameter. Dette tillater en *dynamisk* delgering, og kan studeres
 * i Meta-klassene i samme mappe.
 */
public class Person {

    private String name;
    private int age;
    private List<Person> children = new ArrayList<>();

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /**
     * Delegerer til den interne listen for å få antall barn.
     */
    public int getChildCount() {
        return children.size();
    }

    /**
     * Delegerer til den interne listen for å hente et bestemt barn.
     */
    public Person getChild(int i) {
        return children.get(i);
    }

    /**
     * Delegerer til den interne listen for å legge til et barn.
     */
    public void addChild(Person child) {
        children.add(child);
    }

    @Override
    public String toString() {
        return String.format("%s (%d)", name, age);
    }

    /**
     * Hovedmetode for å demonstrere Person-klassen og delegeringsteknikken.
     */
    public static void main(String[] args) {
        // Opprett en forelder
        Person parent = new Person("Ola", 35);
        
        // Opprett noen barn
        Person child1 = new Person("Kari", 8);
        Person child2 = new Person("Per", 5);
        
        // Legg til barn ved hjelp av delegering til intern liste
        parent.addChild(child1);
        parent.addChild(child2);
        
        // Har vi laget noe som virker, da?
        System.out.println("Forelder: " + parent);
        System.out.println("Antall barn: " + parent.getChildCount());
        System.out.println("Barn:");
        for (int i = 0; i < parent.getChildCount(); i++) {
            System.out.println("  - " + parent.getChild(i));
        }
    }
}
