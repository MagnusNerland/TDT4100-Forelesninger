package pensum.designmonstre.kode.delegering;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Enkel implementasjon av Logger som skriver til konsollen.
 * 
 * Denne klassen fungerer som en delegat i delegeringsmønsteret.
 */
public class ConsoleLogger implements Logger {
    
    private String className;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public ConsoleLogger(String className) {
        this.className = className;
    }
    
    private void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.printf("[%s] %s %s: %s%n", timestamp, level, className, message);
    }
    
    @Override
    public void fatal(String message) {
        log("FATAL", message);
    }
    
    @Override
    public void error(String message) {
        log("ERROR", message);
    }
    
    @Override
    public void warning(String message) {
        log("WARNING", message);
    }
    
    @Override
    public void info(String message) {
        log("INFO", message);
    }
}
