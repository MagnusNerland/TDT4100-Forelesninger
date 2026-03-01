package forelesning.uke10.observa.stocks;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.DecimalFormat;

/**
 * Klassen abonnerer på endringer i en IObservable. StockObservable er jo en sånn en.
 * 
 * Det som skjer når den får inn beskjed om endringer er å sjekke om endringene gjelder "Equinoor".
 * Hvis så, åpner den filen 'stocks.txt' som ligger i rota til prosjektet (scroll helt ned i explorer
 * i VS Code). Deretter skriver den ut én ny linje med aksjens nye verdi. DecimalFormat bruker jeg
 * for å vise en måte å formattere desimaltall.
 * 
 * Jeg kunne sikkert ha åpnet filen én gang, og så bare skrevet til den, men jeg liker egentlig ikke
 * tanken på å skulle ha noe stående åpent. Prosessen med å skrive er uansett kort, og for et system
 * som dette er det ingen grunn til å perfeksjonere. Det er noe som kalles *premature optimization*.
 * Mye bedre å lage noe som virker, og så heller effektivisere hvis en ser at noe er en flaskehals!
 * 
 */
public class FileObserver implements IObserver {

    IObservable observable;
    DecimalFormat df = new DecimalFormat("##.#");


    public FileObserver(IObservable observable) {
        this.observable = observable;
        observable.addListener(this);
    }

    @Override
    public void update(IObservable subject, String what) {
        if (what.equals("Equinoor")) {

            // Denne ender opp i rota på prosjektet.
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("stocks.txt", true)))) {
                System.out.println();
                pw.print(what + ": "+df.format(subject.getValue(what))+"\n");
            } catch (Exception e) {
                System.out.println(e.getStackTrace());
            }

        }
    }
    
}
