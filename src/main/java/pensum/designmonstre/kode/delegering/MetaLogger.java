package pensum.designmonstre.kode.delegering;

import java.util.ArrayList;
import java.util.List;

/**
 * Meta-logger som delegerer til ett eller flere underliggende loggingsrammeverk.
 *
 * Dette er et eksempel på delegeringsteknikken i praksis:
 * - MetaLogger er den delegerende
 * - De underliggende loggerne (ConsoleLogger, FileLogger, etc.) er delegatene
 *
 * MetaLogger implementerer samme interface (Logger) som delegatene, noe som gjør det
 * mulig å bytte ut delegater dynamisk uten å endre koden som bruker MetaLogger.
 *
 * I dette eksempelet delegeres ulike loggnivåer til ulike loggere:
 * - error() delegeres til errorLogger
 * - warning() og info() delegeres til warningLoggers
 */
public class MetaLogger implements Logger {

    private Logger errorLogger;
    private List<Logger> warningLoggers = new ArrayList<>();

    /**
     * Setter loggeren som skal motta error-meldinger.
     * @param logger Loggeren som skal motta error
     */
    public void setErrorLogger(Logger logger) {
        this.errorLogger = logger;
    }

    /**
     * Legger til en logger som skal motta warning og info meldinger.
     * @param logger Loggeren som skal motta warning og info
     */
    public void addWarningLogger(Logger logger) {
        this.warningLoggers.add(logger);
    }

    /**
     * Fjerner en warning-logger.
     * @param logger Loggeren som skal fjernes
     */
    public void removeWarningLogger(Logger logger) {
        this.warningLoggers.remove(logger);
    }

    /**
     * Delegerer fatal-melding til error-loggeren.
     */
    @Override
    public void fatal(String message) {
        if (errorLogger != null) {
            errorLogger.fatal(message);
        }
    }

    /**
     * Delegerer error-melding til error-loggeren.
     */
    @Override
    public void error(String message) {
        if (errorLogger != null) {
            errorLogger.error(message);
        }
    }

    /**
     * Delegerer warning-melding til alle warning-loggere.
     */
    @Override
    public void warning(String message) {
        for (Logger logger : warningLoggers) {
            logger.warning(message);
        }
    }

    /**
     * Info-nivå håndterer jeg selv.
     */
    @Override
    public void info(String message) {
        System.out.println("Metalogger fikk denne som behandles selv: "+message+".");
    }

    /**
     * Hovedmetode for å demonstrere MetaLogger og delegering med interface.
     */
    public static void main(String[] args) {
        // Opprett meta-loggeren (den delegerende)
        MetaLogger metaLogger = new MetaLogger();

        // Opprett og sett error-logger (L1 i bildet)
        ConsoleLogger errorLogger = new ConsoleLogger("ErrorLogger");
        metaLogger.setErrorLogger(errorLogger);

        // Opprett og legg til warning-loggere (LN i bildet)
        ConsoleLogger warningLogger1 = new ConsoleLogger("WarningLogger1");
        FileLogger warningFileLogger = new FileLogger("WarningLogger2", "warnings.log");
        metaLogger.addWarningLogger(warningLogger1);
        metaLogger.addWarningLogger(warningFileLogger);

        System.out.println("=== Kall på error() - går kun til errorLogger ===");
        metaLogger.error("Dette er en feil");

        System.out.println("\n=== Kall på warn() - går til alle warningLoggers ===");
        metaLogger.warning("Dette er en advarsel");

        System.out.println("\n=== Kall på info() - bør håndteres internt ===");
        metaLogger.info("Dette er info");

        System.out.println("\n=== Kall på fatal() - går til errorLogger ===");
        metaLogger.fatal("Kritisk feil!");

        System.out.println("\nSjekk 'warnings.log' for meldinger fra FileLogger.");

        System.out.println("Hva med stien til filen?"); 
        // Sjekk ut hvordan getFilePath løser dette med nio sin Path
        System.out.println(warningFileLogger.getFilePath().toString());    }
}
