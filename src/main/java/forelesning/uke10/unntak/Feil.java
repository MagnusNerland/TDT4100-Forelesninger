package forelesning.uke10.unntak;

import java.io.IOException;

/**
 * Vi har to typer feil i Java - checked og unchecked. Ja, det er teit.
 * - Checked - IOException, FileNotFoundException og fler MÅ 
 *   håndteres lokalt i metoden eller spesifikt beskrives at den utløser unntaket.
 * - Unchecked - de fleste andre, de har man mer slækk med.
 * 
 * Poenget med denne klassen er å vise hvordan man må håndtere unntak av disse typene-.
 * kallMetode utløser en IOException. Derfor får den en rød strek.
 * Vi må enten løse dette lokalt i den statiske klassen, så den ikke
 * utløser det, eller håndtere at unntaket utløses.
 * 
 * Det siste alternativet løses i to steg:
 * - Først må en si at kallMetode kan utløse IOException
 * - Deretter må metoden som kaller kallMetode håndtere dette i en try
 * - Prøv å fikse det selv! 
 * - Målet her er jo bare å unngå at det blir noen røde streker, eksempelet
 *   GJØR jo ikkeno.
 */
class Kall {

    public static String kallMetode() {

        // Først unhecked - se hvordan å ukommentere enten throw eller de to andre
        // ikke lager noen røde streker. Så unntaket kan oppstå, men det er opp til
        // deg å håndtere det.

        // throw new ArithmeticException("Du kan ikke dele noe på null!");
        // int a = 4/0;
        // return String.valueOf(a);

        // Så checked. 
        throw new IOException("Det ble noe feil med noe.");

    }
}


public class Feil {
    
    private String feilMetode() {
        return Kall.kallMetode();
    }

    public static void main(String[] args) {
        Feil f = new Feil();
        System.out.println(f.feilMetode());
    }

}
