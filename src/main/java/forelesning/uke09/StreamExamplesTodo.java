package forelesning.uke09;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Oppgave: Implementer stream-eksemplene i denne klassen.
 *
 * Hensikt:
 * - Øve på de vanligste operasjonene i Java Streams.
 * - Forstå forskjellen mellom mellomoperasjoner og terminaloperasjoner.
 * - Se hvordan primitive streams (IntStream) brukes i praksis.
 *
 * Hva dere skal gjøre:
 * - Fyll inn hver metode basert på Javadoc-beskrivelsen over metoden.
 * - Bruk tydelige variabelnavn og skriv ut resultatene med System.out.println.
 * - Kall alle metodene fra main, slik at hele eksempelpakken kan kjøres.
 */
public class StreamExamplesTodo {

    /**
        * Eksempel 1.
        *
     * Lag en typisk stream-pipeline som:
     * 1) filtrerer navn med lengde > 3,
     * 2) gjør navnene om til store bokstaver,
     * 3) sorterer resultatet,
     * 4) samler resultatet i en liste og skriver den ut.
     */
    public static void exampleFilterMapSorted() {
        List<String> navn = List.of("Adam", "Per", "Anne", "Pia", "Ole-Johan", "Ada");



    }

    /**
        * Eksempel 2.
        *
        * Vis hvordan peek kan brukes til å inspisere elementer
        * underveis i en stream-pipeline, og skriv ut sluttresultatet.
     */
    public static void examplePeekDebugging() {
        List<String> navn = List.of("Ada", "Per", "Anne");

        List<String> resultat = List.of(); 

        System.out.println("peek-resultat: " + resultat);
    }

    /**
        * Eksempel 3.
        *
     * Vis bruk av distinct, skip og limit:
     * - fjern duplikater,
     * - hopp over første element,
     * - behold deretter bare to elementer,
     * - skriv ut resultatlisten.
     */
    public static void exampleDistinctSkipLimit() {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");


    }

    /**
        * Eksempel 4.
        *
     * Vis vanlige terminaloperasjoner på en stream:
     * - count: Tell antall elementer i strømmen.
     * - anyMatch: Sjekk om det finnes et element som matcher en betingelse (f.eks. "Ada").
     * - allMatch: Sjekk om alle elementer har lengde minst tre
     * - findFirst: 
     * Skriv ut resultatene.
     */
    public static void exampleTerminalOperations() {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");

        long antall = 0; 
        boolean finnesAda = false; 
        boolean alleMinst3 = false; 
        Optional<String> første = Optional.empty(); 

        System.out.println("count: " + antall);
        System.out.println("anyMatch Ada: " + finnesAda);
        System.out.println("allMatch length>=3: " + alleMinst3);
        System.out.println("findFirst: " + første.orElse("(tom)"));
    }


    /**
        * Eksempel 5.
        *
     * Bruk reduce til å summere lengden av alle navn,
     * og skriv ut totalsummen.
     */
    public static void exampleReduce() {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");

        int sumLengde = 0; 

        System.out.println("sumLengde: " + sumLengde);
    }

    /**
        * Eksempel 6.
        *
     * Bruk groupingBy til å gruppere navn etter lengde.
     * Nøkkel i map = navnelengde, verdi = liste av navn med den lengden.
     * Skriv ut mappet.
     */
    public static void exampleGroupingBy() {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");

        Map<Integer, List<String>> gruppertPåLengde = Map.of(); 

        System.out.println("groupingBy length: " + gruppertPåLengde);
    }

    /**
        * Eksempel 7.
        *
     * Vis eksempler på primitive streams (IntStream):
     * - summer et int-array med Arrays.stream(...).sum()
     * - bruk mapToInt på en strøm av tekst
     * - bruk IntStream.rangeClosed(...)
     * - lag en liten strøm med tilfeldige tall
     * - lag en IntStream med IntStream.of(...)
     * Skriv ut relevante resultater.
     */
    public static void examplePrimitiveStreams() {
        int[] tall = {0};
        int sum = 0;
        
        System.out.println("sum: " + sum);
    }

    
    /**
        * Kjøring fra terminal:
        * - Uten argument: kjører alle eksempler i rekkefølge.
        * - Med argument 1-7: kjører kun det nummererte eksemplet.
     *
     * @param args kommandolinjeargumenter (brukes ikke)
     */
    public static void main(String[] args) {
        if (args.length > 0) {
            runSingleExample(args[0]);
            return;
        }

        exampleFilterMapSorted();
        examplePeekDebugging();
        exampleDistinctSkipLimit();
        exampleTerminalOperations();
        exampleReduce();
        exampleGroupingBy();
        examplePrimitiveStreams();
    }

    private static void runSingleExample(String exampleNumber) {
        int selectedExample;
        try {
            selectedExample = Integer.parseInt(exampleNumber);
        } catch (NumberFormatException e) {
            System.out.println("Ugyldig argument: " + exampleNumber);
            System.out.println("Bruk et tall fra 1 til 7.");
            return;
        }

        switch (selectedExample) {
            case 1:
                exampleFilterMapSorted();
                break;
            case 2:
                examplePeekDebugging();
                break;
            case 3:
                exampleDistinctSkipLimit();
                break;
            case 4:
                exampleTerminalOperations();
                break;
            case 5:
                exampleReduce();
                break;
            case 6:
                exampleGroupingBy();
                break;
            case 7:
                examplePrimitiveStreams();
                break;
            default:
                System.out.println("Ugyldig eksempelnummer: " + selectedExample);
                System.out.println("Bruk et tall fra 1 til 7.");
        }
    }
}
