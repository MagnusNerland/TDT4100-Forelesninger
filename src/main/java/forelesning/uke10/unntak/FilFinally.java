package forelesning.uke10.unntak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class FilFinally {
    
    private static void lesFil() {

        BufferedReader br = null; // For å initialisere den...

        try {
            String filnavn = "Linjer.txt"; // Endre navnet på denne for å få en feil 
            FileReader fr = new FileReader(filnavn);
            System.out.println(fr.toString());
            br = new BufferedReader(fr);
            int count = 0;
            String linje;

            while (br.ready()) {
                linje = br.readLine();
                count++;
                System.out.println("Linje nummer "+count+": "+linje);
            }
        } catch (IOException e) {
            System.out.println("IOException: "+e.getMessage());;
        }

        finally {
            System.out.println("Før close");
            try {
                // Hvis vi ikke hadde hatt denne så ville den krasjet når den ikke 
                // fant en fil ovenfor og så kom hit
                // if (br != null)
                    br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Etter close");
        } 

    }

    public static void main(String[] args) {
        lesFil();
    }
}
