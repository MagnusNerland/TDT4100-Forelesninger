package forelesning.uke08.i_fjor.iterator.liste;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Fjerne {
    public static void main(String[] args) {
        Collection<String> strenger = new ArrayList<>();
        strenger.add("Hei");
        strenger.add("Heihei");
        strenger.add("Dette er en lang streng");
        strenger.add("Kort.");

        System.out.println("Før fjerning:");
        System.out.println(strenger);

		for (Iterator<String> iterator = strenger.iterator(); iterator.hasNext();) {
            String tmp = iterator.next();
            if (tmp.length() > 7)
                iterator.remove();
        }

        System.out.println("Etter fjerning");
        System.out.println(strenger);
        
        

    }
    
}
