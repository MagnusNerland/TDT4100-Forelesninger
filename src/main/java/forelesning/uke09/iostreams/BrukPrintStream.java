package forelesning.uke09.iostreams;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;

/**
 * Eksempel som viser en PrintStream som skriver til en FileOutputStream.
 * 
 * PrinsStream håndterer formatering av data som tekst, og FileOutputStream håndterer skriving av de underliggende
 * bytes til en fil.
 * 
 * Den bruker "try-with-resources" for å automatisk lukke filen etter at den er ferdig med å skrive til den.
 */
public class BrukPrintStream {
    
    public static void main(String[] args) {

        String filnavn = "src/main/java/forelesning/uke09/iostreams/FileOutputStream.txt";

        String tekst = "Dette er kort tekst jeg vil skrive til en fil";

        try (FileOutputStream fos = new FileOutputStream(filnavn)) {
            PrintStream output = new PrintStream(fos);
            output.println(tekst);
        
            // output.close(); // Ikke nødvendig siden den lukker automatisk

        } catch (IOException e) {
            // Hvis det oppstår en IO-type feil under skrivingen
            e.printStackTrace();
        }

    }
}
