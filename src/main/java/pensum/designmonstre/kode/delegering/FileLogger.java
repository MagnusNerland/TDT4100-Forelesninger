package pensum.designmonstre.kode.delegering;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.Paths;
import java.nio.file.Path;

/**
 * Implementasjon av Logger som skriver hendelser til fil.
 *
 * Denne klassen fungerer som en delegat i delegeringsmønsteret og demonstrerer
 * bruk av fil-I/O (fra forrige uke) i kombinasjon med delegering.
 */
public class FileLogger implements Logger {

    private String className;
    private String filename;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Oppretter en ny FileLogger.
     *
     * @param className Navnet på klassen som logger
     * @param filename  Filen som loggmeldinger skal skrives til
     */
    public FileLogger(String className, String filename) {
        this.className = className;
        this.filename = filename;
    }

    /**
     * Skriver en loggmelding til fil.
     * Bruker try-with-resources for å sikre at filen lukkes automatisk.
     */
    private void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logLine = String.format("[%s] %s %s: %s", timestamp, level, className, message);

        // Try-with-resources sikrer at filen lukkes automatisk
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            writer.println(logLine);
        } catch (IOException e) {
            System.err.println("Kunne ikke skrive til loggfil: " + e.getMessage());
        }
    }

    @Override
    public void fatal(String message) {
        System.out.println("FileLogger fikk 'fatal': "+message+", lagrer til fil.");
        log("FATAL", message);
    }

    @Override
    public void error(String message) {
        System.out.println("FileLogger fikk error: "+message+",  lagrer til fil.");
        log("ERROR", message);
    }

    @Override
    public void warning(String message) {
        System.out.println("FileLogger fikk warning: "+message+",  lagrer til fil.");
        log("WARNING", message);
    }

    @Override
    public void info(String message) {
        System.out.println("FileLogger fikk INFO: "+message+",  lagrer til fil.");
        log("INFO", message);
    }

    /**
     * Henter filnavnet som loggeren skriver til.
     */
    public String getFilename() {
        return filename;
    }


    /**
     * Kunne vært spennende å hente ut den komplette stien til denne filen
     */
    public Path getFilePath() {
        return Paths.get(filename).toAbsolutePath();
    }


    /**
     * Hovedmetode for å demonstrere FileLogger.
     */
    public static void main(String[] args) {
        // Opprett en FileLogger som skriver til applikasjon.log
        FileLogger fileLogger = new FileLogger("MyApplication", "applikasjon.log");

        // Logg noen meldinger til fil
        fileLogger.info("Applikasjonen startet");
        fileLogger.warning("Dette er en advarsel");
        fileLogger.error("Dette er en feil");
        fileLogger.fatal("Kritisk feil!");

        System.out.println("Loggmeldinger er skrevet til: " + fileLogger.getFilename());

        System.out.println("Hva med stien til filen?");
        System.out.println(fileLogger.getFilePath().toString());
    }
}
