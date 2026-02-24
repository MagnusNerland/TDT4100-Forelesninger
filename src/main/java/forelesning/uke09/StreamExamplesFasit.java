package forelesning.uke09;

import java.util.*;
import java.util.stream.*;

/**
 * Merk: Dette er fasitfilen.
 *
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
public class StreamExamplesFasit {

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

        List<String> resultat = navn.stream()
                .filter(n -> n.length() > 3)     // behold elementer som matcher
                .map(String::toUpperCase)         // transformer hvert element NB! nye objekter, ingen mutasjon
                .sorted()                         // sorter
                .toList();                        // samle til liste, kan også bruke Collect(Collectors.toList())

        System.out.println("resultat: " + resultat);
    }

    /**
        * Eksempel 2.
        *
        * Vis hvordan peek kan brukes til å inspisere elementer
        * underveis i en stream-pipeline, og skriv ut sluttresultatet.
     */
    public static void examplePeekDebugging() {
        List<String> navn = List.of("Ada", "Per", "Anne");

        List<String> resultat = navn.stream()
                .peek(n -> System.out.println("Inn: " + n))
                .filter(n -> n.length() > 3)
                .peek(n -> System.out.println("Etter filter: " + n))
                .map(String::toUpperCase)
                .peek(n -> System.out.println("Etter map: " + n))
                .toList();

        System.out.println("peek-resultat: " + resultat);
    }
    
    /**
        * Eksempel 3.
        *
        * Vis bruk av distinct, skip og limit:
        * 
        * Lag liste med unike navn, hopp over første og behold deretter bare to elementer.
        * Har rekkefølgen på operasjonene noe å si?
     */
    public static void exampleDistinctSkipLimit() {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");

        List<String> unikeTo = navn.stream()
                .distinct()                       // fjern duplikater
                .skip(1)                        // hopp over første
                .limit(2)                 // ta neste to
                .toList();

        System.out.println("unikeTo: " + unikeTo);
    }

    /**
        * Eksempel 4.
        *
        * Vis vanlige terminaloperasjoner på en stream:
        * - count
        * - anyMatch
        * - allMatch
        * - findFirst
        * Skriv ut resultatene.
     */
    public static void exampleTerminalOperations() {
        List<String> navn = List.of("Ada", "Per", "Anne", "Pia", "Ole", "Ada");

        long antall = navn.stream().count();
        boolean finnesAda = navn.stream().anyMatch("Ada"::equals);
        boolean alleMinst3 = navn.stream().allMatch(n -> n.length() >= 3);
        Optional<String> første = navn.stream().findFirst();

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

        int sumLengde = navn.stream()
                .map(String::length)
                .reduce(0, Integer::sum);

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

        Map<Integer, List<String>> gruppertPåLengde = navn.stream()
                .collect(Collectors.groupingBy(String::length));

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
        int[] tall = {1, 2, 3, 4, 5};
        int sum = Arrays.stream(tall).sum();
        System.out.println("sum: " + sum);

        String[] navnArray = {"Ole", "Dole", "Doffen", "Lise"};
        int sumLengde = Arrays.stream(navnArray)
                .mapToInt(String::length)
                .sum();
        System.out.println("sumLengde: " + sumLengde);

        int sumAvTall = IntStream.rangeClosed(1, 5).sum();
        System.out.println("sumAvTall: " + sumAvTall);

        IntStream tilfeldigTall = new Random().ints(5, 1, 100);
        tilfeldigTall.forEach(System.out::println);

        IntStream spesifikkeTall = IntStream.of(10, 20, 30);
        spesifikkeTall.forEach(System.out::println);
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
        exampleDistinctSkipLimit();
        exampleTerminalOperations();
        exampleReduce();
        exampleGroupingBy();
        examplePrimitiveStreams();
        examplePeekDebugging();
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
                exampleDistinctSkipLimit();
                break;
            case 3:
                exampleTerminalOperations();
                break;
            case 4:
                exampleReduce();
                break;
            case 5:
                exampleGroupingBy();
                break;
            case 6:
                examplePrimitiveStreams();
                break;
            case 7:
                examplePeekDebugging();
                break;
            default:
                System.out.println("Ugyldig eksempelnummer: " + selectedExample);
                System.out.println("Bruk et tall fra 1 til 7.");
        }
    }
}
