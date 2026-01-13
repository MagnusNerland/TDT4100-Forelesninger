package forelesning.uke3.arkmetaforen;

import java.util.Arrays;

/**
 * En enkel Person-klasse for å demonstrere arkmetaforen: Hvordan klasser er "blåkopier"
 * for objekter, og hvordan objekter har sine egne felt (tilstander). Vi ser videre hvordan
 * vi har lokale variable i metoder i kall-stakken og hvordan vi kan bruke statiske felt og metoder.
 */
public class Person {
    // Felt:
    private String navn;
    private int id;

    // Statisk felt:
    static private int teller = 0;

    // Konstruktør:
    public Person(String navn) {  
        this.navn = navn;
        teller++;
        this.id = teller;
    }

    public String getName() {
        return this.navn;
    }

    public int getId() {
        return this.id;
    }

    static int getAntallPersoner() {   // ikke public, dvs pakke-privat, kun tilgjengelig fra samme pakke
        // I statisk metode: Har tilgang til statiske felt (teller) og metoder, og eventuelle
        // input parametre (ingen her)
        return teller;
    }

    // Metode:
    public void siHei(Person annenPerson) {
        // I ikke-statisk metode: Har tilgang til både ikke-statiske felt (navn, id)
        // som er knyttet til dette objektet (this), til alle metoder i denne klassen,
        // statiske felt (teller), og input parametre (annenPerson)

        System.out.println("Hei " + annenPerson.getName() + ", jeg heter " +
                    getName() + " og mitt id-nummer er " + getId() + ".");
    }

    public static void main(String[] args) {
        /* I statisk metode: Har tilgang til
            - statiske felt (teller)
            - statiske metoder (getAntallPersoner)
            - input parametre (args), som og andre lokale variabler etter hvert som vi definerer dem
        */
        System.out.println("Starter program i Person-klassen.");
        System.out.println("Har tilgangtil statisk variabel, teller = " + teller);
        System.out.println("Har tilgang til statisk metode, antall personer = " + getAntallPersoner());
        System.out.println("Lokal variabel args = " + Arrays.toString(args));

        // Lager to Person-objekter, referert til av to lokale variable i main
        // Hver av dem får sitt eget "ark" med felt (navn og id)
        Person ola = new Person("Ola"); 
        Person kari = new Person("Kari");

        ola.siHei(kari);
        kari.siHei(ola);

        // Statiske metoder og felt kalles vanligvis på klassen, ikke på objekter:
        System.out.println("Antall personer: " + Person.getAntallPersoner());

        // Følgende fungerer, men er ikke anbefalt, siden det kan skape forvirring:
        // ola og kari er objekter, og getAntallPersoner er ikke knyttet til dem,
        // men til klassen Person
        System.out.println(ola.getAntallPersoner());
        System.out.println(kari.getAntallPersoner());
    }
}