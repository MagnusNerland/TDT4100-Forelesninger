package forelesning.uke12.Optional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

public class Slett {



    static String findFirstPred(Collection<String> liste, Predicate<String> pred){
        for (String string : liste) {
            if (pred.test(string))
                return string;
        }
        return null;
        
    }

    public static void main(String[] args) {
        Collection<String> l = new ArrayList<>();

        l.add("A");
        l.add("beee");
        l.add("Ce");
        l.add("Døh");
        System.out.println(l.stream()
            .filter(s -> s.length() > 2)
            .findFirst());

    }
    
}
