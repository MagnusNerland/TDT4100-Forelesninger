package forelesning.uke3.vanlig_java;

import forelesning.uke3.arkmetaforen.Person;    

/**
 * En enkel klasse for å demonstrere bruk av Person-klassen fra en annen pakke.
 * Herfra har vi kun tilgang til det som er public i Person-klassen.
 */
public class PersonBruker {
    public static void main(String[] args) {
        Person p1 = new Person("Ola");
        Person p2 = new Person("Kari");

        p1.siHei(p2);
        p2.siHei(p1);


        //Følgende linje ville gitt kompileringsfeil, fordi getAntallPersoner ikke er public, og fra en annen pakke.
        // System.out.println("Antall personer opprettet: " + Person.getAntallPersoner());
    }
}
