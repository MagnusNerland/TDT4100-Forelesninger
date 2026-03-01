package forelesning.uke10.unntak;

import java.io.IOException;


/**
 * Poenget med denne klassen er å vise hvordan man må håndtere unntak.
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
        throw new IOException("Lala"); // IllegalArgumentException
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
