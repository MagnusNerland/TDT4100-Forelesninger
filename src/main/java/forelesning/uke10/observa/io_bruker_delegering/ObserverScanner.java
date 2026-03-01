package forelesning.uke10.observa.io_bruker_delegering;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Observer-grensesnittet definerer kontrakten for objekter som ønsker å motta
 * varsler om endringer fra et observert objekt (Observable).
 * 
 * Dette er en del av Observer-mønsteret, hvor:
 * - Observable (EventSource) holder styr på en liste med Observer-objekter
 * - Når Observable endrer tilstand, varsler den alle registrerte Observere
 * - Hver Observer kan reagere på varsler på sin egen måte
 * 
 * Det som er spesielt her er at 
 * - vi deklarerer et Interface i samme fil. Det er absolutt mulig, sparer plass her.
 * - vi lager observatorene som lambdaer!
 * - Legg også merke til at lambdaene bruker {} - det er mulig å lage lenger kode
 *   også for lambdaer, en må ikke bare definere det som returneres. Her returneres
 *   det jo ikkeno, ettersom interfacet definerer update() som en void-metode.
 *      
 */
interface Observer {
    void update(String event);
}
  
class EventSource {
    List<Observer> observers = new ArrayList<>();
  
    void notifyObservers(String event) {
        observers.forEach(observer -> observer.update(event));
    }
  
    void addObserver(Observer observer) {
        observers.add(observer);
    }
  
    void scanSystemIn() {
        var scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            notifyObservers(line);
        }
        scanner.close();
    }
}

public class ObserverScanner {
    public static void main(String[] args) {
        System.out.println("Skriv inn tekst : ");
        var eventSource = new EventSource();
        
        eventSource.addObserver(event -> {
            System.out.println("Tok imot streng: " + event);
        });
        eventSource.addObserver(event -> {
            System.out.println("Antall bokstaver: " + event.length());
        });
        eventSource.addObserver(event -> {
            System.out.println("Ordene: " + String.join(", ", event.split(" ")));
        });
        
        // Observer som logger hendelser til fil med tidsstempel
        // Definerer statisk mappen der denne klassen ligger. 

        eventSource.addObserver(event -> {
            try {
                String path = "src/main/java/forelesning/uke10/observa/io_bruker_delegering/events.log";
                File logFile = new File(path); // Denne skal vi skrive til, i samme mappe!
                
                try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(logFile, true)))) {
                    System.out.println("Skriver til filen "+pw.getClass().toGenericString());
                    pw.println(LocalDateTime.now() + ": " + event);
                }
            } catch (IOException e) {
                System.err.println("Kunne ikke skrive til loggfil: " + e.getMessage());
            }
        });
        
        eventSource.scanSystemIn();
    }
}
