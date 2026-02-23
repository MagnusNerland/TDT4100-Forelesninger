package forelesning.uke09.movies;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

/**
 * En demonstrasjon av hvordan vi kan lese og analysere filmdata ved bruk av 
 * en rad-basert tilnærming, der hver film representeres som et map (GenericHashMap).
 * 
 * Metodene viser forskjellige operasjoner en kan gjøre på objekt-strømmer (streams), uten
 * at det er ment at koden er mest mulig strømlinjeformet eller effektiv.
 */
public class ReadMoviesSet {

    // Kolonnetitler, hentet fra første linje i filen
    String[] headers;

    // Public, bare så man kan leke med den på forelesning. Ellers bør jo denne settes til private
    public Collection<GenericHashMap> movies = new ArrayList<>();

    /**
     * Les første rad fra fil, bruk den til å hente ut kolonnetitlene, og lagre dem i headers-arrayen.
     */
    private void readHeaders(InputStream istr) {
        headers = new BufferedReader(new InputStreamReader(istr))
                .lines().findFirst().get().split("\t");
    }

    /**
     * Leser inn filmene fra filen og legger dem i samlingen movies.
     * 
     * Bruker Files.lines for å opprette et streams-objekt, og hopper over første linje (headers) med skip(1).
     */
    private void readMovies(Path path) {
        try { 
            this.movies = Files.lines(path)
                    .skip(1) // Hopper over første linje, den inneholder navnet på hver kategori
                    .map(s -> new GenericHashMap(headers, s.split("\t"))) // Mekke nytt objekt for hver film
                    .toList();

        } catch (Exception e) {
            System.out.println("Feil: " + e);
        }
    }

    /** 
     * Konstruktør
     * Leser inn data fra filen ved å kalle på readHeaders og readMovies.
     */
    public ReadMoviesSet(String filename) {
        try {
            InputStream istr = getClass().getResourceAsStream(filename);
            this.readHeaders(istr);

            Path path = Paths.get(getClass().getResource(filename).toURI());
            this.readMovies(path);

        } catch (Exception e) {
            System.out.println("Feil: " + e);
        }
    }

    /**
     * Demonstrerer bruk av findFirst() for å hente det aller første 
     * elementet i samlingen.
     */
    public void printFirstMovie() {
        movies.stream().findFirst().ifPresent(movie -> 
            System.out.println("Første film: " + movie));
    }

    /**
     * Demonstrerer filtrering av data basert på en verdi i mappet.
     * Her filtrerer vi på 'titleType' (f.eks. 'movie').
     */
    public void printMoviesOfType(String type) {
        
        List<GenericHashMap> filtered = movies.stream()
                .filter(m -> m.getData("titleType").equals(type))
                .limit(5) // Begrenser til 5 for lesbarhet
                .toList();

        System.out.println("\nDe 5 første av type '" + type + "': " + filtered);
    }

    /**
     * Tell antall elementer som matcher et filter.
     */
    public void countMovies() {

        long count = movies.stream()
                .filter(m -> m.getData("titleType").equals("movie"))
                .count();
        System.out.println("\nAntall filmer i datasettet: " + count);
    }

    /**
     * Demonstrerer kombinasjon av filter, map og toList.
     * Henter ut bare tittelen på alle filmer som inneholder søkeordet.
     */
    public void printTitlesContaining(String searchWord) {
    
        List<String> titles = movies.stream()
                .filter(m -> m.getData("titleType").equals("movie"))
                .filter(m -> m.getData("primaryTitle").contains(searchWord))
                .map(m -> m.getData("primaryTitle"))
                .toList();

        System.out.println("\nFilmer med '" + searchWord + "' i tittelen: " + titles);
    }

    /**
     * Demonstrerer mer avansert bruk av stream med numeriske operasjoner.
     * Hopper over filmer uten årstall (\N) og regner ut gjennomsnittlig startår.
     */
    public void printAverageStartYear() {
        movies.stream()
                .filter(m -> !m.getData("startYear").equals("\\N"))
                .mapToInt(m -> Integer.parseInt(m.getData("startYear")))
                .average()
                .ifPresent(avg -> System.out.println("\nGjennomsnittlig startår: " + (int) avg));
    }

    /**
     * Demonstrerer sikker håndtering av søkeresultater som kan være tomme 
     * ved hjelp av Optional.
     */
    public void demonstrateOptional(String searchTitle) {
        System.out.println("\nSøker etter '" + searchTitle + "':");
        Optional<GenericHashMap> result = findFirstofType(m -> 
                m.getData("originalTitle").toLowerCase().contains(searchTitle.toLowerCase()));

        result.ifPresentOrElse(
            hit -> System.out.println("Fant treff: " + hit.getData("primaryTitle")),
            () -> System.out.println("Ingen filmer matchet søket.")
        );
    }

    public Optional<GenericHashMap> findFirstofType(Predicate<GenericHashMap> pred) {
        return this.movies.stream().filter(pred).findFirst();
    }

    public List<String> findAllOfType(Predicate<GenericHashMap> pred) {
        return this.movies.stream().filter(pred).map(m -> m.getData("primaryTitle")).toList();
    }

    public static void main(String[] args) {
        ReadMoviesSet rf = new ReadMoviesSet("movies.txt");

        // Kall de ulike demonstrasjonsmetodene:
        rf.printFirstMovie();
        rf.printMoviesOfType("movie");
        rf.countMovies();
        rf.printTitlesContaining("The");
        rf.printAverageStartYear();
        
        // Demonstrer Optional-håndtering (treff vs ingen treff)
        rf.demonstrateOptional("Matrix");
        rf.demonstrateOptional("FinnesIkke");
    }
}
