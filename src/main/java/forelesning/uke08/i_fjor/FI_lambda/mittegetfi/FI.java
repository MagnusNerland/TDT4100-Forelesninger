package forelesning.uke08.i_fjor.FI_lambda.mittegetfi;

import java.util.ArrayList;
import java.util.List;

/* 
Dette er omtrent det samme som skjer i de andre filene i mappen, alt i én fil.
Egentlig ikke noe som hindrer oss i å definere ting i samme fil, men det er kanskje 
ikke like oversiktlig. Indre klasser på denne måten er ikke pensum, ønsker bare å vise
at verden er enda større enn vi lærer i dette kurset! */

interface InternalGameInterface {
    void spill(String x);
}

public class FI {

    // Statiske, indre klasser kan lages uavhengig av om det er laget et hovedklasseobjekt eller ikke.
    private static class Spiller1 implements InternalGameInterface {
        @Override
        public void spill(String x) {
            System.out.println("Spiller1 spiller " + x);
        }
    }

    private static class Spiller2 implements InternalGameInterface {
        @Override
        public void spill(String x) {
            System.out.println("Spiller2 spiller " + x);
        }
    }

    public static void main(String[] args) {
        List<InternalGameInterface> spillere = new ArrayList<>();

        spillere.add(new Spiller1());
        spillere.add(new Spiller2());
        
        spillere.add(x -> System.out.println("Nekter. Henger " + x + " tilbake på veggen"));

        spillere.forEach(x -> x.spill("gitar"));
        // spillere.forEach(InternalGameInterface::spill)
    }
}
