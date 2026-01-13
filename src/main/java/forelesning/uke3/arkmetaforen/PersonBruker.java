package forelesning.uke3.arkmetaforen;

// Følgende import er IKKE nødvendig fordi PersonBruker er i samme pakke som Person.
// import forelesning.uke3.arkmetaforen.Person;    

/**
 * En enkel klasse for å demonstrere bruk av Person-klassen fra en SAMME pakke.
 * Herfra har vi tilgang til alt som ikke er private i Person-klassen.
 */
public class PersonBruker {
    public static void main(String[] args) {
        Person p1 = new Person("Ola");
        Person p2 = new Person("Kari");

        p1.siHei(p2);
        p2.siHei(p1);


        //Følgende linje fungerer fordi getAntallPersoner er i samme pakke, selv om den ikke er public.
         System.out.println("Antall personer opprettet: " + Person.getAntallPersoner());
    }
}
