package forelesning.uke10.observa.stocks;

/**
 * Fryktelig enkel lytter (les FileObserver for en større greie)
 * Eneste ting som skjer ved update her er at ting skrives ut til terminalvinduet.
 */
public class PrintObserver implements IObserver {

    StockObservable observable;

    public PrintObserver(StockObservable observable) {
        this.observable = observable;
        observable.addListener(this);
    }

    @Override
    public void update(IObservable subject, String name) {
        System.out.println("PrintObserver: Ny verdi for "+name+": "+
            subject.getValue(name));
    }
}
