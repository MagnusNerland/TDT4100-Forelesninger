package forelesning.uke10.unntak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class FilLesing {
    

    /**
     * To ting man kan merke seg her:
     * - Hvis vi legger inn sak som beregner noe feil, som feks å dele noe på null,
     *   da vil ikke dette plukkes opp av catch (den tester bare for IOException).
     *   Dette kan man håndtere ved å ha flere catch etter samme try.
     * 
     * - I dette eksempelet setter br først til null, så forsøker man å lese, etter
     *   at lesing er ferdig så forsøker man å lukke filen. Men hva skjer hvis det
     *   ble utløst et unntak ved lesing? Da forsøker man å kalle null.close()... 
     *   Dermed må en kjøre det også i en try, eller sjekke om den er null... 
     *   En bedre løsning er derimot å bruke try-with-resources, som lukker automatisk.
     *   Denne vil du finne i metoden lesFilSmart().
     */
    private static void lesFil() {

        BufferedReader br = null; // For å initialisere den...

        try {
            InputStream is = FilLesing.class.getResourceAsStream("Linjer.txt");
            br = new BufferedReader(new InputStreamReader(is));
            int count = 0;
            String linje;

            while (br.ready()) {
                linje = br.readLine();
                count++;
                System.out.println("Linje nummer "+count+": "+linje);
            }
            int a = 3/0; // Feiler - vi håndterer jo bare IOException! 
        } catch (IOException e) {
            System.out.println("IOException: "+e.getMessage());;
        }
        // Fjern kommentarene til det under... man kan ha mange catch!
        // catch (ArithmeticException e) {
        //     System.out.println(e.getLocalizedMessage());
        // } 

        try {
            System.out.println("Før close");
            br.close();
            System.out.println("Etter close");
        } catch (IOException e) {
            System.out.println("Close feilet: "+e.getMessage());
        }

    }


    /**
     * Samme som lesFil(), men bruker try-with-resources.
     * Dette lukker automatisk ressursen, selv om det oppstår unntak.
     */
    private static void lesFilSmart() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(FilLesing.class.getResourceAsStream("Linjer.txt")))) {
            
            int count = 0;
            String linje;

            while (br.ready()) {
                linje = br.readLine();
                count++;
                System.out.println("Linje nummer " + count + ": " + linje);
            }
            int a = 3 / 0; // Feiler - men br lukkes fortsatt!
            
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
        // Ingen finally nødvendig - br lukkes automatisk!
    }

    public static void main(String[] args) {
        lesFil();
    }
}
