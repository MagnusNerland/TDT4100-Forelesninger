package pensum.designmonstre.kode.delegering;

/**
 * Interface for logging-funksjonalitet.
 * 
 * Dette interfacet definerer metoder for logging med ulike alvorlighetsgrader.
 * Både den delegerende og delegaten implementerer dette interfacet.
 */
public interface Logger {
    void fatal(String message);
    void error(String message);
    void warning(String message);
    void info(String message);
}
