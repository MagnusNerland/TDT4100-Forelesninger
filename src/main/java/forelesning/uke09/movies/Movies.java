package forelesning.uke09.movies;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

/**
 * En demonstrasjon av hvordan vi kan lese og analysere filmdata ved bruk av 
 * en enkel {@link DataFrame}. Dette skiller seg fra ReadMoviesSet (radbasert)
 * ved at vi her fokuserer mer på operasjoner på kolonner.
 */
public class Movies {

    private DataFrame df = new DataFrame();

    public Movies(String filename) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream(filename)))) {
            
            // Les headers (første linje)
            String headerLine = reader.readLine();
            if (headerLine != null) {
                String[] headers = headerLine.split("\t");
                for (String h : headers) {
                    df.addColumn(h);
                }
            }

            // Les resten av dataene (rader)
            String line;
            while ((line = reader.readLine()) != null) {
                df.addRow(line.split("\t"));
            }
            System.out.println("Lest inn " + df.size() + " rader til DataFrame.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Henter ut en enkelt søyle (kolonne).
     */
    public void printUniqueTitleTypes() {
        List<String> types = df.getColumn("titleType").stream().distinct().toList();
        System.out.println("\nUnike typer i datasettet: " + types);
    }

    /**
     * Tell antall rader som matcher et filter.
     */
    public void countMovies() {
        long count = df.countWhere("titleType", s -> s.equals("movie"));
        System.out.println("\nAntall rader som er av typen 'movie': " + count);
    }

    /**
     * Regn ut gjennomsnitt på et felt i alle rader.
     */
    public void printAverageDuration() {
        df.averageOfColumn("runtimeMinutes").ifPresent(avg -> 
            System.out.printf("\nGjennomsnittlig spilletid: %.1f minutter%n", avg));
    }

    /**
     * Hent ut alle rader som er filmer, 
     * akkurat som i ReadMoviesSet, men ved å jobbe med DataFrame-index.
     */
    public void printTitlesWhereLongerThan(double minutes) {
        List<String> titles = new ArrayList<>();
        List<String> lengths = df.getColumn("runtimeMinutes");
        List<String> allTitles = df.getColumn("primaryTitle");

        for (int i = 0; i < df.size(); i++) {
            if (!lengths.get(i).equals("\\N") && Double.parseDouble(lengths.get(i)) > minutes) {
                titles.add(allTitles.get(i));
            }
        }
        System.out.println("\nFilmer lenger enn " + minutes + " min: " + titles);
    }

    public static void main(String[] args) {
        Movies movies = new Movies("movies.txt");

        // Kaller metodene:
        movies.printUniqueTitleTypes();
        movies.countMovies();
        movies.printAverageDuration();
        movies.printTitlesWhereLongerThan(180); // Veldig lange filmer
    }
}
