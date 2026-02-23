package forelesning.uke09.iostreams;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

/**
 * Klasse som bruker FileReader fra IO-biblioteket til å lese inn en fil (her leser den seg sin egen kildekode!)
 * 
 * FileReader er en såkalt "character stream", som leser inn tegn (char) fra en fil,
 * i motsetning til "byte streams" som leser inn bytes.
 * Det gjør at den håndterer tekstdata på en mer naturlig måte, og tar seg av eventuelle tegnkodingsproblemer.
 * Her bruker vi standard Charset (typisk utf-8).
 */
public class BrukFileReader {
    public static void main(String[] args) {

        // Dette er en relativ bane, så den må kjøres fra VSCode-prosjektets rotmappe
        String path = "src/main/java/forelesning/uke09/iostreams/BrukFileReader.java";
        
        // Fil-objekt, som abstrakt representasjon av en fil i filsystemet, men lager ikke selve filen.
        // Selve filen forsøkes opprettes av FileReader når den prøver å åpne den for lesing, 
        File f = new File(path);    

        try (Reader reader = new FileReader(f)) {    // Try-with-resources anbefales!! reader lukkes automatisk etter try-blokken, selv om det oppstår en feil.
            
            char[] buffer = new char[1000];          // Buffer for lagre flere tegn om gangen, mer effektivt.
            int charCount = reader.read(buffer);     // Leser inn tegn, maksimum buffer.length, og returnerer antall tegn som faktisk ble lest inn,

            while (charCount != -1) {                // -1 hvis ingen tegn ble lest
                System.out.println(charCount);
                System.out.println(buffer);
                charCount = reader.read(buffer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
}
